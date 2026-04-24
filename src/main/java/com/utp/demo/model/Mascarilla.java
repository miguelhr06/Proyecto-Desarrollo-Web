package com.utp.demo.model;

public class Mascarilla {
    private int id;
    private String tipo;
    private String filtracion;
    private String estado;
    private String observacion;

    public Mascarilla(int id, String tipo, String filtracion, String estado, String observacion) {
        this.id = id;
        this.tipo = tipo;
        this.filtracion = filtracion;
        this.estado = estado;
        this.observacion = observacion;
    }

    public int getId() { return id; }
    public String getTipo() { return tipo; }
    public String getFiltracion() { return filtracion; }
    public String getEstado() { return estado; }
    public String getObservacion() { return observacion; }
}
