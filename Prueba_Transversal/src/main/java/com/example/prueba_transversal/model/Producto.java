package com.example.prueba_transversal.model;

public abstract class Producto {
    protected int idProducto;
    protected String nombreProducto;
    protected int anioProducto;
    protected String tipoProducto;

    public Producto() {
    }

    public Producto(int idProducto, String nombreProducto, int anioProducto, String tipoProducto) {
        this.idProducto = idProducto;
        this.nombreProducto = nombreProducto;
        this.anioProducto = anioProducto;
        this.tipoProducto = tipoProducto;
    }

    public int getIdProducto() {
        return idProducto;
    }

    public void setIdProducto(int idProducto) {
        this.idProducto = idProducto;
    }

    public String getNombreProducto() {
        return nombreProducto;
    }

    public void setNombreProducto(String nombreProducto) {
        this.nombreProducto = nombreProducto;
    }

    public int getAnioProducto() {
        return anioProducto;
    }

    public void setAnioProducto(int anioProducto) {
        this.anioProducto = anioProducto;
    }

    public String getTipoProducto() {
        return tipoProducto;
    }

    public void setTipoProducto(String tipoProducto) {
        this.tipoProducto = tipoProducto;
    }
}
