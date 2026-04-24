package com.utp.demo.model;

public class Zapato {
    private int id;
    private String marca;
    private int talla;
    private String estado;
    private String observacion;

    public Zapato(int id, String marca, int talla, String estado, String observacion) {
        this.id = id;
        this.marca = marca;
        this.talla = talla;
        this.estado = estado;
        this.observacion = observacion;
    }

    public int getId() { return id; }
    public String getMarca() { return marca; }
    public int getTalla() { return talla; }
    public String getEstado() { return estado; }
    public String getObservacion() { return observacion; }
}
