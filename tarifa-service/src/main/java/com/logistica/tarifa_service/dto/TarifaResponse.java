package com.logistica.tarifa_service.dto;

public class TarifaResponse {

    private Double costo;
    private String moneda;
    private String descripcion;

    public TarifaResponse() {}

    public TarifaResponse(Double costo, String moneda, String descripcion) {
        this.costo = costo;
        this.moneda = moneda;
        this.descripcion = descripcion;
    }

    public Double getCosto() { return costo; }
    public void setCosto(Double costo) { this.costo = costo; }

    public String getMoneda() { return moneda; }
    public void setMoneda(String moneda) { this.moneda = moneda; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
}
