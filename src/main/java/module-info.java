module com.saam.desktop {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires java.desktop;
    requires org.kordamp.ikonli.javafx;

    opens com.saam.desktop.view to javafx.fxml;
    opens com.saam.desktop.controller to javafx.fxml;


    exports com.saam.desktop.app;
}
