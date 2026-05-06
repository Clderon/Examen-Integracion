package com.logistica.envio_service.dto;

public class EnvioResponse {

    private Long id;
    private String origen;
    private String destino;
    private Double peso;
    private Double tarifa;
    private String estado;
    private String mensaje;

    public EnvioResponse() {}

    public EnvioResponse(Long id, String origen, String destino, Double peso,
                         Double tarifa, String estado, String mensaje) {
        this.id = id;
        this.origen = origen;
        this.destino = destino;
        this.peso = peso;
        this.tarifa = tarifa;
        this.estado = estado;
        this.mensaje = mensaje;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getOrigen() { return origen; }
    public void setOrigen(String origen) { this.origen = origen; }

    public String getDestino() { return destino; }
    public void setDestino(String destino) { this.destino = destino; }

    public Double getPeso() { return peso; }
    public void setPeso(Double peso) { this.peso = peso; }

    public Double getTarifa() { return tarifa; }
    public void setTarifa(Double tarifa) { this.tarifa = tarifa; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public String getMensaje() { return mensaje; }
    public void setMensaje(String mensaje) { this.mensaje = mensaje; }
}
