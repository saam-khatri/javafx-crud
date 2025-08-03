package com.saam.desktop.controller;

import com.saam.desktop.model.User;
import com.saam.desktop.repo.UseRepo;
import com.saam.desktop.utils.Assistance;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.FileChooser;

import java.io.File;

public class UserController {

    @FXML private TextField name;
    @FXML private TextField email;
    @FXML private PasswordField password;
    @FXML private ComboBox<String> role;
    @FXML private DatePicker dob;
    @FXML private TextArea address;
    @FXML private ImageView userImageView;

    private String imagePath;

    @FXML
    public void initialize() {
        role.getItems().addAll("Admin", "User");
    }
    @FXML
    private void handleUploadImage() {
       File slectedFile =  Assistance.choosePicture(userImageView);
        Assistance.uploadPicture( slectedFile, userImageView);
        imagePath = slectedFile.getName();
    }

    @FXML
    private void signUp() {

        if (
                name.getText().isEmpty()
                || email.getText().isEmpty()
                || password.getText().isEmpty() ||
                role == null || dob == null
        ) {
            Assistance.showAlert("Validation Error", "Please fill in all required fields.");
            return;
        }



        User user = new User();
        user.setName(name.getText());
        user.setEmail(email.getText());
        user.setPassword(password.getText());
        user.setRole(role.getValue());
        user.setAddress(address.getText());
        user.setDob(dob.getValue());
        user.setStatus(false);
        user.setImage(imagePath);

        boolean success = UseRepo.insertUser(user);
        if (success) {
            Assistance.showAlert("Success", "User added successfully!");
            clearForm();
        } else {
            Assistance.showAlert("Error", "Failed to add user.");
        }
    }


    private void clearForm() {
        Node[] formFields = {
                name,
                email,
                password,
                role,
                dob,
                address,
                userImageView
        };
        Assistance.clearForm(formFields);
    }

}


