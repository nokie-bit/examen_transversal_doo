package com.example.prueba_transversal.model;

public class Boleta {
    private int idBoleta;
    private String fechaEmision;
    private int total, rutCliente, rutEmpleado;

    public Boleta() {
    }

    public Boleta(int idBoleta, String fechaEmision, int total, int rutCliente, int rutEmpleado) {
        this.idBoleta = idBoleta;
        this.fechaEmision = fechaEmision;
        this.total = total;
        this.rutCliente = rutCliente;
        this.rutEmpleado = rutEmpleado;
    }

    public int getIdBoleta() {
        return idBoleta;
    }

    public void setIdBoleta(int idBoleta) {
        this.idBoleta = idBoleta;
    }

    public String getFechaEmision() {
        return fechaEmision;
    }

    public void setFechaEmision(String fechaEmision) {
        this.fechaEmision = fechaEmision;
    }

    public int getTotal() {
        return total;
    }

    public void setTotal(int total) {
        this.total = total;
    }

    public int getRutCliente() {
        return rutCliente;
    }

    public void setRutCliente(int rutCliente) {
        this.rutCliente = rutCliente;
    }

    public int getRutEmpleado() {
        return rutEmpleado;
    }

    public void setRutEmpleado(int rutEmpleado) {
        this.rutEmpleado = rutEmpleado;
    }
}
