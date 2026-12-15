package com.example.prueba_transversal.views;

import com.example.prueba_transversal.controller.DatabaseConnection;
import com.example.prueba_transversal.model.*;
import javafx.beans.property.SimpleObjectProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.sql.*;

public class Venta {
    public void pantallaVenta (Stage stage){
        Empleado sesionEmpleado = Sesion.getEmpleadoActual();

        // ============================================================================================================= Lado IZQUIERDO
        ObservableList<Ejemplar> listaVentas = FXCollections.observableArrayList();
        // -------------------------------------------------------------------------------------------------------------- TABLEVIEW VENTAS

        TableView<Ejemplar> tablaVentas = new TableView<>();

        TableColumn<Ejemplar, String> colNombre = new TableColumn<>("Nombre");
        colNombre.setCellValueFactory(cellData -> new SimpleObjectProperty<>(cellData.getValue().getNombreEjemplar()));
        colNombre.setMinWidth(160);

        TableColumn<Ejemplar, String> colId = new TableColumn<>("ID Ejemplar");
        colId.setCellValueFactory(cellData -> new SimpleObjectProperty<>(cellData.getValue().getIdEjemplar()));
        colId.setMinWidth(70);

        TableColumn<Ejemplar, Integer> colAnio = new TableColumn<>("Año");
        colAnio.setCellValueFactory(cellData -> new SimpleObjectProperty<>(cellData.getValue().getAnioEjemplar()));
        colAnio.setMinWidth(50);

        TableColumn<Ejemplar, String> colTipo = new TableColumn<>("Tipo");
        colTipo.setCellValueFactory(cellData -> new SimpleObjectProperty<>(cellData.getValue().getTipoEjemplar()));
        colTipo.setMinWidth(65);

        TableColumn<Ejemplar, Integer> colDias = new TableColumn<>("Días");
        colDias.setCellValueFactory(cellData -> new SimpleObjectProperty<>(cellData.getValue().getDiasPrestamo()));
        colDias.setMinWidth(50);

        TableColumn<Ejemplar, Integer> colPrecio = new TableColumn<>("Precio");
        colPrecio.setCellValueFactory(cellData -> new SimpleObjectProperty<>(cellData.getValue().getPrecioEjemplar()));
        colPrecio.setMinWidth(50);

        TableColumn<Ejemplar, String> colEstado = new TableColumn<>("Estado");
        colEstado.setCellValueFactory(cellData -> new SimpleObjectProperty<>(cellData.getValue().getEstadoEjemplar()));
        colEstado.setMinWidth(85);


        tablaVentas.getColumns().addAll(
                colNombre,
                colId,
                colAnio,
                colTipo,
                colDias,
                colPrecio,
                colEstado
        );

        // conexión
        try(Connection con = DatabaseConnection.getConnection()){
            String sql = "select * from ejemplar e inner join producto p on e.fk_id_producto = p.id_producto where e.estado_ejemplar = 'Disponible'";
            PreparedStatement pst = con.prepareStatement(sql);
            ResultSet rs = pst.executeQuery();
            while (rs.next()){
                listaVentas.add(new Ejemplar(
                        rs.getString("id_ejemplar"),
                        rs.getInt("fk_id_producto"),
                        rs.getInt("dv_ejemplar"),
                        rs.getString("estado_ejemplar"),
                        rs.getInt("precio_ejemplar"),
                        rs.getInt("dias_prestamo"),
                        rs.getString("nombre_producto"),
                        rs.getInt("anio_producto"),
                        rs.getString("tipo_producto")
                ));
            }
        }catch (SQLException e){
            System.out.println("Error !");
        }
        tablaVentas.setItems(listaVentas);
        tablaVentas.setMinHeight(600);
        tablaVentas.setMinWidth(530);
        tablaVentas.setMaxWidth(535);

        // refrescar tabla
        Button btnRefrescar = new Button("Refrescar");
        btnRefrescar.setOnAction(event -> {
            tablaVentas.getItems().clear();
            try(Connection con = DatabaseConnection.getConnection()){
                String sql = "select * from ejemplar e inner join producto p on e.fk_id_producto = p.id_producto";
                PreparedStatement pst = con.prepareStatement(sql);
                ResultSet rs = pst.executeQuery();
                while (rs.next()) {
                    listaVentas.add(new Ejemplar(
                            rs.getString("id_ejemplar"),
                            rs.getInt("fk_id_producto"),
                            rs.getInt("dv_ejemplar"),
                            rs.getString("estado_ejemplar"),
                            rs.getInt("precio_ejemplar"),
                            rs.getInt("dias_prestamo"),
                            rs.getString("nombre_producto"),
                            rs.getInt("anio_producto"),
                            rs.getString("tipo_producto")
                    ));
                }
            }catch (SQLException e){
                System.out.println("Error !");
            }
            tablaVentas.setItems(listaVentas);
        });
        btnRefrescar.setMinWidth(150);

        Button btnVolver = new Button("Volver");
        btnVolver.setOnAction(event -> {
            Menu menu = new Menu();
            menu.pantallaMenu(stage);
        });
        btnVolver.setMinWidth(150);

        HBox boxBotonesIzquierdo = new HBox(btnVolver,btnRefrescar);
        boxBotonesIzquierdo.setSpacing(235);

        // =========================================================================================================== LADO DERECHO

        // -------------------------------------------- hacer búsqueda
        Label lblErrorBusqueda = new Label();
        Label lblBusqueda = new Label("Búsqueda por ID");
        TextField txtBusqueda = new TextField();
        Button btnBusqueda = new Button("Buscar");
        VBox boxBuscar = new VBox(lblBusqueda, txtBusqueda, btnBusqueda, lblErrorBusqueda);
        boxBuscar.setSpacing(5);
        boxBuscar.setPadding(new Insets(15,0,15,0));
        btnBusqueda.setOnAction(event -> {
            boolean verificacion = true;
            if(txtBusqueda.getText().isEmpty()){
                lblErrorBusqueda.setText("Casilla de búsqueda no puede estar vacía");
                verificacion = false;
            }
            try{
                int busqueda = Integer.parseInt(txtBusqueda.getText());
            } catch (NumberFormatException e) {
                lblErrorBusqueda.setText("Búsqueda sólo puede ser numérica con ID");
                verificacion = false;
            }
            if(verificacion) {
                tablaVentas.getItems().clear();
                try (Connection con = DatabaseConnection.getConnection()) {
                    String sql = "select * from ejemplar e inner join producto p on e.fk_id_producto = p.id_producto where p.id_producto = ?";
                    PreparedStatement pst = con.prepareStatement(sql);
                    pst.setString(1, txtBusqueda.getText());
                    ResultSet rs = pst.executeQuery();
                    while (rs.next()) {
                        listaVentas.add(new Ejemplar(
                                rs.getString("id_ejemplar"),
                                rs.getInt("fk_id_producto"),
                                rs.getInt("dv_ejemplar"),
                                rs.getString("estado_ejemplar"),
                                rs.getInt("precio_ejemplar"),
                                rs.getInt("dias_prestamo"),
                                rs.getString("nombre_producto"),
                                rs.getInt("anio_producto"),
                                rs.getString("tipo_producto")
                        ));
                    }
                } catch (SQLException e) {
                    System.out.println("Error !");
                }
                tablaVentas.setItems(listaVentas);

            }
        });

        Label lblMuestraInfo = new Label("Información producto");
        TextArea taMuestraInfo = new TextArea();
        taMuestraInfo.setDisable(true);
        taMuestraInfo.setMinHeight(225);
        VBox boxMuestraInfo = new VBox(lblMuestraInfo, taMuestraInfo);

        //info extra q necesito -rutcliente (con dv aunque sea estético), fecha ingreso fechalimite aaaa-mm-dd
        Label lblError = new Label();

        Label lblRut = new Label("Ingrese rut del cliente");
        TextField txtRut = new TextField();
        txtRut.setMinWidth(190);
        TextField txtDV = new TextField();
        txtDV.setMaxWidth(40);
        Label lblGuion = new Label(" - ");
        HBox boxRutCompleto = new HBox(txtRut, lblGuion, txtDV);
        VBox boxRut = new VBox(lblRut,boxRutCompleto);

        Label lblFechas = new Label("Ingrese las fechas en formato aaaa-mm-dd");
        lblFechas.setDisable(true);
        Label lblFechaIngreso = new Label("Fecha ingreso:");
        TextField txtFechaIngreso = new TextField();
        VBox boxFechaIngreso = new VBox(lblFechaIngreso,txtFechaIngreso);
        Label lblFechaLimite = new Label("Fecha límite:");
        TextField txtFechaLimite = new TextField();
        VBox boxFechaLimite = new VBox(lblFechaLimite, txtFechaLimite);
        HBox boxFechas = new HBox(boxFechaIngreso, boxFechaLimite);
        boxFechas.setSpacing(5);


        // hacer el de conseguir la info por el click en la tabla
        ObservableList<Prestamo> carrito = FXCollections.observableArrayList();

        tablaVentas.setOnMouseClicked(event -> {
            Ejemplar ej = tablaVentas.getSelectionModel().getSelectedItem();
            String cadena = "\n\n";
            String tipo = ej.getTipoEjemplar();
            String nombre = ej.getNombreEjemplar();
            String anio = String.valueOf(ej.getAnioEjemplar());
            String id = ej.getIdEjemplar();
            String idProducto = String.valueOf(ej.getFkIdProducto());
            String director = ""; String duracion = "";
            String saga = ""; String nroTemporada = ""; String nroEpisodios = "";
            String precio = String.valueOf(ej.getPrecioEjemplar());
            String dias = String.valueOf(ej.getDiasPrestamo());
            if(ej.getTipoEjemplar().equals("Película")){
                try(Connection con = DatabaseConnection.getConnection()) {
                    String sql = "select * from pelicula where fk_id_producto = ?";
                    PreparedStatement pst = con.prepareStatement(sql);
                    pst.setString(1, idProducto);
                    ResultSet rs = pst.executeQuery();
                    if (rs.next()) {
                        director = rs.getString("director");
                        duracion = rs.getString("duracion");
                    }
                }catch(SQLException e){
                    System.out.println("Error !");
                }
            }else {
                try(Connection con = DatabaseConnection.getConnection()) {
                    String sql = "select * from serie where fk_id_producto = ?";
                    PreparedStatement pst = con.prepareStatement(sql);
                    pst.setString(1, idProducto);
                    ResultSet rs = pst.executeQuery();
                    if (rs.next()) {
                        saga = rs.getString("saga");
                        nroTemporada = rs.getString("nro_temporada");
                        nroEpisodios = rs.getString("nro_episodios");
                    }
                }catch(SQLException e){
                    System.out.println("Error !");
                }
            }
            cadena+= "Tipo: "+tipo+"\nNombre: "+nombre+"\nAño: "+anio+"             ID: "+id+"\n";
            if (ej.getTipoEjemplar().equals("Película")){
                cadena+="Director: "+director+"\nDuración: "+duracion+" minutos\n";
            }else {
                cadena+="Franquicia: "+saga+"\nNro. Temporada: "+nroTemporada+"     Nro. Episodios: "+nroEpisodios+"\n";
            }
            cadena+="-------------------------------\nPrecio: "+precio+"\nDías préstamo: "+dias;

            taMuestraInfo.setText(cadena);
        });


        //botones de agregar e ir
        Button btnAgregarCarrito = new Button("Agregar Carrito");
        Button btnIrCarrito = new Button("Ir al Carrito");
        btnAgregarCarrito.setMinWidth(100);
        btnIrCarrito.setMinWidth(100);
        HBox boxBotonesDerecho = new HBox(btnAgregarCarrito,btnIrCarrito);
        boxBotonesDerecho.setSpacing(50);

        // -------------------------------------------------------------------- boton agregar
        btnAgregarCarrito.setOnAction(event -> {
            //validaciones primero cliente
            boolean verificacion = true;
            if(txtRut.getText().isEmpty() || txtDV.getText().isEmpty()){
                lblError.setText("Casilla de rut no puede estar vacía");
                verificacion = false;
            }
            try{
                Integer.parseInt(txtRut.getText());
            } catch (NumberFormatException e) {
                lblError.setText("Ingrese correctamente el rut sin puntos ni guión");
                verificacion = false;
            }
            if(verificacion) {
                try (Connection con = DatabaseConnection.getConnection()) {
                    String sql = "select * from cliente where rut_cliente = ?";
                    PreparedStatement pst = con.prepareStatement(sql);
                    pst.setString(1, txtRut.getText());
                    ResultSet rs = pst.executeQuery();
                    if(!rs.next()){
                        lblError.setText("Error. Cliente no se encuentra registrado");
                        verificacion = false;
                    }
                } catch (SQLException e) {
                    System.out.println("Error !");
                }
            }
            if(verificacion){
                if(txtFechaIngreso.getText().length()<10 || txtFechaIngreso.getText().length() > 10
                || txtFechaLimite.getText().length()< 10 || txtFechaLimite.getText().length()> 10){
                    verificacion = false;
                    lblError.setText("Error. Siga el formato de la fecha, ejemplo: 2026-12-01");
                }
                if (txtFechaIngreso.getText().contains("a") || txtFechaIngreso.getText().contains("s") || txtFechaIngreso.getText().contains("d") || txtFechaIngreso.getText().contains("q") || txtFechaIngreso.getText().contains("z")
                        || txtFechaLimite.getText().contains("a") || txtFechaLimite.getText().contains("s") || txtFechaLimite.getText().contains("d") || txtFechaLimite.getText().contains("e") || txtFechaLimite.getText().contains("z")
                        || txtFechaLimite.getText().contains("e") || txtFechaLimite.getText().contains("i") || txtFechaLimite.getText().contains("o") || txtFechaLimite.getText().contains("u")
                        || txtFechaIngreso.getText().contains("e") || txtFechaIngreso.getText().contains("i") || txtFechaIngreso.getText().contains("o") || txtFechaIngreso.getText().contains("u")
                ){
                    verificacion = false;
                    lblError.setText("Error. Siga el formato de la fecha, ejemplo: 2026-12-01");
                } else if (!txtFechaIngreso.getText().contains("-") || !txtFechaLimite.getText().contains("-")) {
                    verificacion = false;
                    lblError.setText("Error. Siga el formato de la fecha, ejemplo: 2026-12-01");
                }
            }
            //termino validaciones
            if(verificacion){
                Ejemplar ej = tablaVentas.getSelectionModel().getSelectedItem();
                carrito.add(new Prestamo(
                        0,
                        ej.getIdEjemplar(),
                        Integer.parseInt(txtRut.getText()),
                        txtFechaIngreso.getText(),
                        txtFechaLimite.getText()
                ));
                lblError.setText("Agregado correctamente.");
            }
            txtFechaLimite.clear();
        });

        btnIrCarrito.setOnAction(event -> {
            Carrito carrito1 = new Carrito();
            carrito1.pantallaCarrito(carrito,stage);
        });


        //final eee

        VBox boxIzquierdo = new VBox(
                tablaVentas,
                boxBotonesIzquierdo
        );
        boxIzquierdo.setSpacing(15);
        boxIzquierdo.setPadding(new Insets(15,5,15,15));
        boxIzquierdo.setMinWidth(565);




        VBox boxDerecho = new VBox(
                boxBuscar,
                boxMuestraInfo,
                boxRut,
                boxFechas,
                lblFechas,
                boxBotonesDerecho,
                lblError
        );
        boxDerecho.setSpacing(15);
        boxDerecho.setPadding(new Insets(15,15,15,5));

        HBox boxPrincipal = new HBox(
                boxIzquierdo,
                boxDerecho
        );

        Scene scene = new Scene(boxPrincipal, 850,700);
        stage.setTitle("Prestamo - Narra VideoClub");
        stage.setScene(scene);
        stage.show();
    }
}
