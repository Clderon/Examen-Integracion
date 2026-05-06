package com.logistica.tarifa_service.controller;

import com.logistica.tarifa_service.dto.TarifaRequest;
import com.logistica.tarifa_service.dto.TarifaResponse;
import com.logistica.tarifa_service.service.TarifaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/tarifas")
public class TarifaController {

    private final TarifaService tarifaService;

    public TarifaController(TarifaService tarifaService) {
        this.tarifaService = tarifaService;
    }

    @PostMapping("/calcular")
    public ResponseEntity<TarifaResponse> calcular(@RequestBody TarifaRequest request) {
        return ResponseEntity.ok(tarifaService.calcular(request));
    }
}
