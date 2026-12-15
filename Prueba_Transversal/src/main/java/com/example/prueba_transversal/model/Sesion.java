package com.example.prueba_transversal.model;

public class Sesion {
    private static Empleado empleadoActual;

    public Sesion() {
    }

    public static Empleado getEmpleadoActual(){
        return empleadoActual;
    }

    public static void iniciar(Empleado empleado){
        empleadoActual = empleado;
    }

    public static void cerrar(){
        empleadoActual = null;
    }
    
}
