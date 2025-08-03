package com.saam.desktop.controller;

import com.saam.desktop.database.Database;
import com.saam.desktop.database.TableQueries;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.io.IOException;

public class LoginController {
    @FXML    private Button closeBtn;
    @FXML    private Button minimizeBtn;

    @FXML private TextField usernameField;
    @FXML private PasswordField passwordField;
    @FXML private Label messageLabel;
    @FXML private Label logo; // "Welcome" label

    @FXML private Hyperlink registerLink;


    @FXML
    private void initialize() {
        closeBtn.setOnAction(e -> {
            Stage stage = (Stage) closeBtn.getScene().getWindow();
            stage.close();
        });

        minimizeBtn.setOnAction(e -> {
            Stage stage = (Stage) minimizeBtn.getScene().getWindow();
            stage.setIconified(true);
        });

        Database.createTable("users", TableQueries.userTableFields);

    }


    @FXML
    private void handleLogin(ActionEvent event) throws IOException {
        String username = usernameField.getText();
        String password = passwordField.getText();
        
        messageLabel.setStyle("-fx-font-size: 18px;");

        if ("admin".equals(username) && "1234".equals(password)) 
        {
            new Alert(Alert.AlertType.INFORMATION, "Login Successfully.").showAndWait();

        } else if (Database.authenticateUser(username, password))
        {
            new Alert(Alert.AlertType.INFORMATION, "Login Successfully.").showAndWait();

            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/com/saam/desktop/view/dashboard.fxml"));
            Parent root = fxmlLoader.load();

            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle("Dashboard");
            stage.show();

            
        } else {
            messageLabel.setText("Invalid username or password!.");
            messageLabel.setStyle("-fx-text-fill: red;");
        }
    }

    @FXML
    private void goToRegister() {
        try {

            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/saam/desktop/view/user-form.fxml"));
            Parent root = loader.load();

            Stage stage = (Stage) registerLink.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle("User Registration");
            stage.show();

        } catch (IOException e) {
            e.printStackTrace();
            messageLabel.setText("Failed to load registration form.");
        }
    }

}


