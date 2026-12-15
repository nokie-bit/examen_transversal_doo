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
import javafx.scene.text.Font;
import javafx.stage.Stage;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class DevolucionView {
    public void pantallaDevolucion (Stage stage){
        Empleado sesionEmpleado = Sesion.getEmpleadoActual();

        //just in case
        Pelicula pelicula = new Pelicula();
        Serie serie = new Serie();
        
        ObservableList<PrestamoTabla> listaDevolucion = FXCollections.observableArrayList();
        
        TableView<PrestamoTabla> tablaDevolucion = new TableView<>();
        
        TableColumn<PrestamoTabla, String> colID = new TableColumn<>("ID");
        colID.setCellValueFactory(cellData -> new SimpleObjectProperty<>(cellData.getValue().getPrestamo().getFkIdEjemplar()));
        colID.setMaxWidth(50);

        TableColumn<PrestamoTabla, String> colNombre = new TableColumn<>("Nombre");
        colNombre.setCellValueFactory(cellData -> new SimpleObjectProperty<>(cellData.getValue().getEjemplar().getNombreEjemplar()));
        colNombre.setMinWidth(140);

        TableColumn<PrestamoTabla, String> colTipo = new TableColumn<>("Tipo");
        colTipo.setCellValueFactory(cellData -> new SimpleObjectProperty<>(cellData.getValue().getEjemplar().getTipoEjemplar()));
        colTipo.setMaxWidth(65);

        TableColumn<PrestamoTabla, Integer> colRutCliente = new TableColumn<>("RUT Cliente");
        colRutCliente.setCellValueFactory(cellData -> new SimpleObjectProperty<>(cellData.getValue().getPrestamo().getFkRutCliente()));
        colRutCliente.setMaxWidth(80);

        TableColumn<PrestamoTabla, String> colFechaIngreso = new TableColumn<>("Fecha Ingreso");
        colFechaIngreso.setCellValueFactory(cellData -> new SimpleObjectProperty<>(cellData.getValue().getPrestamo().getFechaIngreso()));
        colFechaIngreso.setMaxWidth(100);

        TableColumn<PrestamoTabla, String> colFechaLimite = new TableColumn<>("Fecha limite");
        colFechaLimite.setCellValueFactory(cellData -> new SimpleObjectProperty<>(cellData.getValue().getPrestamo().getFechaLimite()));
        colFechaLimite.setMaxWidth(100);

        tablaDevolucion.getColumns().addAll(
                colID,
                colNombre,
                colTipo,
                colRutCliente,
                colFechaIngreso,
                colFechaLimite
        );
        tablaDevolucion.setMaxHeight(55);
        tablaDevolucion.setMaxWidth(500);
        
        // hacer búsqueda
        Label lblErrorBusqueda = new Label();
        Label lblRutCliente = new Label("Rut cliente (sin guión ni dv)");
        Label lblIdEjemplar = new Label("Ingrese id ejemplar");
        HBox boxLabel = new HBox(lblRutCliente,lblIdEjemplar);
        boxLabel.setSpacing(35);
        
        TextField txtRutCliente = new TextField();
        txtRutCliente.setMinWidth(150);
        TextField txtIdEjemplar = new TextField();
        txtIdEjemplar.setMaxWidth(80);
        
        HBox boxBusquedaRut = new HBox(txtRutCliente, txtIdEjemplar);
        boxBusquedaRut.setSpacing(30);
        
        Button btnBusqueda = new Button("Buscar");
        btnBusqueda.setMinWidth(150);
        HBox boxBotonBusqueda = new HBox(btnBusqueda);
        boxBotonBusqueda.setPadding(new Insets(0,0,0,50));
        
        VBox boxBuscar = new VBox(boxLabel,boxBusquedaRut,boxBotonBusqueda,lblErrorBusqueda);
        boxBuscar.setSpacing(5);
        boxBuscar.setPadding(new Insets(0,0,0,110));
        // ---------------------------------------------------------------------------------------- Acción botón buscar
        btnBusqueda.setOnAction(event -> {
            listaDevolucion.clear();
            boolean verificacion = true;
            if(txtRutCliente.getText().isEmpty() || txtIdEjemplar.getText().isEmpty()){
                lblErrorBusqueda.setText("Casillas no pueden estar vacías");
                verificacion = false;
            } else if (txtIdEjemplar.getText().length()>6 || txtIdEjemplar.getText().length()<6) {
                lblErrorBusqueda.setText("Ingreso id ejemplar debe estar en formato");
                verificacion = false;
            } else if (!txtIdEjemplar.getText().contains("-")) {
                lblErrorBusqueda.setText("Ingreso id ejemplar debe estar en formato");
                verificacion = false;
            }
            try{
                Integer.parseInt(txtRutCliente.getText());
            } catch (NumberFormatException e) {
                lblErrorBusqueda.setText("Ingrese correctamente el rut sin puntos ni guión");
                verificacion = false;
            }
            if(verificacion){
                try (Connection con = DatabaseConnection.getConnection()) {
                    String sql = "select * from prestamo p " +
                            "inner join ejemplar ej on p.fk_id_ejemplar = ej.id_ejemplar " +
                            "inner join producto pr on ej.fk_id_producto = pr.id_producto " +
                            "where p.fk_rut_cliente = ? and p.fk_id_ejemplar = ?";
                    PreparedStatement pst = con.prepareStatement(sql);
                    pst.setString(1, txtRutCliente.getText());
                    pst.setString(2, txtIdEjemplar.getText());
                    ResultSet rs = pst.executeQuery();
                    if(rs.next()) {
                        if(rs.getString("estado_ejemplar").equals("Disponible") || rs.getString("estado_ejemplar").equals("En revisión")){
                            verificacion = false;
                            lblErrorBusqueda.setText("No se encontraron resultados.");
                        }
                    }
                } catch (SQLException e) {
                    System.out.println("Error !");
                }
            }
            if(verificacion) {
                try (Connection con = DatabaseConnection.getConnection()) {
                    String sql = "select * from prestamo p " +
                            "inner join ejemplar ej on p.fk_id_ejemplar = ej.id_ejemplar " +
                            "inner join producto pr on ej.fk_id_producto = pr.id_producto " +
                            "where p.fk_rut_cliente = ? and p.fk_id_ejemplar = ?";
                    PreparedStatement pst = con.prepareStatement(sql);
                    pst.setString(1, txtRutCliente.getText());
                    pst.setString(2, txtIdEjemplar.getText());
                    ResultSet rs = pst.executeQuery();
                    if(rs.next()){
                        Prestamo prestamo = new Prestamo(
                                rs.getInt("id_prestamo"), //int idPrestamo
                                rs.getString("fk_id_ejemplar"), //String fkIdEjemplar
                                rs.getInt("fk_rut_cliente"), //int fkRutCliente
                                rs.getString("fecha_ingreso"), //String fechaIngreso
                                rs.getString("fecha_limite") //String fechaLimite
                        );

                        Ejemplar ejemplar = new Ejemplar(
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
                        listaDevolucion.add(new PrestamoTabla(ejemplar,prestamo));
                        txtIdEjemplar.clear();
                        txtRutCliente.clear();

                        if(ejemplar.getTipoEjemplar().equals("Película")){
                            sql = "select * from pelicula p " +
                                    "inner join producto pr on p.fk_id_producto = pr.id_producto " +
                                    "where p.fk_id_producto = ?";
                            pst = con.prepareStatement(sql);
                            pst.setInt(1,ejemplar.getFkIdProducto());
                            rs = pst.executeQuery();
                            pelicula.setIdProducto(ejemplar.getFkIdProducto());
                            pelicula.setNombreProducto(ejemplar.getNombreEjemplar());
                            pelicula.setAnioProducto(ejemplar.getAnioEjemplar());
                            pelicula.setTipoProducto(ejemplar.getTipoEjemplar());
                            if(rs.next()){
                                pelicula.setDirector(rs.getString("director"));
                                pelicula.setDuracion(rs.getInt("duracion"));
                            }
                        }else {
                            sql = "select * from serie s " +
                                    "inner join producto pr on s.fk_id_producto = pr.id_producto " +
                                    "where s.fk_id_producto = ?";
                            pst = con.prepareStatement(sql);
                            pst.setInt(1,ejemplar.getFkIdProducto());
                            rs = pst.executeQuery();
                            serie.setIdProducto(ejemplar.getFkIdProducto());
                            serie.setNombreProducto(ejemplar.getNombreEjemplar());
                            serie.setAnioProducto(ejemplar.getAnioEjemplar());
                            serie.setTipoProducto(ejemplar.getTipoEjemplar());
                            if(rs.next()) {
                                serie.setSaga(rs.getString("saga"));
                                serie.setNroTemporada(rs.getInt("nro_temporada"));
                                serie.setNroEpisodios(rs.getInt("nro_episodios"));
                            }
                        }
                    }else {
                        lblErrorBusqueda.setText("Producto no encontrado");
                    }
                } catch (SQLException e) {
                    System.out.println("Error !");
                }
            }
            tablaDevolucion.setItems(listaDevolucion);
        });

        // otras cosas blep
        Label lblDevolucion = new Label("Generar Devolución");
        lblDevolucion.setFont(new Font("News Gothic MT",15));

        Label lblDias = new Label("Días atraso:");
        TextField txtDias = new TextField();

        TextField txtValorCalculo = new TextField();
        txtValorCalculo.setDisable(true);

        Label lblFecha = new Label("Ingresar fecha hoy (aaaa-mm-dd): ");
        TextField txtFecha = new TextField();

        HBox boxFecha = new HBox(lblFecha,txtFecha);
        boxFecha.setSpacing(5);

        HBox boxTFCalculo = new HBox(txtDias,txtValorCalculo);
        boxTFCalculo.setSpacing(25);

        Button btnCalcular = new Button("Calcular");
        btnCalcular.setMinWidth(150);
        HBox boxBotonCalcular = new HBox(btnCalcular);
        boxBotonCalcular.setPadding(new Insets(0,0,0,80));

        VBox boxCalculo = new VBox(lblDias,boxTFCalculo,boxFecha,boxBotonCalcular);
        boxCalculo.setPadding(new Insets(0,0,0,80));

        Label lblError = new Label();

        btnCalcular.setOnAction(event -> {
            if(listaDevolucion.isEmpty()){
                lblError.setText("Error. No se ha podido realizar la acción, rellene los campos correctamente");
            } else {
                try {
                    if (txtDias.getText().isEmpty() || txtFecha.getText().isEmpty()) {
                        lblError.setText("Ingrese cantidad de días a calcular");
                    } else if (Integer.parseInt(txtDias.getText())<0) {
                        lblError.setText("Cantidad de días debe ser >= 0");
                    } else if (!txtFecha.getText().contains("-")) {
                        lblError.setText("Ingrese correctamente la fecha, en formato aaaa-mm-dd");
                    } else {
                        int diasAtraso = Integer.parseInt(txtDias.getText());
                        if (listaDevolucion.get(0).getEjemplar().getTipoEjemplar().equals("Película")) {
                            txtValorCalculo.setText(String.valueOf(pelicula.calcularAtraso(diasAtraso, listaDevolucion.get(0).getEjemplar().getPrecioEjemplar())));
                        } else if (listaDevolucion.get(0).getEjemplar().getTipoEjemplar().equals("Serie")) {
                            txtValorCalculo.setText(String.valueOf(serie.calcularAtraso(diasAtraso, listaDevolucion.get(0).getEjemplar().getPrecioEjemplar())));
                        }
                    }
                } catch (NumberFormatException e) {
                    lblError.setText("Campo 'Días atraso' debe ser numérico-");
                }
            }
        });

        // boton pagar
        Button btnPagar = new Button("Pagar");
        btnPagar.setMinWidth(150);
        btnPagar.setOnAction(event -> {
            //verificacion lista no está vacía
            if(listaDevolucion.isEmpty() || txtDias.getText().isEmpty() || txtFecha.getText().isEmpty()){
                lblError.setText("No se puede generar compra con elementos vacíos");
            }else {
                try (Connection con = DatabaseConnection.getConnection()) {
                    // generar boleta id_boleta auto_increment, fecha_emision, total int, fk_rut_cliente int, fk_rut_empleado
                    String fecha = txtFecha.getText();
                    int rutCliente = listaDevolucion.get(0).getPrestamo().getFkRutCliente();
                    String sql = "insert into boleta(fecha_emision,total,fk_rut_cliente,fk_rut_empleado) values (?,?,?,?)";
                    PreparedStatement pst = con.prepareStatement(sql);
                    pst.setString(1,fecha);
                    pst.setInt(2, Integer.parseInt(txtValorCalculo.getText()));
                    pst.setInt(3,rutCliente);
                    pst.setInt(4,sesionEmpleado.getRutEmpleado());
                    pst.executeUpdate();

                    //guardar valor de boleta
                    sql = "select last_insert_id()";
                    pst = con.prepareStatement(sql);
                    ResultSet rs = pst.executeQuery();
                    rs.next();
                    int idBoleta = rs.getInt(1);

                    sql = "select id_prestamo from prestamo where fk_id_ejemplar = ? and fk_rut_cliente = ?";
                    pst = con.prepareStatement(sql);
                    pst.setString(1,listaDevolucion.get(0).getEjemplar().getIdEjemplar());
                    pst.setInt(2,listaDevolucion.get(0).getPrestamo().getFkRutCliente());
                    rs = pst.executeQuery();
                    rs.next();
                    int idPrestamo = rs.getInt(1);

                    sql = "insert into devolucion(fk_id_prestamo,dias_atraso,total_pagar,fk_id_boleta) values(?,?,?,?)";
                    pst = con.prepareStatement(sql);
                    pst.setInt(1, idPrestamo);
                    pst.setString(2, txtDias.getText());
                    pst.setString(3, txtValorCalculo.getText());
                    pst.setInt(4, idBoleta);
                    pst.executeUpdate();

                    // establecer los ejemplares como "En revisión"
                    sql = "update ejemplar set estado_ejemplar = 'En revisión' where id_ejemplar = ?";
                    pst = con.prepareStatement(sql);
                    pst.setString(1, listaDevolucion.get(0).getEjemplar().getIdEjemplar());
                    pst.executeUpdate();

                    BoletaView boletaView = new BoletaView();
                    boletaView.pantallaBoletaDevolucion(idBoleta, stage);

                } catch (SQLException e) {
                    System.out.println("Error !");
                }
            }
        });


        Button btnVolver = new Button("Volver");
        btnVolver.setOnAction(event -> {
            Menu menu = new Menu();
            menu.pantallaMenu(stage);
        });
        btnVolver.setMinWidth(150);

        HBox boxBotonesFinal = new HBox(btnVolver, btnPagar);
        boxBotonesFinal.setSpacing(200);

        //final eee
        VBox boxPrincipal = new VBox(
                lblDevolucion,
                tablaDevolucion,
                boxBuscar,
                boxCalculo,
                lblError,
                boxBotonesFinal
        );
        boxPrincipal.setPadding(new Insets(20,25,20,25));

        Scene scene = new Scene(boxPrincipal, 550,350);
        stage.setTitle("Devolución - Narra VideoClub");
        stage.setScene(scene);
        stage.show();
    }
}
