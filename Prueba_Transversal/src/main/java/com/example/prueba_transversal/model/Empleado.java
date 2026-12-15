package com.example.prueba_transversal.model;

public class Empleado {
    private int rutEmpleado;
    private String dvEmpleado;
    private String nombresEmpleado, apellidosEmpleado, telefonoEmpleado, correoEmpleado;

    public Empleado() {
    }

    public Empleado(int rutEmpleado, String dvEmpleado, String nombresEmpleado, String apellidosEmpleado, String telefonoEmpleado, String correoEmpleado) {
        this.rutEmpleado = rutEmpleado;
        this.dvEmpleado = dvEmpleado;
        this.nombresEmpleado = nombresEmpleado;
        this.apellidosEmpleado = apellidosEmpleado;
        this.telefonoEmpleado = telefonoEmpleado;
        this.correoEmpleado = correoEmpleado;
    }

    public int getRutEmpleado() {
        return rutEmpleado;
    }

    public void setRutEmpleado(int rutEmpleado) {
        this.rutEmpleado = rutEmpleado;
    }

    public String getDvEmpleado() {
        return dvEmpleado;
    }

    public void setDvEmpleado(String dvEmpleado) {
        this.dvEmpleado = dvEmpleado;
    }

    public String getNombresEmpleado() {
        return nombresEmpleado;
    }

    public void setNombresEmpleado(String nombresEmpleado) {
        this.nombresEmpleado = nombresEmpleado;
    }

    public String getApellidosEmpleado() {
        return apellidosEmpleado;
    }

    public void setApellidosEmpleado(String apellidosEmpleado) {
        this.apellidosEmpleado = apellidosEmpleado;
    }

    public String getTelefonoEmpleado() {
        return telefonoEmpleado;
    }

    public void setTelefonoEmpleado(String telefonoEmpleado) {
        this.telefonoEmpleado = telefonoEmpleado;
    }

    public String getCorreoEmpleado() {
        return correoEmpleado;
    }

    public void setCorreoEmpleado(String correoEmpleado) {
        this.correoEmpleado = correoEmpleado;
    }
}
