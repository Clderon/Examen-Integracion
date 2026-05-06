package com.logistica.tarifa_service.dto;

public class TarifaRequest {

    private String origen;
    private String destino;
    private Double peso;

    public TarifaRequest() {}

    public String getOrigen() { return origen; }
    public void setOrigen(String origen) { this.origen = origen; }

    public String getDestino() { return destino; }
    public void setDestino(String destino) { this.destino = destino; }

    public Double getPeso() { return peso; }
    public void setPeso(Double peso) { this.peso = peso; }
}
