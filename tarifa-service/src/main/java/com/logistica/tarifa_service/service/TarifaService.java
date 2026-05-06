package com.logistica.tarifa_service.service;

import com.logistica.tarifa_service.dto.TarifaRequest;
import com.logistica.tarifa_service.dto.TarifaResponse;
import org.springframework.stereotype.Service;

@Service
public class TarifaService {

    private static final double TARIFA_BASE = 5.0;
    private static final double TARIFA_POR_KG = 2.5;

    public TarifaResponse calcular(TarifaRequest request) {
        double costo = TARIFA_BASE + (request.getPeso() * TARIFA_POR_KG);
        String descripcion = String.format("Envío de %.2f kg desde %s hasta %s",
                request.getPeso(), request.getOrigen(), request.getDestino());
        return new TarifaResponse(costo, "USD", descripcion);
    }
}
