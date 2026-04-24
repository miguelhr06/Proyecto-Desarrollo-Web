package com.utp.demo.model;

public class Guante {
    private int id;
    private String material;
    private String talla;
    private String estado;
    private String observacion;

    public Guante(int id, String material, String talla, String estado, String observacion) {
        this.id = id;
        this.material = material;
        this.talla = talla;
        this.estado = estado;
        this.observacion = observacion;
    }

    public int getId() { return id; }
    public String getMaterial() { return material; }
    public String getTalla() { return talla; }
    public String getEstado() { return estado; }
    public String getObservacion() { return observacion; }
}
