package com.example.prueba_transversal.model;

public final class Pelicula extends Producto implements Calculable {
    private String director;
    private int duracion;

    @Override
    public int calcularAtraso(int diasAtraso, int precioEjemplar){
        if(diasAtraso<=5){
            return diasAtraso*MULTA_PELICULA;
        }else {
            return (int) (precioEjemplar * PORCENTAJE_PELICULA * diasAtraso);
        }
    }


    public Pelicula() {
    }

    public Pelicula(String director, int duracion) {
        this.director = director;
        this.duracion = duracion;
    }

    public Pelicula(int idProducto, String nombreProducto, int anioProducto, String tipoProducto, String director, int duracion) {
        super(idProducto, nombreProducto, anioProducto, tipoProducto);
        this.director = director;
        this.duracion = duracion;
    }

    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    public int getDuracion() {
        return duracion;
    }

    public void setDuracion(int duracion) {
        this.duracion = duracion;
    }
}
