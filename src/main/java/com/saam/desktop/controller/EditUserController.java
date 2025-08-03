package com.saam.desktop.controller;

import com.saam.desktop.model.User;
import com.saam.desktop.repo.UseRepo;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class EditUserController {


    @FXML private TextField name;
    @FXML private TextField email;
    @FXML private TextField address;
    @FXML private ComboBox<String> role;

    private User user;
//
    public void setUser(User user) {
        this.user = user;
        name.setText(user.getName());
        email.setText(user.getEmail());
        role.setValue(user.getRole());
        address.setText(user.getAddress());
    }

    @FXML
    private void handleUpdate(ActionEvent event) {
        user.setName(name.getText());
        user.setEmail(email.getText());
        user.setRole(role.getValue());
        user.setAddress(address.getText());

        new UseRepo().updateUser(user); // Implement this method in your repo

        // Close the popup
        Stage stage = (Stage) name.getScene().getWindow();
        stage.close();
    }
}
