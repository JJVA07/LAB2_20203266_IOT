package com.example.lab2_20203266_iot.models;

public class Switch {
    private String marca;
    private String modelo;
    private String puertos;   // cantidad de puertos
    private String tipo;      // Administrable o No Administrable
    private String estado;    // Operativo, Reparación, Baja

    public Switch(String marca, String modelo, String puertos, String tipo, String estado) {
        this.marca = marca;
        this.modelo = modelo;
        this.puertos = puertos;
        this.tipo = tipo;
        this.estado = estado;
    }

    // Getters
    public String getMarca() { return marca; }
    public String getModelo() { return modelo; }
    public String getPuertos() { return puertos; }
    public String getTipo() { return tipo; }
    public String getEstado() { return estado; }

    // Setters
    public void setMarca(String marca) { this.marca = marca; }
    public void setModelo(String modelo) { this.modelo = modelo; }
    public void setPuertos(String puertos) { this.puertos = puertos; }
    public void setTipo(String tipo) { this.tipo = tipo; }
    public void setEstado(String estado) { this.estado = estado; }
}
