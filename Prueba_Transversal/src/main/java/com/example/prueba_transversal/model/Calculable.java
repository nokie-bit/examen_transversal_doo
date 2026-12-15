package com.example.prueba_transversal.model;

public interface Calculable {
    // valores para series
    int MULTA_SERIE = 250;
    double PORCENTAJE_SERIE = 0.15;

    //películas
    int MULTA_PELICULA = 350;
    double PORCENTAJE_PELICULA = 0.2;

    int calcularAtraso(int diasAtraso, int precioEjemplar);
}
