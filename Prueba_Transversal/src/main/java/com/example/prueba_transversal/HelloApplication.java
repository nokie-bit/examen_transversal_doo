package com.example.prueba_transversal;

import com.example.prueba_transversal.views.AccesoTienda;
import javafx.application.Application;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        AccesoTienda accesoTienda = new AccesoTienda();
        accesoTienda.pantallaAcceso(stage);
    }
}
