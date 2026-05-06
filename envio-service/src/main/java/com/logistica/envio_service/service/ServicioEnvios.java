package com.logistica.envio_service.service;

import com.logistica.common.EnvioCalculado;
import com.logistica.envio_service.config.RabbitMQConfig;
import com.logistica.envio_service.dto.*;
import com.logistica.envio_service.model.Envio;
import com.logistica.envio_service.repository.EnvioRepository;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDateTime;

@Service
public class ServicioEnvios {

    private final EnvioRepository envioRepository;
    private final RabbitTemplate rabbitTemplate;
    private final RestTemplate restTemplate;

    @Value("${tarifa.service.url}")
    private String tarifaServiceUrl;

    public ServicioEnvios(EnvioRepository envioRepository,
                          RabbitTemplate rabbitTemplate,
                          RestTemplate restTemplate) {
        this.envioRepository = envioRepository;
        this.rabbitTemplate = rabbitTemplate;
        this.restTemplate = restTemplate;
    }

    public EnvioResponse crearEnvio(EnvioRequest request) {
        // 1. ORQUESTACIÓN: llamada síncrona a tarifa-service
        TarifaRequest tarifaRequest = new TarifaRequest(
                request.getOrigen(), request.getDestino(), request.getPeso());

        TarifaResponse tarifaResponse = restTemplate.postForObject(
                tarifaServiceUrl + "/tarifas/calcular",
                tarifaRequest,
                TarifaResponse.class);

        // 2. Persistir el envío
        Envio envio = new Envio();
        envio.setOrigen(request.getOrigen());
        envio.setDestino(request.getDestino());
        envio.setPeso(request.getPeso());
        envio.setTarifa(tarifaResponse.getCosto());
        envio.setEstado("CREADO");
        envio.setFechaCreacion(LocalDateTime.now().toString());
        envio = envioRepository.save(envio);

        // 3. COREOGRAFÍA: publicar evento EnvioCalculado para que notificacion-service reaccione
        EnvioCalculado evento = new EnvioCalculado(
                String.valueOf(envio.getId()),
                envio.getOrigen(),
                envio.getDestino(),
                envio.getPeso(),
                envio.getTarifa(),
                LocalDateTime.now().toString());

        rabbitTemplate.convertAndSend(
                RabbitMQConfig.EXCHANGE,
                RabbitMQConfig.ROUTING_KEY,
                evento);

        return new EnvioResponse(
                envio.getId(),
                envio.getOrigen(),
                envio.getDestino(),
                envio.getPeso(),
                envio.getTarifa(),
                envio.getEstado(),
                "Envío creado y tarifa calculada exitosamente");
    }
}
