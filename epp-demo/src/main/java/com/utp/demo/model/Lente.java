package com.utp.demo.model;

public class Lente {
    private int id;
    private String tipo;
    private String color;
    private String estado;
    private String observacion;

    public Lente(int id, String tipo, String color, String estado, String observacion) {
        this.id = id;
        this.tipo = tipo;
        this.color = color;
        this.estado = estado;
        this.observacion = observacion;
    }

    public int getId() { return id; }
    public String getTipo() { return tipo; }
    public String getColor() { return color; }
    public String getEstado() { return estado; }
    public String getObservacion() { return observacion; }
}
