package com.example.prueba_transversal.model;

public final class Serie extends Producto implements Calculable{
    private String saga;
    private int nroTemporada, nroEpisodios;

    @Override
    public int calcularAtraso(int diasAtraso, int precioEjemplar){
        if(diasAtraso<=5){
            return diasAtraso*MULTA_SERIE;
        }else {
            return (int) (precioEjemplar * PORCENTAJE_SERIE * diasAtraso);
        }
    }

    public Serie() {
    }

    public Serie(String saga, int nroTemporada, int nroEpisodios) {
        this.saga = saga;
        this.nroTemporada = nroTemporada;
        this.nroEpisodios = nroEpisodios;
    }

    public Serie(int idProducto, String nombreProducto, int anioProducto, String tipoProducto, String saga, int nroTemporada, int nroEpisodios) {
        super(idProducto, nombreProducto, anioProducto, tipoProducto);
        this.saga = saga;
        this.nroTemporada = nroTemporada;
        this.nroEpisodios = nroEpisodios;
    }

    public int getNroEpisodios() {
        return nroEpisodios;
    }

    public void setNroEpisodios(int nroEpisodios) {
        this.nroEpisodios = nroEpisodios;
    }

    public String getSaga() {
        return saga;
    }

    public void setSaga(String saga) {
        this.saga = saga;
    }

    public int getNroTemporada() {
        return nroTemporada;
    }

    public void setNroTemporada(int nroTemporada) {
        this.nroTemporada = nroTemporada;
    }
}
