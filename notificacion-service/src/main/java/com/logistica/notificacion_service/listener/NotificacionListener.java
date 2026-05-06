package com.logistica.notificacion_service.listener;

import com.logistica.common.EnvioCalculado;
import com.logistica.notificacion_service.config.RabbitMQConfig;
import com.logistica.notificacion_service.model.Notificacion;
import com.logistica.notificacion_service.repository.NotificacionRepository;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class NotificacionListener {

    private final NotificacionRepository notificacionRepository;

    public NotificacionListener(NotificacionRepository notificacionRepository) {
        this.notificacionRepository = notificacionRepository;
    }

    @RabbitListener(queues = RabbitMQConfig.QUEUE)
    public void procesarEnvioCalculado(EnvioCalculado evento) {
        System.out.println("Evento recibido: " + evento);

        Notificacion notificacion = new Notificacion();
        notificacion.setEnvioId(evento.getId());
        notificacion.setDestino(evento.getDestino());
        notificacion.setTarifa(evento.getTarifa());
        notificacion.setMensaje(String.format(
                "Notificación: envío #%s hacia %s con tarifa $%.2f procesado correctamente.",
                evento.getId(), evento.getDestino(), evento.getTarifa()));
        notificacion.setFechaNotificacion(LocalDateTime.now().toString());

        notificacionRepository.save(notificacion);

        System.out.println("Notificación guardada: " + notificacion.getMensaje());
    }
}
