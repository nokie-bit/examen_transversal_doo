module com.example.prueba_transversal {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires org.kordamp.bootstrapfx.core;

    opens com.example.prueba_transversal to javafx.fxml;
    exports com.example.prueba_transversal;
}