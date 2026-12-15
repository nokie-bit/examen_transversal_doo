package com.example.prueba_transversal.model;

public class Devolucion{
    private int idDevolucion, fkIdPrestamo, fkIdBoleta, diasAtraso, totalPagar;

    public Devolucion() {
    }

    public Devolucion(int idDevolucion, int fkIdPrestamo, int fkIdBoleta, int diasAtraso, int totalPagar) {
        this.idDevolucion = idDevolucion;
        this.fkIdPrestamo = fkIdPrestamo;
        this.fkIdBoleta = fkIdBoleta;
        this.diasAtraso = diasAtraso;
        this.totalPagar = totalPagar;
    }

    public int getIdDevolucion() {
        return idDevolucion;
    }

    public void setIdDevolucion(int idDevolucion) {
        this.idDevolucion = idDevolucion;
    }

    public int getFkIdPrestamo() {
        return fkIdPrestamo;
    }

    public void setFkIdPrestamo(int fkIdPrestamo) {
        this.fkIdPrestamo = fkIdPrestamo;
    }

    public int getFkIdBoleta() {
        return fkIdBoleta;
    }

    public void setFkIdBoleta(int fkIdBoleta) {
        this.fkIdBoleta = fkIdBoleta;
    }

    public int getDiasAtraso() {
        return diasAtraso;
    }

    public void setDiasAtraso(int diasAtraso) {
        this.diasAtraso = diasAtraso;
    }

    public int getTotalPagar() {
        return totalPagar;
    }

    public void setTotalPagar(int totalPagar) {
        this.totalPagar = totalPagar;
    }
}
