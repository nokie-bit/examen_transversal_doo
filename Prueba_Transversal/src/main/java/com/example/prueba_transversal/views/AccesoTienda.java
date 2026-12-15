package com.example.prueba_transversal.views;

import com.example.prueba_transversal.controller.DatabaseConnection;
import com.example.prueba_transversal.model.Empleado;
import com.example.prueba_transversal.model.Sesion;

import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.stage.Stage;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class AccesoTienda {
    public void pantallaAcceso(Stage stage){
        Label lblIngreso = new Label("Ingreso usuarios");
        lblIngreso.setFont(new Font("News Gothic MT",15));
        Label lblUsuario = new Label("Correo electrónico");
        Label lblContrasenia = new Label("Contraseña");

        TextField txtContrasenia = new TextField();
        TextField txtUsuario = new TextField();

        Label lblMensajeError = new Label();

        // ====================     BOTON ======================

        ArrayList<Empleado> listaEmpleado = new ArrayList<>();

        Button btnIngresar = new Button("Ingresar");

        btnIngresar.setOnAction(event -> {
            // ***** Conexión con SQL
            String correoEmpleado = txtUsuario.getText();
            String contraseniaEmpleado = txtContrasenia.getText();
            boolean verificador = false;
            try (Connection con = DatabaseConnection.getConnection()){
                String sql = "select * from empleado";
                PreparedStatement pst = con.prepareStatement(sql);
                ResultSet rs = pst.executeQuery();
                while (rs.next()){
                    if(correoEmpleado.equals(rs.getString("correo_empleado")) && contraseniaEmpleado.equals(rs.getString("rut_empleado"))){
                        verificador = true;
                        break;
                    }
                }
                if(verificador){
                    //rut_empleado,dv_empleado,nombres_empleado,apellidos_empleado,telefono_empleado,correo_empleado
                    // int rutEmpleado, String dvEmpleado, String nombresEmpleado, String apellidosEmpleado, String telefonoEmpleado, String correoEmpleado
                    Empleado ingresoEmpleado = new Empleado(
                            rs.getInt("rut_empleado"),
                            rs.getString("dv_empleado"),
                            rs.getString("nombres_empleado"),
                            rs.getString("apellidos_empleado"),
                            rs.getString("telefono_empleado"),
                            rs.getString("correo_empleado")
                    );
                    Sesion.iniciar(ingresoEmpleado);
                    Menu menu = new Menu();
                    menu.pantallaMenu(stage);
                }else {
                    lblMensajeError.setText("Error. Usuario o contraseña no encontrados.");
                }
                txtUsuario.clear();
                txtContrasenia.clear();

            }catch(SQLException e){
                e.printStackTrace();
            }
        });

        //box
        btnIngresar.setMinWidth(150);
        HBox boxBotones = new HBox(btnIngresar);
        boxBotones.setPadding(new Insets(20,0,0,50));


        VBox boxPrincipal = new VBox(
                lblIngreso,
                lblUsuario,
                txtUsuario,
                lblContrasenia,
                txtContrasenia,
                boxBotones,
                lblMensajeError
        );
        boxPrincipal.setPadding(new Insets(20,20,20,20));
        boxPrincipal.setSpacing(10);



        // lo del final
        Scene scene = new Scene(boxPrincipal, 400,400);
        boxPrincipal.setPadding(new Insets(40,75,20,75));
        stage.setTitle("Acceso Tienda - Narra VideoClub");
        stage.setScene(scene);
        stage.show();


    }


}
