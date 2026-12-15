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

public class Inventario {
    public void pantallaInventario (ObservableList<Ejemplar> ejemplares, Stage stage){
        // ============================================================================================================= Lado IZQUIERDO

        ObservableList<Ejemplar> listaGeneral = FXCollections.observableArrayList();

        // -------------------------------------------------------------------------------------------------------------- TABLEVIEW GENERAL

        TableView<Ejemplar> tablaGeneral = new TableView<>();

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


        tablaGeneral.getColumns().addAll(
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
            String sql = "select * from ejemplar e inner join producto p on e.fk_id_producto = p.id_producto";
            PreparedStatement pst = con.prepareStatement(sql);
            ResultSet rs = pst.executeQuery();
            while (rs.next()){
                listaGeneral.add(new Ejemplar(
                        rs.getString("id_ejemplar"), //String idEjemplar
                        rs.getInt("fk_id_producto"), // int fkIdProducto
                        rs.getInt("dv_ejemplar"), // int dvEjemplar
                        rs.getString("estado_ejemplar"), //String estadoEjemplar
                        rs.getInt("precio_ejemplar"), //int precioEjemplar
                        rs.getInt("dias_prestamo"), //int diasPrestamo
                        rs.getString("nombre_producto"), // String nombreEjemplar
                        rs.getInt("anio_producto"), //int anioEjemplar
                        rs.getString("tipo_producto")  //String tipoEjemplar
                ));
            }
        }catch (SQLException e){
            System.out.println("Error !");
        }
        tablaGeneral.setItems(listaGeneral);
        tablaGeneral.setMinHeight(600);
        tablaGeneral.setMinWidth(530);
        tablaGeneral.setMaxWidth(535);

        // cerrar sesion
        Button btnVolver = new Button("Volver");
        btnVolver.setOnAction(event -> {
            Menu menu = new Menu();
            menu.pantallaMenu(stage);
        });
        btnVolver.setMinWidth(150);


        // refrescar tabla
        Button btnRefrescar = new Button("Refrescar");
        btnRefrescar.setOnAction(event -> {
            tablaGeneral.getItems().clear();
            try(Connection con = DatabaseConnection.getConnection()){
                String sql = "select * from ejemplar e inner join producto p on e.fk_id_producto = p.id_producto";
                PreparedStatement pst = con.prepareStatement(sql);
                ResultSet rs = pst.executeQuery();
                while (rs.next()) {
                    listaGeneral.add(new Ejemplar(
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
            tablaGeneral.setItems(listaGeneral);
        });
        btnRefrescar.setMinWidth(150);


        VBox boxVIzquierdo = new VBox(
                tablaGeneral,
                btnRefrescar
        );
        boxVIzquierdo.setSpacing(15);
        boxVIzquierdo.setPadding(new Insets(15,15,15,15));
        boxVIzquierdo.setMinWidth(565);

        // ============================================================================================================= LADO DERECHO


        // ------------------------------------------------ Menú Lado Derecho

        Button btnCatalogo = new Button("Administrar Catálogo");
        btnCatalogo.setMinWidth(200);
        btnCatalogo.setMinHeight(30);

        Button btnEjemplar = new Button("Administrar Ejemplares");
        btnEjemplar.setMinWidth(200);
        btnEjemplar.setMinHeight(30);

        Button btnAniadir = new Button("Ingresar Producto");
        btnAniadir.setMinWidth(200);
        btnAniadir.setMinHeight(30);

        VBox boxBotonesMenu = new VBox(btnCatalogo,btnEjemplar, btnAniadir, btnVolver);
        boxBotonesMenu.setSpacing(50);

        boxBotonesMenu.setPadding(new Insets(195,0,0,30));
        // -------------------------------- pantalla inicio aki ?????
        VBox boxVDerecha = new VBox(boxBotonesMenu);



        //-------------------------------------------------------------------------------------------------------------- AÑADIR :p
        Label lblErrorAniadir = new Label();
        
        Label lblPelicula = new Label("Película");
        Label lblSerie = new Label("Serie");
        HBox boxLabelTipo = new HBox(lblPelicula,lblSerie);
        boxLabelTipo.setSpacing(90);

        RadioButton rbPelicula = new RadioButton();
        RadioButton rbSerie = new RadioButton();
        ToggleGroup tgTipo = new ToggleGroup();
        rbPelicula.setToggleGroup(tgTipo);
        rbSerie.setToggleGroup(tgTipo);
        HBox boxRadioButtonTipo = new HBox(rbPelicula,rbSerie);
        boxRadioButtonTipo.setSpacing(107);
        boxRadioButtonTipo.setPadding(new Insets(0,0,0,13));

        VBox boxTipo = new VBox(boxLabelTipo,boxRadioButtonTipo);
        boxTipo.setSpacing(5);
        boxTipo.setPadding(new Insets(0,0,0,35));

        // info básica producto ._.
        Label lblNombre = new Label("Nombre");
        TextField txtNombre = new TextField();
        VBox boxNombre = new VBox(lblNombre,txtNombre);
        boxNombre.setSpacing(10);

        Label lblAnio = new Label("Año");
        TextField txtAnio = new TextField();
        VBox boxAnio = new VBox(lblAnio,txtAnio);
        boxAnio.setSpacing(5);

        // info ejemplar

        Label lblCopias = new Label("Cantidad de Copias");
        TextField txtCopias = new TextField();
        VBox boxCopias = new VBox(lblCopias,txtCopias);
        boxCopias.setSpacing(5);

        HBox boxAnioCopias = new HBox(boxAnio,boxCopias);
        boxAnioCopias.setSpacing(15);

        Label lblPecio = new Label("Precio");
        TextField txtPrecio = new TextField();
        VBox boxPrecio = new VBox(lblPecio,txtPrecio);
        boxPrecio.setSpacing(5);

        Label lblDias = new Label("Días Prestamo");
        TextField txtDias = new TextField();
        VBox boxDias = new VBox(lblDias,txtDias);
        boxDias.setSpacing(5);

        HBox boxPrecioDias = new HBox(boxPrecio,boxDias);
        boxPrecioDias.setSpacing(15);

        VBox boxInfoProducto = new VBox(boxNombre,boxAnioCopias,boxPrecioDias);
        boxInfoProducto.setSpacing(10);

        // info película
        // String director, int duracion
        Label lblPeliculaFormulario = new Label("-------- Película --------");
        lblPeliculaFormulario.setFont(new Font("News Gothic MT",15));

        Label lblDirector = new Label("Director");
        TextField txtDirector = new TextField();
        VBox boxDirector = new VBox(lblDirector,txtDirector);
        boxDirector.setSpacing(5);

        Label lblDuracion = new Label("Duración");
        TextField txtDuracion = new TextField();
        VBox boxDuracion = new VBox(lblDuracion,txtDuracion);
        boxDuracion.setSpacing(5);

        VBox boxPelicula = new VBox(lblPeliculaFormulario,boxDirector,boxDuracion);
        boxPelicula.setSpacing(10);

        // info serie
        // String saga, int nro temp, int nro episodios

        Label lblSerieFormulario = new Label("--------- Serie ---------");
        lblSerieFormulario.setFont(new Font("News Gothic MT",15));

        Label lblSaga = new Label("Franquicia");
        TextField txtSaga = new TextField();
        VBox boxSaga = new VBox(lblSaga,txtSaga);
        boxSaga.setSpacing(5);

        Label lblTemporada = new Label("Nro. Temporada");
        TextField txtTemporada = new TextField();
        VBox boxTemporada = new VBox(lblTemporada,txtTemporada);
        boxTemporada.setSpacing(5);

        Label lblEpisodios = new Label("Nro. Episodios");
        TextField txtEpisodios = new TextField();
        VBox boxEpisodios = new VBox(lblEpisodios,txtEpisodios);
        boxEpisodios.setSpacing(5);

        HBox boxTemporadaEpisodios = new HBox(boxTemporada,boxEpisodios);
        boxTemporadaEpisodios.setSpacing(15);

        VBox boxSerie = new VBox(lblSerieFormulario,boxSaga,boxTemporadaEpisodios);
        boxSerie.setSpacing(10);

        // set disable
        rbPelicula.setOnAction(event -> {
            boxPelicula.setDisable(false);
            boxSerie.setDisable(true);
        });

        rbSerie.setOnAction(event -> {
            boxPelicula.setDisable(true);
            boxSerie.setDisable(false);
        });

        // setear botón de ingresar info a la base de datos
        Button btnRegistrar = new Button("Registrar");

        btnRegistrar.setOnAction(event -> {
            // verificar si los campos no están vacíos
            boolean verificacion = true;
            if(txtNombre.getText().isEmpty() || txtAnio.getText().isEmpty() || txtCopias.getText().isEmpty()||
            txtPrecio.getText().isEmpty() || txtDias.getText().isEmpty()){
                lblErrorAniadir.setText("No pueden existir campos vacíos");
                verificacion = false;
            }else {
                try {
                    int anio = Integer.parseInt(txtAnio.getText());
                    int copias = Integer.parseInt(txtCopias.getText());
                    int precio = Integer.parseInt(txtPrecio.getText());
                    int dias = Integer.parseInt(txtDias.getText());
                } catch (NumberFormatException e) {
                    lblErrorAniadir.setText("Los campos 'Año', 'Cantidad de Copias',\n'Precio', 'Días Prestamo', 'Nro. Temporadas'\no 'Nro. Episodios' deben ser valores numéricos.");
                    verificacion = false;
                }

                if (verificacion) {
                    if (rbPelicula.isSelected()) {
                        if (txtDirector.getText().isEmpty() || txtDuracion.getText().isEmpty()) {
                            lblErrorAniadir.setText("No pueden existir campos vacíos");
                            verificacion = false;
                        } else {
                            try {
                                int duracion = Integer.parseInt(txtDuracion.getText());
                            } catch (NumberFormatException e) {
                                lblErrorAniadir.setText("El campo 'Duración' debe ser númerico.");
                                verificacion = false;
                            }
                            if (Integer.parseInt(txtDuracion.getText()) < 10 || Integer.parseInt(txtDuracion.getText()) > 300) {
                                verificacion = false;
                                lblErrorAniadir.setText("Campo 'Duración' debe ser mayor a 10 y menor que 300.");
                            }
                        }
                    } else if (rbSerie.isSelected()) {
                        if (txtSaga.getText().isEmpty() || txtTemporada.getText().isEmpty() || txtEpisodios.getText().isEmpty()) {
                            lblErrorAniadir.setText("No pueden existir campos vacíos");
                            verificacion = false;
                        } else {
                            try {
                                int temporada = Integer.parseInt(txtTemporada.getText());
                                int episodios = Integer.parseInt(txtEpisodios.getText());
                            } catch (NumberFormatException e) {
                                lblErrorAniadir.setText("Los campos 'Nro. Temporada' y 'Nro. Episodios' deben ser valores numéricos.");
                                verificacion = false;
                            }

                            if(
                                    Integer.parseInt(txtTemporada.getText())<0 || Integer.parseInt(txtTemporada.getText())>100
                                    || Integer.parseInt(txtEpisodios.getText())<0 || Integer.parseInt(txtEpisodios.getText()) > 1000
                            ){
                                verificacion = false;
                                lblErrorAniadir.setText("Los campos 'Nro. Temporada' y 'Nro. Episodios' deben ser mayores a 0 y menores que 100 y 1000 respectivamente.");
                            }


                        }
                    } else {
                        lblErrorAniadir.setText("Debe seleccionar si es una película o serie.");
                        verificacion = false;
                    }
                }
            }

            if(
                    Integer.parseInt(txtAnio.getText()) <= 1880 || Integer.parseInt(txtAnio.getText())> 2027
                    || Integer.parseInt(txtCopias.getText()) < 0 || Integer.parseInt(txtCopias.getText()) > 100
                    || Integer.parseInt(txtPrecio.getText()) < 0 || Integer.parseInt(txtPrecio.getText()) > 50000
                    || Integer.parseInt(txtDias.getText()) < 0 || Integer.parseInt(txtDias.getText()) > 31
            ){
                verificacion = false;
                lblErrorAniadir.setText("Error. Debe ingresar valores numéricos lógicos con lo que se solicita.");
            }

            if(verificacion){
                try(Connection con = DatabaseConnection.getConnection()){
                    String sql = "insert into producto (nombre_producto, anio_producto, tipo_producto) values (?,?,?)";
                    PreparedStatement pst = con.prepareStatement(sql);
                    pst.setString(1,txtNombre.getText());
                    pst.setString(2,txtAnio.getText());
                    if(rbPelicula.isSelected()){
                        pst.setString(3,"Película");
                        pst.executeUpdate();
                    } else if (rbSerie.isSelected()) {
                        pst.setString(3,"Serie");
                        pst.executeUpdate();
                    }
                    sql = "select last_insert_id()";
                    pst = con.prepareStatement(sql);
                    ResultSet rs = pst.executeQuery();
                    rs.next();
                    int idProducto = rs.getInt(1);

                    // introducir peliculas y series
                    if (rbPelicula.isSelected()){
                        sql = "insert into pelicula (fk_id_producto, director, duracion) values (?,?,?)";
                        pst = con.prepareStatement(sql);
                        pst.setInt(1,idProducto);
                        pst.setString(2, txtDirector.getText());
                        pst.setString(3, txtDuracion.getText());
                        pst.executeUpdate();
                    }
                    if(rbSerie.isSelected()){
                        sql = "insert into serie (fk_id_producto, saga, nro_temporada, nro_episodios) values (?,?,?,?)";
                        pst = con.prepareStatement(sql);
                        pst.setInt(1,idProducto);
                        pst.setString(2,txtSaga.getText());
                        pst.setString(3,txtTemporada.getText());
                        pst.setString(4,txtEpisodios.getText());
                        pst.executeUpdate();
                    }

                    for(int i = 1; i <= Integer.parseInt(txtCopias.getText()); i++){
                        sql = "insert into ejemplar (fk_id_producto, dv_ejemplar, estado_ejemplar,precio_ejemplar,dias_prestamo) values (?,?,?,?,?)";
                        pst = con.prepareStatement(sql);
                        pst.setInt(1, idProducto);
                        pst.setInt(2,i);
                        pst.setString(3, "En revisión");
                        pst.setString(4,txtPrecio.getText());
                        pst.setString(5, txtDias.getText());
                        pst.executeUpdate();

                    }
                } catch (Exception e) {
                    lblErrorAniadir.setText("Error. No se ha podido añadir el producto.");
                }
                // LIMPIAR AAAAAAAAHHHHH RAAHHHH FUNCIONA ESTÁ VIVO ALELUYA
                txtNombre.clear();
                txtAnio.clear();
                txtCopias.clear();
                txtPrecio.clear();
                txtDias.clear();
                txtDirector.clear();
                txtDuracion.clear();
                txtSaga.clear();
                txtTemporada.clear();
                txtEpisodios.clear();
            }

            //limpiar tabla
            tablaGeneral.getItems().clear();

            try(Connection con = DatabaseConnection.getConnection()){
                String sql = "select * from ejemplar e inner join producto p on e.fk_id_producto = p.id_producto";
                PreparedStatement pst = con.prepareStatement(sql);
                ResultSet rs = pst.executeQuery();
                while (rs.next()){
                    listaGeneral.add(new Ejemplar(
                            rs.getString("id_ejemplar"), //String idEjemplar
                            rs.getInt("fk_id_producto"), // int fkIdProducto
                            rs.getInt("dv_ejemplar"), // int dvEjemplar
                            rs.getString("estado_ejemplar"), //String estadoEjemplar
                            rs.getInt("precio_ejemplar"), //int precioEjemplar
                            rs.getInt("dias_prestamo"), //int diasPrestamo
                            rs.getString("nombre_producto"), // String nombreEjemplar
                            rs.getInt("anio_producto"), //int anioEjemplar
                            rs.getString("tipo_producto")  //String tipoEjemplar
                    ));
                }
            }catch (SQLException e){
                System.out.println("Error !");
            }
            tablaGeneral.setItems(listaGeneral);

        });

        Button btnVolverAniadir = new Button("Volver");

        btnVolverAniadir.setOnAction(event -> {
            boxVDerecha.getChildren().clear();
            boxVDerecha.getChildren().add(boxBotonesMenu);
        });

        VBox boxAniadir = new VBox(
                btnVolverAniadir,
                boxTipo,
                boxInfoProducto,
                boxPelicula,
                boxSerie,
                btnRegistrar,
                lblErrorAniadir
                );
        boxAniadir.setSpacing(15);
        boxAniadir.setPadding(new Insets(15,15,15,0));



        // ------------------------------------------------------------------------------------------------------------- Administrar Catálogo

        Button btnVolverCatalogo = new Button("Volver");
        btnVolverCatalogo.setOnAction(event -> {
            boxVDerecha.getChildren().clear();
            boxVDerecha.getChildren().add(boxBotonesMenu);
        });

        // hacer búsqueda
        Label lblCErrorBusqueda = new Label();
        Label lblCBusqueda = new Label("Búsqueda por ID");
        TextField txtCBusqueda = new TextField();
        Button btnCBusqueda = new Button("Buscar");
        VBox boxCBuscar = new VBox(lblCBusqueda,txtCBusqueda,btnCBusqueda,lblCErrorBusqueda);
        boxCBuscar.setSpacing(5);
        boxCBuscar.setPadding(new Insets(15,0,15,0));

        // _________________________________________ ACCIÓN BOTÓN BÚSQUEDQA CATÁLOGO

        btnCBusqueda.setOnAction(event -> {
            boolean verificacion = true;
            if(txtCBusqueda.getText().isEmpty()){
                lblCErrorBusqueda.setText("Casilla de búsqueda no puede estar vacía");
                verificacion = false;
            }

            try{
                int busqueda = Integer.parseInt(txtCBusqueda.getText());
            } catch (NumberFormatException e) {
                lblCErrorBusqueda.setText("Búsqueda sólo puede ser numérica con ID");
                verificacion = false;
            }

            if(verificacion) {
                tablaGeneral.getItems().clear();
                try (Connection con = DatabaseConnection.getConnection()) {
                    String sql = "select * from ejemplar e inner join producto p on e.fk_id_producto = p.id_producto where p.id_producto = ?";
                    PreparedStatement pst = con.prepareStatement(sql);
                    pst.setString(1, txtCBusqueda.getText());
                    ResultSet rs = pst.executeQuery();
                    while (rs.next()) {
                        listaGeneral.add(new Ejemplar(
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
                tablaGeneral.setItems(listaGeneral);

            }
        });

        // ____________________________________________________ ELEMENTOS FORMULARIO CATÁLOGO
        Label lblCError = new Label();
        Label lblCIdProducto = new Label("ID");
        TextField txtCIdProducto = new TextField();
        VBox boxCIdProducto = new VBox(lblCIdProducto,txtCIdProducto);
        boxCIdProducto.setSpacing(5);
        txtCIdProducto.setDisable(true);

        Label lblCNombre = new Label("Nombre");
        TextField txtCNombre = new TextField();
        VBox boxCNombre = new VBox(lblCNombre,txtCNombre);
        boxCNombre.setSpacing(5);

        Label lblCAnio = new Label("Año");
        TextField txtCAnio = new TextField();
        VBox boxCAnio = new VBox(lblCAnio, txtCAnio);
        boxCAnio.setSpacing(5);

        Label lblCTipo = new Label("Tipo");
        TextField txtCTipo = new TextField();
        VBox boxCTipo = new VBox(lblCTipo, txtCTipo);
        boxCNombre.setSpacing(5);
        txtCTipo.setDisable(true);

        // Peliculas
        Label lblCPelicula = new Label("-------- Película --------");

        Label lblCDirector = new Label("Director");
        TextField txtCDirector = new TextField();
        VBox boxCDirector = new VBox(lblCDirector, txtCDirector);
        boxCDirector.setSpacing(5);
        txtCDirector.setMinWidth(180);

        Label lblCDuracion = new Label("Duración");
        TextField txtCDuracion = new TextField();
        VBox boxCDuracion = new VBox(lblCDuracion, txtCDuracion);
        boxCDuracion.setSpacing(5);

        HBox boxCDirectorDuracion = new HBox(boxCDirector, boxCDuracion);
        boxCDirectorDuracion.setSpacing(5);

        VBox boxCPelicula = new VBox(lblCPelicula,boxCDirectorDuracion);
        boxCPelicula.setSpacing(10);

        // Series

        Label lblCSerie = new Label("--------- Serie ---------");

        Label lblCSaga = new Label("Franquicia");
        TextField txtCSaga = new TextField();
        VBox boxCSaga = new VBox(lblCSaga,txtCSaga);
        boxCSaga.setSpacing(5);

        Label lblCTemporada = new Label("Nro. Temporada");
        TextField txtCTemporada = new TextField();
        VBox boxCTemporada = new VBox(lblCTemporada,txtCTemporada);
        boxCTemporada.setSpacing(5);

        Label lblCEpisodios = new Label("Nro. Episodios");
        TextField txtCEpisodios = new TextField();
        VBox boxCEpisodios = new VBox(lblCEpisodios,txtCEpisodios);
        boxCEpisodios.setSpacing(5);

        HBox boxCTemporadaEpisodios = new HBox(boxCTemporada,boxCEpisodios);
        boxCTemporadaEpisodios.setSpacing(5);

        VBox boxCSerie = new VBox(lblCSerie, boxCSaga, boxCTemporadaEpisodios);
        boxCSerie.setSpacing(10);

        // ___________________________________________________ ACCIÓN BOTÓN ACTUALIZAR CATÁLOGO

        Button btnCActualizar = new Button("Actualizar");
        Button btnCEliminar = new Button("Eliminar");
        btnCActualizar.setMinWidth(65);
        btnCEliminar.setMinWidth(65);

        btnCActualizar.setOnAction(event -> {
            // inicio verificacion
            boolean verificacion = true;
            if (txtCNombre.getText().isEmpty() || txtCAnio.getText().isEmpty()) {
                lblCError.setText("No pueden existir campos vacíos");
                verificacion = false;
            } else {
                try {
                    int anio = Integer.parseInt(txtCAnio.getText());
                } catch (NumberFormatException e) {
                    lblCError.setText("El campo 'Año' debe ser numérico.");
                    verificacion = false;
                }

                if (verificacion) {
                    if (Integer.parseInt(txtCAnio.getText()) <= 1880 || Integer.parseInt(txtCAnio.getText()) > 2027) {
                        verificacion = false;
                        lblCError.setText("Error. Campo 'Año' dene ser mayor a 1880 y menor a 2027.");
                    }

                    if (txtCTipo.getText().equals("Película")) {
                        if (txtCDirector.getText().isEmpty() || txtCDuracion.getText().isEmpty()) {
                            lblCError.setText("No pueden existir campos vacíos");
                            verificacion = false;
                        } else {
                            try {
                                int duracion = Integer.parseInt(txtCDuracion.getText());
                            } catch (NumberFormatException e) {
                                lblCError.setText("El campo 'Duración' debe ser númerico.");
                                verificacion = false;
                            }
                            if (Integer.parseInt(txtCDuracion.getText()) < 10 || Integer.parseInt(txtCDuracion.getText()) > 300) {
                                verificacion = false;
                                lblCError.setText("Campo 'Duración' debe ser mayor a 10 y menor que 300.");
                            }
                        }
                    } else if (txtCTipo.getText().equals("Serie")) {
                        if (txtCSaga.getText().isEmpty() || txtCTemporada.getText().isEmpty() || txtCEpisodios.getText().isEmpty()) {
                            lblCError.setText("No pueden existir campos vacíos");
                            verificacion = false;
                        } else {
                            try {
                                int temporada = Integer.parseInt(txtCTemporada.getText());
                                int episodios = Integer.parseInt(txtCEpisodios.getText());
                            } catch (NumberFormatException e) {
                                lblCError.setText("Los campos 'Nro. Temporada' y 'Nro. Episodios' deben ser valores numéricos.");
                                verificacion = false;
                            }
                            if (
                                    Integer.parseInt(txtCTemporada.getText()) < 0 || Integer.parseInt(txtCTemporada.getText()) > 100
                                            || Integer.parseInt(txtCEpisodios.getText()) < 0 || Integer.parseInt(txtCEpisodios.getText()) > 1000
                            ) {
                                verificacion = false;
                                lblCError.setText("Los campos 'Nro. Temporada' y 'Nro. Episodios' deben ser mayores a 0 y menores que 100 y 1000 respectivamente.");
                            }
                        }
                    }
                }
            }
            // final verificacion
            if (verificacion){
                try (Connection con = DatabaseConnection.getConnection()) {
                    String sql = "update producto set nombre_producto = ?, anio_producto = ? where id_producto = ?";
                    PreparedStatement pst = con.prepareStatement(sql);
                    pst.setString(1, txtCNombre.getText());
                    pst.setString(2, txtCAnio.getText());
                    pst.setString(3, txtCIdProducto.getText());
                    pst.executeUpdate();
                    if (txtCTipo.getText().equals("Película")) {
                        sql = "update pelicula set director = ?, duracion = ? where fk_id_producto = ?";
                        pst = con.prepareStatement(sql);
                        pst.setString(1, txtCDirector.getText());
                        pst.setString(2, txtCDuracion.getText());
                        pst.setString(3, txtCIdProducto.getText());
                        pst.executeUpdate();
                    } else {
                        sql = "update serie set saga = ?, nro_temporada = ?, nro_episodios = ? where fk_id_producto = ?";
                        pst = con.prepareStatement(sql);
                        pst.setString(1, txtCSaga.getText());
                        pst.setString(2, txtCTemporada.getText());
                        pst.setString(3, txtCEpisodios.getText());
                        pst.setString(4, txtCIdProducto.getText());
                        pst.executeUpdate();
                    }
                    tablaGeneral.getItems().clear();
                    lblCError.setText("Producto actualizado correctamente.");
                    sql = "select * from ejemplar e inner join producto p on e.fk_id_producto = p.id_producto";
                    pst = con.prepareStatement(sql);
                    ResultSet rs = pst.executeQuery();
                    while (rs.next()) {
                        listaGeneral.add(new Ejemplar(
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
                    tablaGeneral.setItems(listaGeneral);
                } catch (SQLException e) {
                    System.out.println("Error !");
                }
            }
        });
        // _____________________________________________________________________ ACCIÓN BOTÓN ELIMINAR CATÁLOGO
        btnCEliminar.setOnAction(event -> {
            if(txtCIdProducto.getText().isEmpty()){
                lblCError.setText("No ha sido posible eliminar el producto, seleccione un elemento primero");
            }else {
                try(Connection con = DatabaseConnection.getConnection()){
                    String sql = "";
                    if(txtCTipo.getText().equals("Película")){
                        sql = "delete from pelicula where fk_id_producto = ?";
                        PreparedStatement pst = con.prepareStatement(sql);
                        pst.setString(1,txtCIdProducto.getText());
                        pst.executeUpdate();
                    } else if (txtCTipo.getText().equals("Serie")) {
                        sql = "delete from serie where fk_id_producto = ?";
                        PreparedStatement pst = con.prepareStatement(sql);
                        pst.setString(1,txtCIdProducto.getText());
                        pst.executeUpdate();
                    }
                    sql = "delete from ejemplar where fk_id_producto = ?";
                    PreparedStatement pst = con.prepareStatement(sql);
                    pst.setString(1,txtCIdProducto.getText());
                    pst.executeUpdate();
                    sql = "delete from producto where id_producto = ?";
                    pst = con.prepareStatement(sql);
                    pst.setString(1,txtCIdProducto.getText());
                    pst.executeUpdate();

                    tablaGeneral.getItems().clear();

                    sql = "select * from ejemplar e inner join producto p on e.fk_id_producto = p.id_producto";
                    pst = con.prepareStatement(sql);
                    ResultSet rs = pst.executeQuery();
                    while (rs.next()){
                        listaGeneral.add(new Ejemplar(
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
                    tablaGeneral.setItems(listaGeneral);
                }catch (SQLException e){
                    System.out.println("Error !");
                }
            }
        });

        HBox boxCBotones = new HBox(btnCActualizar, btnCEliminar);
        boxCBotones.setSpacing(15);

        VBox boxCatalogo = new VBox(
                btnVolverCatalogo,
                boxCBuscar,
                boxCIdProducto,
                boxCNombre,
                boxCAnio,
                boxCTipo,
                boxCPelicula,
                boxCSerie,
                boxCBotones,
                lblCError
        );
        boxCatalogo.setSpacing(10);
        boxCatalogo.setPadding(new Insets(15,15,15,0));


        // ------------------------------------------------------------------------------------------------------------- Administrar Ejemplares

        Button btnVolverEjemplar = new Button("Volver");
        btnVolverEjemplar.setOnAction(event -> {
            boxVDerecha.getChildren().clear();
            boxVDerecha.getChildren().add(boxBotonesMenu);
        });

        // hacer la busqueda
        Label lblEErrorBusqueda = new Label();
        Label lblEBusqueda = new Label("Búsqueda por ID");
        TextField txtEBusqueda = new TextField();
        Button btnEBusqueda = new Button("Buscar");
        VBox boxEBuscar = new VBox(lblEBusqueda, txtEBusqueda, btnEBusqueda, lblEErrorBusqueda);
        boxEBuscar.setSpacing(5);
        boxEBuscar.setPadding(new Insets(15,0,15,0));
        btnEBusqueda.setOnAction(event -> {
            boolean verificacion = true;
            if(txtEBusqueda.getText().isEmpty()){
                lblEErrorBusqueda.setText("Casilla de búsqueda no puede estar vacía");
                verificacion = false;
            }
            try{
                int busqueda = Integer.parseInt(txtEBusqueda.getText());
            } catch (NumberFormatException e) {
                lblEErrorBusqueda.setText("Búsqueda sólo puede ser numérica con ID");
                verificacion = false;
            }
            if(verificacion) {
                tablaGeneral.getItems().clear();
                try (Connection con = DatabaseConnection.getConnection()) {
                    String sql = "select * from ejemplar e inner join producto p on e.fk_id_producto = p.id_producto where p.id_producto = ?";
                    PreparedStatement pst = con.prepareStatement(sql);
                    pst.setString(1, txtEBusqueda.getText());
                    ResultSet rs = pst.executeQuery();
                    while (rs.next()) {
                        listaGeneral.add(new Ejemplar(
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
                tablaGeneral.setItems(listaGeneral);

            }
        });

        // ____________________________________________________________ ELEMENTOS FORMULARIO EJEMPLAR
        Label lblENombre = new Label("Nombre");
        TextField txtENombre = new TextField();
        VBox boxENombre = new VBox(lblENombre, txtENombre);
        boxENombre.setSpacing(5);
        txtENombre.setDisable(true);

        // identificador
        Label lblEId = new Label("ID Catálogo");
        TextField txtEId = new TextField();
        VBox boxEId = new VBox(lblEId, txtEId);
        boxEId.setSpacing(5);

        Label lblEDV = new Label("DV");
        TextField txtEDV = new TextField();
        VBox boxEDV = new VBox(lblEDV, txtEDV);
        boxEDV.setSpacing(5);

        Label lblENada = new Label("");
        Label lblEGuion = new Label("-");
        VBox boxENada = new VBox(lblENada, lblEGuion);
        boxEId.setMinWidth(200);
        HBox boxEIdentificador = new HBox(boxEId,boxENada, boxEDV);
        boxEIdentificador.setSpacing(5);
        txtEId.setDisable(true);
        txtEDV.setDisable(true);

        // combobox
        Label lblEEstado = new Label("Estado");
        ObservableList<String> estados = FXCollections.observableArrayList(
                "Disponible",
                "En revisión",
                "Rentado",
                "No devuelto"
        );
        ComboBox<String> cbEEstado = new ComboBox<>(estados);
        VBox boxEEstado = new VBox(lblEEstado, cbEEstado);

        Label lblEPrecio = new Label("Precio");
        TextField txtEPrecio = new TextField();
        VBox boxEPrecio = new VBox(lblEPrecio, txtEPrecio);
        boxEPrecio.setSpacing(5);

        Label lblEDias = new Label("Días");
        TextField txtEDias = new TextField();
        VBox boxEDias = new VBox(lblEDias, txtEDias);
        boxEDias.setSpacing(5);

        HBox boxEPrecioDias = new HBox(boxEPrecio, boxEDias);
        boxEPrecioDias.setSpacing(5);

        Label lblEError = new Label();

        //  BOTONES
        Button btnEActualizar = new Button("Actualizar");
        Button btnEEliminar = new Button("Eliminar");
        btnEActualizar.setMinWidth(65);
        btnEEliminar.setMinWidth(65);
        HBox boxEBotones = new HBox(btnEActualizar, btnEEliminar);
        boxEBotones.setSpacing(15);

        // _______________________________________________________________________BOTÓN ACTUALIZAR EJEMPLAR
        btnEActualizar.setOnAction(event -> {
            // verificaciones
            boolean verificacion = true;
            if(txtEId.getText().isEmpty()){
                verificacion = false;
                lblEError.setText("Error. Seleccione un ejemplar primero.");
            } else if (txtEPrecio.getText().isEmpty() || txtEDias.getText().isEmpty()) {
                verificacion = false;
                lblEError.setText("No pueden haber casillas vacías");
            }else {
                try{
                    Integer.parseInt(txtEDV.getText());
                    Integer.parseInt(txtEPrecio.getText());
                    Integer.parseInt(txtEDias.getText());
                }catch (NumberFormatException e) {
                    lblEError.setText("Búsqueda sólo puede ser numérica con ID");
                    verificacion = false;
                }
                if(Integer.parseInt(txtEPrecio.getText()) < 0 || Integer.parseInt(txtEPrecio.getText()) > 50000){
                    verificacion = false;
                    lblEError.setText("El valor de 'Precio' debe ser > 0 y < 50000");
                } else if (Integer.parseInt(txtEDias.getText()) < 0 || Integer.parseInt(txtEDias.getText()) > 31) {
                    verificacion = false;
                    lblEError.setText("El valor de 'Días' debe ser > 0 y < 31");
                }
            }
            // fin verificaciones
            if(verificacion){
                String cadena = txtEId.getText()+"-"+txtEDV.getText();
                try (Connection con = DatabaseConnection.getConnection()) {
                    String sql = "update ejemplar set estado_ejemplar = ?, precio_ejemplar = ?, dias_prestamo = ? where id_ejemplar = ?";
                    PreparedStatement pst = con.prepareStatement(sql);

                    pst.setString(1,cbEEstado.getValue());
                    pst.setString(2,txtEPrecio.getText());
                    pst.setString(3,txtEDias.getText());
                    pst.setString(4,cadena);
                    pst.executeUpdate();

                    tablaGeneral.getItems().clear();
                    lblEError.setText("Ejemplar actualizado correctamente.");
                    sql = "select * from ejemplar e inner join producto p on e.fk_id_producto = p.id_producto";
                    pst = con.prepareStatement(sql);
                    ResultSet rs = pst.executeQuery();
                    while (rs.next()) {
                        listaGeneral.add(new Ejemplar(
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
                    tablaGeneral.setItems(listaGeneral);
                } catch (SQLException e) {
                    System.out.println("Error !");
                }
            }

        });

        // __________________________________________________________________ BOTÓN ELMINAR EJEMPLAR
        btnEEliminar.setOnAction(event -> {
            if(txtEId.getText().isEmpty()){
                lblEError.setText("Error. Seleccione un ejemplar primero.");
            }else {
                // se realiza la acción
                String cadena = txtEId.getText()+"-"+txtEDV.getText();
                try (Connection con = DatabaseConnection.getConnection()) {
                    String sql = "delete from ejemplar where id_ejemplar = ?";
                    PreparedStatement pst = con.prepareStatement(sql);
                    pst.setString(1,cadena);
                    pst.executeUpdate();
                    tablaGeneral.getItems().clear();
                    lblEError.setText("Ejemplar eliminado correctamente.");
                    sql = "select * from ejemplar e inner join producto p on e.fk_id_producto = p.id_producto";
                    pst = con.prepareStatement(sql);
                    ResultSet rs = pst.executeQuery();
                    while (rs.next()) {
                        listaGeneral.add(new Ejemplar(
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
                    tablaGeneral.setItems(listaGeneral);
                } catch (SQLException e) {
                    System.out.println("Error !");
                }
            }
        });


        VBox boxEjemplar = new VBox(
                btnVolverEjemplar,
                boxEBuscar,
                boxENombre,
                boxEIdentificador,
                boxEEstado,
                boxEPrecioDias,
                boxEBotones,
                lblEError
        );
        boxEjemplar.setSpacing(10);
        boxEjemplar.setPadding(new Insets(15,15,15,0));

        // ------------------------------------------------ accion botones del inicio plep

        btnAniadir.setOnAction(event -> {
            boxVDerecha.getChildren().clear();
            boxVDerecha.getChildren().add(boxAniadir);
        });

        btnCatalogo.setOnAction(event -> {
            boxVDerecha.getChildren().clear();
            boxVDerecha.getChildren().add(boxCatalogo);
        });

        btnEjemplar.setOnAction(event -> {
            boxVDerecha.getChildren().clear();
            boxVDerecha.getChildren().add(boxEjemplar);
        });

        // ---------------- manupulación de lista
        tablaGeneral.setOnMouseClicked(event -> {
            //Limpiar Categoría
            txtCIdProducto.clear();
            txtCNombre.clear();
            txtCAnio.clear();
            txtCTipo.clear();
            txtCDirector.clear();
            txtCDuracion.clear();
            txtCSaga.clear();
            txtCTemporada.clear();
            txtCEpisodios.clear();
            //Limpiar Ejemplar
            txtENombre.clear();
            txtEId.clear();
            txtEDV.clear();
            cbEEstado.getSelectionModel().clearSelection();
            txtEPrecio.clear();
            txtEDias.clear();

            // --------------------------------------------------------------------- EVENTO DE CATEGORÍA
            Ejemplar ej = tablaGeneral.getSelectionModel().getSelectedItem();
            txtCIdProducto.setText(String.valueOf(ej.getFkIdProducto()));
            txtCNombre.setText(ej.getNombreEjemplar());
            txtCAnio.setText(String.valueOf(ej.getAnioEjemplar()));
            txtCTipo.setText(ej.getTipoEjemplar());
            if(ej.getTipoEjemplar().equals("Película")){
                boxCPelicula.setDisable(false);
                boxCSerie.setDisable(true);
                try(Connection con = DatabaseConnection.getConnection()) {
                    String sql = "select * from pelicula where fk_id_producto = ?";
                    PreparedStatement pst = con.prepareStatement(sql);
                    pst.setString(1, txtCIdProducto.getText());
                    ResultSet rs = pst.executeQuery();
                    if (rs.next()) {
                        txtCDirector.setText(rs.getString("director"));
                        txtCDuracion.setText(String.valueOf(rs.getInt("duracion")));
                    }
                }catch(SQLException e){
                    System.out.println("Error !");
                }
            } else if (ej.getTipoEjemplar().equals("Serie")) {
                boxCPelicula.setDisable(true);
                boxCSerie.setDisable(false);
                try(Connection con = DatabaseConnection.getConnection()) {
                    String sql = "select * from serie where fk_id_producto = ?";
                    PreparedStatement pst = con.prepareStatement(sql);
                    pst.setString(1, txtCIdProducto.getText());
                    ResultSet rs = pst.executeQuery();
                    if (rs.next()) {
                        txtCSaga.setText(rs.getString("saga"));
                        txtCTemporada.setText(String.valueOf(rs.getInt("nro_temporada")));
                        txtCEpisodios.setText(String.valueOf(rs.getInt("nro_episodios")));
                    }
                }catch(SQLException e){
                    System.out.println("Error !");
                }
            }
            // ------------------------------------------------------------------ EVENTO DE EJEMPLAR

            txtENombre.setText(ej.getNombreEjemplar());
            txtEId.setText(String.valueOf(ej.getFkIdProducto()));
            txtEDV.setText(String.valueOf(ej.getDvEjemplar()));
            cbEEstado.setValue(ej.getEstadoEjemplar());
            txtEPrecio.setText(String.valueOf(ej.getPrecioEjemplar()));
            txtEDias.setText(String.valueOf(ej.getDiasPrestamo()));

            try(Connection con = DatabaseConnection.getConnection()) {
                String cadena = txtEId.getText()+"-"+txtEDV.getText();
                String sql = "select estado_ejemplar from ejemplar where id_ejemplar = ?";
                PreparedStatement pst = con.prepareStatement(sql);
                pst.setString(1,cadena);
                ResultSet rs = pst.executeQuery();
                rs.next();
                String estadoSeleccionado = rs.getString(1);

                if(estadoSeleccionado.equals("Rentado") || estadoSeleccionado.equals("No devuelto")){
                    cbEEstado.setDisable(true);
                }else {
                    cbEEstado.setDisable(false);
                }
            }catch(SQLException e){
                System.out.println("Error !");
            }

            if (ej == null) {
                boxCPelicula.setDisable(true);
                boxCSerie.setDisable(true);
                return;
            }
        });

        // lo que va al final (la vista?)
        HBox boxPrincipal = new HBox(boxVIzquierdo, boxVDerecha);

        Scene scene = new Scene(boxPrincipal, 850,700);
        stage.setTitle("Inventario - Narra VideoClub");
        stage.setScene(scene);
        stage.show();
    }
}