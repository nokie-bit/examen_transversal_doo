package com.example.prueba_transversal.model;

public class Ejemplar implements Actualizable {
    private String idEjemplar;
    private int fkIdProducto, dvEjemplar;
    private String estadoEjemplar;
    private int precioEjemplar, diasPrestamo;
    private String nombreEjemplar;
    private int anioEjemplar;
    private String tipoEjemplar;

    @Override
    public String actualizarEstadoVenta() {
        return "Rentado";
    }

    @Override
    public String actualizarEstadoMora(){
        return "No devuelto";
    }

    public Ejemplar() {
    }

    public Ejemplar(String idEjemplar, int fkIdProducto, int dvEjemplar, String estadoEjemplar, int precioEjemplar, int diasPrestamo, String nombreEjemplar, int anioEjemplar, String tipoEjemplar) {
        this.idEjemplar = idEjemplar;
        this.fkIdProducto = fkIdProducto;
        this.dvEjemplar = dvEjemplar;
        this.estadoEjemplar = estadoEjemplar;
        this.precioEjemplar = precioEjemplar;
        this.diasPrestamo = diasPrestamo;
        this.nombreEjemplar = nombreEjemplar;
        this.anioEjemplar = anioEjemplar;
        this.tipoEjemplar = tipoEjemplar;
    }

    public String getIdEjemplar() {
        return idEjemplar;
    }

    public void setIdEjemplar(String idEjemplar) {
        this.idEjemplar = idEjemplar;
    }

    public int getFkIdProducto() {
        return fkIdProducto;
    }

    public void setFkIdProducto(int fkIdProducto) {
        this.fkIdProducto = fkIdProducto;
    }

    public int getDvEjemplar() {
        return dvEjemplar;
    }

    public void setDvEjemplar(int dvEjemplar) {
        this.dvEjemplar = dvEjemplar;
    }

    public String getEstadoEjemplar() {
        return estadoEjemplar;
    }

    public void setEstadoEjemplar(String estadoEjemplar) {
        this.estadoEjemplar = estadoEjemplar;
    }

    public int getPrecioEjemplar() {
        return precioEjemplar;
    }

    public void setPrecioEjemplar(int precioEjemplar) {
        this.precioEjemplar = precioEjemplar;
    }

    public int getDiasPrestamo() {
        return diasPrestamo;
    }

    public void setDiasPrestamo(int diasPrestamo) {
        this.diasPrestamo = diasPrestamo;
    }

    public String getNombreEjemplar() {
        return nombreEjemplar;
    }

    public void setNombreEjemplar(String nombreEjemplar) {
        this.nombreEjemplar = nombreEjemplar;
    }

    public int getAnioEjemplar() {
        return anioEjemplar;
    }

    public void setAnioEjemplar(int anioEjemplar) {
        this.anioEjemplar = anioEjemplar;
    }

    public String getTipoEjemplar() {
        return tipoEjemplar;
    }

    public void setTipoEjemplar(String tipoEjemplar) {
        this.tipoEjemplar = tipoEjemplar;
    }
}
