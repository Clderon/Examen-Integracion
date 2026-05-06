package com.logistica.common;

public class EnvioCalculado {

    private String id;
    private String origen;
    private String destino;
    private Double peso;
    private Double tarifa;
    private String timestamp;

    public EnvioCalculado() {}

    public EnvioCalculado(String id, String origen, String destino, Double peso, Double tarifa, String timestamp) {
        this.id = id;
        this.origen = origen;
        this.destino = destino;
        this.peso = peso;
        this.tarifa = tarifa;
        this.timestamp = timestamp;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getOrigen() { return origen; }
    public void setOrigen(String origen) { this.origen = origen; }

    public String getDestino() { return destino; }
    public void setDestino(String destino) { this.destino = destino; }

    public Double getPeso() { return peso; }
    public void setPeso(Double peso) { this.peso = peso; }

    public Double getTarifa() { return tarifa; }
    public void setTarifa(Double tarifa) { this.tarifa = tarifa; }

    public String getTimestamp() { return timestamp; }
    public void setTimestamp(String timestamp) { this.timestamp = timestamp; }

    @Override
    public String toString() {
        return "EnvioCalculado{id='" + id + "', destino='" + destino + "', tarifa=" + tarifa + "}";
    }
}
