package com.example.prueba_transversal.model;

public class PrestamoTabla {
    private Ejemplar ejemplar;
    private Prestamo prestamo;

    public PrestamoTabla() {
    }

    public PrestamoTabla(Ejemplar ejemplar, Prestamo prestamo) {
        this.ejemplar = ejemplar;
        this.prestamo = prestamo;
    }

    public Ejemplar getEjemplar() {
        return ejemplar;
    }

    public void setEjemplar(Ejemplar ejemplar) {
        this.ejemplar = ejemplar;
    }

    public Prestamo getPrestamo() {
        return prestamo;
    }

    public void setPrestamo(Prestamo prestamo) {
        this.prestamo = prestamo;
    }
}
