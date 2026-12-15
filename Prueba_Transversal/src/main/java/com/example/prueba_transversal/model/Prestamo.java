package com.example.prueba_transversal.model;

public class Prestamo{
    private int idPrestamo;
    private String fkIdEjemplar;
    private int fkRutCliente;
    private String fechaIngreso, fechaLimite;

    public Prestamo() {
    }

    public Prestamo(int idPrestamo, String fkIdEjemplar, int fkRutCliente, String fechaIngreso, String fechaLimite) {
        this.idPrestamo = idPrestamo;
        this.fkIdEjemplar = fkIdEjemplar;
        this.fkRutCliente = fkRutCliente;
        this.fechaIngreso = fechaIngreso;
        this.fechaLimite = fechaLimite;
    }

    public int getIdPrestamo() {
        return idPrestamo;
    }

    public void setIdPrestamo(int idPrestamo) {
        this.idPrestamo = idPrestamo;
    }

    public String getFkIdEjemplar() {
        return fkIdEjemplar;
    }

    public void setFkIdEjemplar(String fkIdEjemplar) {
        this.fkIdEjemplar = fkIdEjemplar;
    }

    public int getFkRutCliente() {
        return fkRutCliente;
    }

    public void setFkRutCliente(int fkRutCliente) {
        this.fkRutCliente = fkRutCliente;
    }

    public String getFechaIngreso() {
        return fechaIngreso;
    }

    public void setFechaIngreso(String fechaIngreso) {
        this.fechaIngreso = fechaIngreso;
    }

    public String getFechaLimite() {
        return fechaLimite;
    }

    public void setFechaLimite(String fechaLimite) {
        this.fechaLimite = fechaLimite;
    }
}
