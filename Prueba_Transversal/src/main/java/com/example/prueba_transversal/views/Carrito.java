package com.example.prueba_transversal.views;


import com.example.prueba_transversal.controller.DatabaseConnection;
import com.example.prueba_transversal.model.*;
import javafx.beans.property.SimpleObjectProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.stage.Stage;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Carrito {
    private int calcularTotal(ObservableList<PrestamoTabla> lista){
        int total = 0;
        for(PrestamoTabla p : lista){
            total+= p.getEjemplar().getPrecioEjemplar();
        }
        return total;
    }

    public void pantallaCarrito(ObservableList<Prestamo> prestamos, Stage stage){
        Empleado sesionEmpleado = Sesion.getEmpleadoActual();

        // hacer la pequeña tableview

        ObservableList<PrestamoTabla> listaPrestamo = FXCollections.observableArrayList();
        TableView<PrestamoTabla> tablaPrestamo = new TableView<>();
        //int idPrestamo, String fkIdEjemplar, int fkRutCliente, String fechaIngreso, String fechaLimite VALORES DE PRESTAMO
        TableColumn<PrestamoTabla, String> colID = new TableColumn<>("ID");
        colID.setCellValueFactory(cellData -> new SimpleObjectProperty<>(cellData.getValue().getPrestamo().getFkIdEjemplar()));

        TableColumn<PrestamoTabla, String> colNombre = new TableColumn<>("Nombre");
        colNombre.setCellValueFactory(cellData -> new SimpleObjectProperty<>(cellData.getValue().getEjemplar().getNombreEjemplar()));

        TableColumn<PrestamoTabla, String> colTipo = new TableColumn<>("Tipo");
        colTipo.setCellValueFactory(cellData -> new SimpleObjectProperty<>(cellData.getValue().getEjemplar().getTipoEjemplar()));

        TableColumn<PrestamoTabla, Integer> colRutCliente = new TableColumn<>("RUT Cliente");
        colRutCliente.setCellValueFactory(cellData -> new SimpleObjectProperty<>(cellData.getValue().getPrestamo().getFkRutCliente()));

        TableColumn<PrestamoTabla, String> colFechaIngreso = new TableColumn<>("Fecha Ingreso");
        colFechaIngreso.setCellValueFactory(cellData -> new SimpleObjectProperty<>(cellData.getValue().getPrestamo().getFechaIngreso()));

        TableColumn<PrestamoTabla, String> colFechaLimite = new TableColumn<>("Fecha limite");
        colFechaLimite.setCellValueFactory(cellData -> new SimpleObjectProperty<>(cellData.getValue().getPrestamo().getFechaLimite()));

        TableColumn<PrestamoTabla, Integer> colPrecio = new TableColumn<>("Valor");
        colPrecio.setCellValueFactory(cellData -> new SimpleObjectProperty<>(cellData.getValue().getEjemplar().getPrecioEjemplar()));

        tablaPrestamo.getColumns().addAll(
                colID,
                colNombre,
                colTipo,
                colRutCliente,
                colFechaIngreso,
                colFechaLimite,
                colPrecio
        );

        // ingreso de elementos a la tabla
        for(Prestamo p : prestamos){
            try(Connection con = DatabaseConnection.getConnection()){
                String sql = "select * from ejemplar e inner join producto p on e.fk_id_producto = p.id_producto where e.id_ejemplar = ?";
                PreparedStatement pst = con.prepareStatement(sql);
                pst.setString(1,p.getFkIdEjemplar());
                ResultSet rs = pst.executeQuery();

                if(rs.next()){
                    Ejemplar ej = new Ejemplar(
                            rs.getString("id_ejemplar"),//String idEjemplar
                            rs.getInt("fk_id_producto"),//int fkIdProducto
                            rs.getInt("dv_ejemplar"),//int dvEjemplar
                            rs.getString("estado_ejemplar"),//String estadoEjemplar
                            rs.getInt("precio_ejemplar"),//int precioEjemplar
                            rs.getInt("dias_prestamo"),//int diasPrestamo
                            rs.getString("nombre_producto"),//String nombreEjemplar
                            rs.getInt("anio_producto"),//int anioEjemplar
                            rs.getString("tipo_producto")//String tipoEjemplar
                    );
                    listaPrestamo.add(new PrestamoTabla(ej,p));
                }
            }catch (SQLException e) {
                System.out.println("Error !");
            }
        }
        tablaPrestamo.setItems(listaPrestamo);

        // elementos vista
        Label lblCarrito = new Label("Mi Carrito");
        lblCarrito.setFont(new Font("News Gothic MT",15));
        Label lblTotal = new Label("Total =          $"+calcularTotal(listaPrestamo));
        lblTotal.setFont(new Font("News Gothic MT",15));
        Label lblError = new Label();

        Button btnEliminar = new Button("Quitar producto");
        HBox boxTotal = new HBox(btnEliminar, lblTotal);
        boxTotal.setSpacing(300);

        // BORRAR
        btnEliminar.setOnAction(event -> {
            PrestamoTabla seleccionado = tablaPrestamo.getSelectionModel().getSelectedItem();
            if(seleccionado == null){
                lblError.setText("Seleccione un elemento a eliminar primero.");
            }else {
                listaPrestamo.remove(seleccionado);
                lblError.setText("Producto eliminado correctamente.");
                tablaPrestamo.setItems(listaPrestamo);
                lblTotal.setText("Total =          $"+calcularTotal(listaPrestamo));
            }
        });

        // botón venta realizada?
        Button btnComprar = new Button("Comprar");
        btnComprar.setMinWidth(150);
        btnComprar.setOnAction(event -> {
            //verificacion lista no está vacía
            if(listaPrestamo.isEmpty()){
                lblError.setText("No se puede generar compra de una lista vacía");
            }else {
                try (Connection con = DatabaseConnection.getConnection()) {
                    // generar boleta id_boleta auto_increment, fecha_emision, total int, fk_rut_cliente int, fk_rut_empleado
                    String fecha = listaPrestamo.get(0).getPrestamo().getFechaIngreso();
                    int rutCliente = listaPrestamo.get(0).getPrestamo().getFkRutCliente();
                    String sql = "insert into boleta(fecha_emision,total,fk_rut_cliente,fk_rut_empleado) values (?,?,?,?)";
                    PreparedStatement pst = con.prepareStatement(sql);
                    pst.setString(1,fecha);
                    pst.setInt(2,calcularTotal(listaPrestamo));
                    pst.setInt(3,rutCliente);
                    pst.setInt(4,sesionEmpleado.getRutEmpleado());
                    pst.executeUpdate();

                    //guardar valor de boleta
                    sql = "select last_insert_id()";
                    pst = con.prepareStatement(sql);
                    ResultSet rs = pst.executeQuery();
                    rs.next();
                    int idBoleta = rs.getInt(1);

                    //por cada elemento de la lista es un insertsisisisi
                    for (PrestamoTabla p : listaPrestamo) {
                        sql = "insert into prestamo(fk_id_ejemplar,fecha_ingreso,fecha_limite,fk_rut_cliente) values(?,?,?,?)";
                        pst = con.prepareStatement(sql);
                        pst.setString(1, p.getPrestamo().getFkIdEjemplar());
                        pst.setString(2, p.getPrestamo().getFechaIngreso());
                        pst.setString(3, p.getPrestamo().getFechaLimite());
                        pst.setString(4, String.valueOf(p.getPrestamo().getFkRutCliente()));
                        pst.executeUpdate();

                        //guardar el ultimo id de prestamo
                        sql = "select last_insert_id()";
                        pst = con.prepareStatement(sql);
                        rs = pst.executeQuery();
                        rs.next();
                        int idPrestamo = rs.getInt(1);

                        // establecer los ejemplares como "rentados"
                        sql = "update ejemplar set estado_ejemplar = ? where id_ejemplar = ?";
                        pst = con.prepareStatement(sql);
                        pst.setString(1, p.getEjemplar().actualizarEstadoVenta());
                        pst.setString(2, p.getPrestamo().getFkIdEjemplar());
                        pst.executeUpdate();

                        sql = "insert into detalle_boleta_prestamo(fk_id_boleta,fk_id_prestamo) values (?,?)";
                        pst = con.prepareStatement(sql);
                        pst.setInt(1, idBoleta);
                        pst.setInt(2, idPrestamo);
                        pst.executeUpdate();

                        BoletaView boletaView = new BoletaView();
                        boletaView.pantallaBoleta(idBoleta, stage);
                    }
                } catch (SQLException e) {
                    System.out.println("Error !");
                }
            }
        });


        Button btnVolver = new Button("Volver a la venta");
        btnVolver.setOnAction(event -> {
            Venta venta = new Venta();
            venta.pantallaVenta(stage);
        });
        btnVolver.setMinWidth(150);

        HBox boxBotonesAbajo = new HBox(btnVolver,btnComprar);
        boxBotonesAbajo.setSpacing(260);


        //final eee
        VBox boxPrincipal = new VBox(
                lblCarrito,
                tablaPrestamo,
                boxTotal,
                lblError,
                boxBotonesAbajo
        );
        boxPrincipal.setPadding(new Insets(20,20,20,20));
        boxPrincipal.setSpacing(15);

        Scene scene = new Scene(boxPrincipal, 600,500);
        stage.setTitle("Carrito - Narra VideoClub");
        stage.setScene(scene);
        stage.show();
    }
}
