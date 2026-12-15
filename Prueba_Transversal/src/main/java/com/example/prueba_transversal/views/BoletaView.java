package com.example.prueba_transversal.views;

import com.example.prueba_transversal.controller.DatabaseConnection;

import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.stage.Stage;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class BoletaView {
    public void pantallaBoleta(int idBoleta, Stage stage){
        Label lblBoleta = new Label("Boleta");
        lblBoleta.setFont(new Font("News Gothic MT",15));
        lblBoleta.setPadding(new Insets(0,100,0,0));

        Label lblDetalleBoleta = new Label();

        Button btnVolverMenu = new Button("Menu Principal");
        btnVolverMenu.setMinWidth(150);
        HBox boxBoton = new HBox(btnVolverMenu);
        boxBoton.setPadding(new Insets(0,50,0,50));

        String cadena = "ID_BOLETA:             "+idBoleta+"\n";
        ArrayList<Integer> listaPrestamo = new ArrayList<>();

        try(Connection con = DatabaseConnection.getConnection()){
            String sql = "select fk_id_prestamo from detalle_boleta_prestamo where fk_id_boleta = ?";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setInt(1,idBoleta);
            ResultSet rs = pst.executeQuery();
            while (rs.next()){
                listaPrestamo.add(rs.getInt("fk_id_prestamo"));
            }

            //agregar a la cadena rut cliente, rut empleado, nombre empleado

            sql = "select * from boleta where id_boleta = ?";
            pst = con.prepareStatement(sql);
            pst.setInt(1,idBoleta);
            rs = pst.executeQuery();
            rs.next();
            cadena +="FECHA EMISIÓN:        "+rs.getString("fecha_emision")+
                    "\nRUT CLIENTE:           "+rs.getInt("fk_rut_cliente")+
                    "\nRUT EMPLEADO:          "+rs.getInt("fk_rut_empleado")+"\n";
            int rutEmpleado = rs.getInt("fk_rut_empleado");
            int totalBoleta = rs.getInt("total");

            sql = "select * from empleado where rut_empleado = ?";
            pst = con.prepareStatement(sql);
            pst.setInt(1,rutEmpleado);
            rs = pst.executeQuery();
            rs.next();
            cadena+= "NOMBRE EMPLEADO:       "+rs.getString("nombres_empleado")+" "+rs.getString("apellidos_empleado")+"\n";

            // información de boleta

            for(Integer i : listaPrestamo){
                sql = "select * from ejemplar j " +
                        "inner join producto p on j.fk_id_producto = p.id_producto " +
                        "inner join prestamo pr on j.id_ejemplar = pr.fk_id_ejemplar " +
                        "where pr.id_prestamo = ?";
                pst = con.prepareStatement(sql);
                pst.setInt(1,i);
                rs = pst.executeQuery();
                rs.next();
                cadena+= "\n"+ i + "\n"+rs.getString("nombre_producto")+"\n"+
                        rs.getString("id_ejemplar")+"                            $"+rs.getInt("precio_ejemplar")+
                        "\nfecha devolución:            "+rs.getString("fecha_limite")+"\n";
            }

            cadena+= "\nTOTAL:          $"+totalBoleta;

        }catch (SQLException e){
            System.out.println("Error !");
        }

        lblDetalleBoleta.setText(cadena);

        btnVolverMenu.setOnAction(event ->{
            Menu menu = new Menu();
            menu.pantallaMenu(stage);
        });


        // al final
        VBox boxPrincipal = new VBox(
                lblBoleta,
                lblDetalleBoleta,
                boxBoton
        );
        boxPrincipal.setPadding(new Insets(20,75,20,75));
        boxPrincipal.setSpacing(20);

        Scene scene = new Scene(boxPrincipal, 400,600);
        stage.setTitle("Menu - Narra VideoClub");
        stage.setScene(scene);
        stage.show();
    }

    public void pantallaBoletaDevolucion(int idBoleta, Stage stage){
        Label lblBoleta = new Label("Boleta");
        lblBoleta.setFont(new Font("News Gothic MT",15));
        lblBoleta.setPadding(new Insets(0,100,0,0));

        Label lblDetalleBoleta = new Label();

        Button btnVolverMenu = new Button("Menu Principal");
        btnVolverMenu.setMinWidth(150);
        HBox boxBoton = new HBox(btnVolverMenu);
        boxBoton.setPadding(new Insets(0,50,0,50));

        String cadena = "ID_BOLETA:             "+idBoleta+"\n";
        ArrayList<Integer> listaPrestamo = new ArrayList<>();

        try(Connection con = DatabaseConnection.getConnection()){
            String sql = "select fk_id_prestamo from detalle_boleta_prestamo where fk_id_boleta = ?";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setInt(1,idBoleta);
            ResultSet rs = pst.executeQuery();
            while (rs.next()){
                listaPrestamo.add(rs.getInt("fk_id_prestamo"));
            }

            //agregar a la cadena rut cliente, rut empleado, nombre empleado

            sql = "select * from boleta where id_boleta = ?";
            pst = con.prepareStatement(sql);
            pst.setInt(1,idBoleta);
            rs = pst.executeQuery();
            rs.next();
            cadena +="FECHA EMISIÓN:        "+rs.getString("fecha_emision")+
                    "\nRUT CLIENTE:           "+rs.getInt("fk_rut_cliente")+
                    "\nRUT EMPLEADO:          "+rs.getInt("fk_rut_empleado")+"\n";
            int rutEmpleado = rs.getInt("fk_rut_empleado");
            int totalBoleta = rs.getInt("total");

            sql = "select * from empleado where rut_empleado = ?";
            pst = con.prepareStatement(sql);
            pst.setInt(1,rutEmpleado);
            rs = pst.executeQuery();
            rs.next();
            cadena+= "NOMBRE EMPLEADO:       "+rs.getString("nombres_empleado")+" "+rs.getString("apellidos_empleado")+"\n";

            // información de boleta

            sql = "select * from devolucion d " +
                    "inner join prestamo pr on d.fk_id_prestamo = pr.id_prestamo "+
                    "inner join ejemplar ej on pr.fk_id_ejemplar = ej.id_ejemplar " +
                    "inner join producto p on p.id_producto = ej.fk_id_producto " +
                    "where d.fk_id_boleta = ?";
            pst = con.prepareStatement(sql);
            pst.setInt(1,idBoleta);
            rs = pst.executeQuery();
            rs.next();
            cadena+= "\n"+ rs.getString("id_devolucion") + "\n"+rs.getString("nombre_producto")+"\n"+
                    rs.getString("id_ejemplar")+"                            $"+totalBoleta+
                    "\nFecha devolución:            "+rs.getString("fecha_limite")+"\n";


            cadena+= "\nTOTAL:          $"+totalBoleta;

        }catch (SQLException e){
            System.out.println("Error !");
        }

        lblDetalleBoleta.setText(cadena);

        btnVolverMenu.setOnAction(event ->{
            Menu menu = new Menu();
            menu.pantallaMenu(stage);
        });


        // al final
        VBox boxPrincipal = new VBox(
                lblBoleta,
                lblDetalleBoleta,
                boxBoton
        );
        boxPrincipal.setPadding(new Insets(20,75,20,75));
        boxPrincipal.setSpacing(20);

        Scene scene = new Scene(boxPrincipal, 400,600);
        stage.setTitle("Menu - Narra VideoClub");
        stage.setScene(scene);
        stage.show();

    }
}
