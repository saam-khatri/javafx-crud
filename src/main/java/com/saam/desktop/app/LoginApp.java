package com.saam.desktop.app;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import javafx.scene.Parent;
import javafx.stage.StageStyle;

public class LoginApp extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        //fxml
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/com/saam/desktop/view/login.fxml"));
        Parent root = fxmlLoader.load();

        Scene scene = new Scene(root, 450, 450);
//        stage.initStyle(StageStyle.TRANSPARENT);
//        scene.setFill(Color.TRANSPARENT);
        //css

        //scene.getStylesheets().add(getClass().getResource("/com/sakaos/desktop/css/style.css").toExternalForm());
        //title
        stage.setTitle("Login!");

        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}

