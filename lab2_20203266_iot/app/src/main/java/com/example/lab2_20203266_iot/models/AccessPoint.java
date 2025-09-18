package com.example.lab2_20203266_iot.models;

public class AccessPoint {
    private String marca;
    private String frecuencia;
    private String alcance;
    private String estado;

    public AccessPoint(String marca, String frecuencia, String alcance, String estado) {
        this.marca = marca;
        this.frecuencia = frecuencia;
        this.alcance = alcance;
        this.estado = estado;
    }

    // Getters
    public String getMarca() { return marca; }
    public String getFrecuencia() { return frecuencia; }
    public String getAlcance() { return alcance; }
    public String getEstado() { return estado; }

    // Setters
    public void setMarca(String marca) { this.marca = marca; }
    public void setFrecuencia(String frecuencia) { this.frecuencia = frecuencia; }
    public void setAlcance(String alcance) { this.alcance = alcance; }
    public void setEstado(String estado) { this.estado = estado; }
}
