package com.example.prueba_transversal.views;

import com.example.prueba_transversal.controller.DatabaseConnection;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class RegistroCliente {
    public void pantallaRegistroCliente (Stage stage){
        // hacer la busqueda
        Label lblErrorBusqueda = new Label();
        Label lblBusqueda = new Label("Búsqueda por rut");
        TextField txtBusquedaRut = new TextField();
        txtBusquedaRut.setMinWidth(190);
        TextField txtBusquedaDV = new TextField();
        txtBusquedaDV.setMaxWidth(40);
        Label lblBusquedaGuion = new Label(" - ");
        HBox boxBusquedaRut = new HBox(txtBusquedaRut,lblBusquedaGuion,txtBusquedaDV);
        Button btnBusqueda = new Button("Buscar");
        VBox boxBuscar = new VBox(lblBusqueda,boxBusquedaRut,btnBusqueda,lblErrorBusqueda);
        boxBuscar.setSpacing(5);
        // ---------------------------------------------------------------------------------------- Acción botón buscar
        btnBusqueda.setOnAction(event -> {
            boolean verificacion = true;
            if(txtBusquedaRut.getText().isEmpty()){
                lblErrorBusqueda.setText("Casilla de búsqueda no puede estar vacía");
                verificacion = false;
            }
            try{
                Integer.parseInt(txtBusquedaRut.getText());
            } catch (NumberFormatException e) {
                lblErrorBusqueda.setText("Ingrese correctamente el rut sin puntos ni guión");
                verificacion = false;
            }
            if(verificacion) {
                try (Connection con = DatabaseConnection.getConnection()) {
                    String sql = "select * from cliente where rut_cliente = ? and dv_cliente = ?";
                    PreparedStatement pst = con.prepareStatement(sql);
                    pst.setString(1, txtBusquedaRut.getText());
                    pst.setString(2, txtBusquedaDV.getText());
                    ResultSet rs = pst.executeQuery();
                    if(rs.next()){
                        lblErrorBusqueda.setText("Cliente registrado");
                    }else {
                        lblErrorBusqueda.setText("Cliente no encontrado");
                    }
                } catch (SQLException e) {
                    System.out.println("Error !");
                }
            }
            txtBusquedaDV.clear();
            txtBusquedaRut.clear();
        });

        // -------------------------------------------------------------------- elementos formulario ingreso
        // int rut_cliente, dv_cliente String, String nombres_cliente, apellidos_cliente, telefono_cliente String (+569...), correo_cliente String opcional

        Label lblRegistroCliente = new Label("Registro Clientes");

        Label lblRut = new Label("Rut");
        TextField txtRut = new TextField();
        txtRut.setMinWidth(190);
        TextField txtDV = new TextField();
        txtDV.setMaxWidth(40);
        Label lblGuion = new Label(" - ");
        HBox boxRutIngreso = new HBox(txtRut, lblGuion, txtDV);
        VBox boxRut = new VBox(lblRut,boxRutIngreso);
        boxRut.setSpacing(5);

        Label lblNombres = new Label("Nombres");
        TextField txtNombres = new TextField();
        VBox boxNombres = new VBox(lblNombres, txtNombres);
        boxNombres.setSpacing(5);

        Label lblApellidos = new Label("Apellidos");
        TextField txtApellidos = new TextField();
        VBox boxApellidos = new VBox(lblApellidos, txtApellidos);
        boxApellidos.setSpacing(5);

        Label lblTelefono = new Label("Teléfono (formato +56912345678)");
        TextField txtTelefono = new TextField();
        VBox boxTelefono = new VBox(lblTelefono, txtTelefono);
        boxTelefono.setSpacing(5);

        Label lblCorreo = new Label("Correo electrónico (opcional)");
        TextField txtCorreo = new TextField();
        VBox boxCorreo = new VBox(lblCorreo, txtCorreo);
        boxCorreo.setSpacing(5);

        VBox boxFormulario = new VBox(
                lblRegistroCliente,
                boxRut,
                boxNombres,
                boxApellidos,
                boxTelefono,
                boxCorreo
        );
        boxFormulario.setSpacing(10);

        // ------------------------------------------------------ Botones

        Button btnRegistrar = new Button("Registrar");
        btnRegistrar.setMinWidth(150);
        HBox boxBoton = new HBox(btnRegistrar);
        boxBoton.setPadding(new Insets(0,50,0,50));

        Label lblErrorRegistro = new Label();

        // ___________________________________________________ Acción boton registro
        btnRegistrar.setOnAction(event -> {
            // Busqueda en la base de datos, no se puede ingresar un rut que ya exista
            boolean verificacion = true;
            if(txtRut.getText().isEmpty() || txtDV.getText().isEmpty()){
                lblErrorRegistro.setText("Casilla de rut no puede estar vacía");
                verificacion = false;
            }
            try{
                Integer.parseInt(txtRut.getText());
            } catch (NumberFormatException e) {
                lblErrorRegistro.setText("Ingrese correctamente el rut sin puntos ni guión");
                verificacion = false;
            }
            if(verificacion) {
                try (Connection con = DatabaseConnection.getConnection()) {
                    String sql = "select * from cliente where rut_cliente = ?";
                    PreparedStatement pst = con.prepareStatement(sql);
                    pst.setString(1, txtRut.getText());
                    ResultSet rs = pst.executeQuery();
                    if(rs.next()){
                        lblErrorRegistro.setText("Error. Cliente ya registrado");
                        verificacion = false;
                    }
                } catch (SQLException e) {
                    System.out.println("Error !");
                }
            }
            // verificaciones
            if(verificacion){
                if(txtNombres.getText().isEmpty() || txtApellidos.getText().isEmpty() || txtTelefono.getText().isEmpty()){
                    verificacion = false;
                    lblErrorRegistro.setText("Las casillas 'Nombres', 'Apellidos' y 'Teléfono'\nno pueden estar vacías");
                }else {
                    if(txtTelefono.getText().length()>12 || txtTelefono.getText().length()<12){
                        lblErrorRegistro.setText("Ingrese teléfono en formato +56912345678");
                        verificacion = false;
                    } else if (txtDV.getText().length()>1) {
                        lblErrorRegistro.setText("Dígito verificador debe ser de 1 caracter");
                        verificacion = false;
                    }
                }
            }
            // fin verificacion
            if(verificacion){
                try (Connection con = DatabaseConnection.getConnection()) {
                    String sql = "insert into cliente(rut_cliente,dv_cliente,nombres_cliente,apellidos_cliente,telefono_cliente,correo_cliente) values (?,?,?,?,?,?)";
                    PreparedStatement pst = con.prepareStatement(sql);
                    pst.setString(1, txtRut.getText());
                    pst.setString(2,txtDV.getText());
                    pst.setString(3,txtNombres.getText());
                    pst.setString(4,txtApellidos.getText());
                    pst.setString(5,txtTelefono.getText());
                    if(txtCorreo.getText().isEmpty() || txtCorreo.getText().equals(" ")){
                        pst.setString(6, null);
                    }else {
                        pst.setString(6,txtCorreo.getText());
                    }
                    pst.executeUpdate();
                    lblErrorRegistro.setText("Cliente registrado con éxito");

                } catch (SQLException e) {
                    System.out.println("Error !");
                }
                txtRut.clear();
                txtDV.clear();
                txtNombres.clear();
                txtApellidos.clear();
                txtTelefono.clear();
                txtCorreo.clear();
            }
        });

        Button btnVolver = new Button("Volver");
        btnVolver.setOnAction(event -> {
            Menu menu = new Menu();
            menu.pantallaMenu(stage);
        });
        btnVolver.setMinWidth(150);

        //final eee
        VBox boxPrincipal = new VBox(
                boxBuscar,
                boxFormulario,
                boxBoton,
                lblErrorRegistro,
                btnVolver
        );
        boxPrincipal.setSpacing(10);

        Scene scene = new Scene(boxPrincipal, 400,620);
        boxPrincipal.setPadding(new Insets(40,75,20,75));
        stage.setTitle("Registrar Cliente - Narra VideoClub");
        stage.setScene(scene);
        stage.show();
    }
}
