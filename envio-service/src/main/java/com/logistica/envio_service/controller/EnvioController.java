package com.logistica.envio_service.controller;

import com.logistica.envio_service.dto.EnvioRequest;
import com.logistica.envio_service.dto.EnvioResponse;
import com.logistica.envio_service.service.ServicioEnvios;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/envios")
public class EnvioController {

    private final ServicioEnvios servicioEnvios;

    public EnvioController(ServicioEnvios servicioEnvios) {
        this.servicioEnvios = servicioEnvios;
    }

    @PostMapping
    public ResponseEntity<EnvioResponse> crearEnvio(@RequestBody EnvioRequest request) {
        return ResponseEntity.ok(servicioEnvios.crearEnvio(request));
    }
}
