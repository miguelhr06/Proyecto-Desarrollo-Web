package com.utp.demo.model;

public class Casco {
    private int id;
    private String marca;
    private String talla;
    private String estado;
    private String observacion;

    public Casco(int id, String marca, String talla, String estado, String observacion) {
        this.id = id;
        this.marca = marca;
        this.talla = talla;
        this.estado = estado;
        this.observacion = observacion;
    }

    public int getId() { return id; }
    public String getMarca() { return marca; }
    public String getTalla() { return talla; }
    public String getEstado() { return estado; }
    public String getObservacion() { return observacion; }
}
