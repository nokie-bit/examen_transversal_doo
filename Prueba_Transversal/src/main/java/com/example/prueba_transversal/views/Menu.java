package com.example.prueba_transversal.views;
import com.example.prueba_transversal.model.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.chart.XYChart;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class Menu {
    public void pantallaMenu(Stage stage){
        Empleado sesionEmpleado = Sesion.getEmpleadoActual();
        //hacer la ventana menu que debe tener ES UN MENU DE SOLO BOTONES BLEBLEBLEEEE

        // ========== MENSSAJE DE INGRESO ===============
        Label lblIngreso = new Label("Bienvenida/o "+sesionEmpleado.getNombresEmpleado()+"!");
        lblIngreso.setFont(new Font("News Gothic MT",15));


        // ========== CONTROL DE INVENTARIO ==================
        Button btnInventario = new Button("Inventario");
        btnInventario.setMinWidth(250);

        btnInventario.setOnAction(event -> {
            ObservableList<Ejemplar> ejemplares = FXCollections.observableArrayList();
            Inventario inventario = new Inventario();
            inventario.pantallaInventario(ejemplares,stage);
        });



        // ============= REGISTRAR CLIENTES ============
        Button btnRegistroCliente = new Button("Registrar cliente");
        btnRegistroCliente.setMinWidth(250);

        btnRegistroCliente.setOnAction(event -> {
            RegistroCliente registroCliente = new RegistroCliente();
            registroCliente.pantallaRegistroCliente(stage);
        });


        // ============ GENERAR UN PRESTAMO ==============
        Button btnVenta = new Button("Generar Prestamo");
        btnVenta.setMinWidth(250);

        btnVenta.setOnAction(event -> {
            Venta venta = new Venta();
            venta.pantallaVenta(stage);
        });


        // ========== HACER UNA DEVOLUCION =============
        Button btnDevolucion = new Button("Registrar Devolución");
        btnDevolucion.setMinWidth(250);

        btnDevolucion.setOnAction(event -> {
            DevolucionView devolucionView = new DevolucionView();
            devolucionView.pantallaDevolucion(stage);
        });


        // ========== BOTON DE REGRESO ==========
        Button btnVolver = new Button("Cerrar Sesión");
        btnVolver.setOnAction(event -> {
            //cerrar sesion
            Sesion.cerrar();
            AccesoTienda accesoTienda = new AccesoTienda();
            accesoTienda.pantallaAcceso(stage);
        });

        VBox boxBotones = new VBox(btnInventario,btnRegistroCliente,btnVenta,btnDevolucion);
        boxBotones.setSpacing(20);

        // al final
        VBox boxPrincipal = new VBox(lblIngreso,boxBotones,btnVolver);
        boxPrincipal.setPadding(new Insets(40,75,20,75));
        boxPrincipal.setSpacing(30);

        Scene scene = new Scene(boxPrincipal, 400,400);
        stage.setTitle("Menu - Narra VideoClub");
        stage.setScene(scene);
        stage.show();


    }

}
