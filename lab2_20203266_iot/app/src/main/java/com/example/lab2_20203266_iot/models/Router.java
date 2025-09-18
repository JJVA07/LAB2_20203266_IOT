package com.example.lab2_20203266_iot.models;

public class Router {
    private String marca;
    private String modelo;
    private String velocidad;
    private String estado;

    public Router(String marca, String modelo, String velocidad, String estado) {
        this.marca = marca;
        this.modelo = modelo;
        this.velocidad = velocidad;
        this.estado = estado;
    }

    // Getters
    public String getMarca() { return marca; }
    public String getModelo() { return modelo; }
    public String getVelocidad() { return velocidad; }
    public String getEstado() { return estado; }

    // Setters
    public void setMarca(String marca) { this.marca = marca; }
    public void setModelo(String modelo) { this.modelo = modelo; }
    public void setVelocidad(String velocidad) { this.velocidad = velocidad; }
    public void setEstado(String estado) { this.estado = estado; }
}
