package com.demografia.model;

public class Pais {

    private int id;
    private String nombre;
    private long poblacion;
    private int continente_id;

    public Pais() {
    }

    public Pais(int id, String nombre, long poblacion, int continente_id) {
        this.id = id;
        this.nombre = nombre;
        this.poblacion = poblacion;
        this.continente_id = continente_id;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public long getPoblacion() {
        return poblacion;
    }

    public void setPoblacion(long poblacion) {
        this.poblacion = poblacion;
    }

    public int getContinente_id() {
        return continente_id;
    }

    public void setContinente_id(int continente_id) {
        this.continente_id = continente_id;
    }

}
