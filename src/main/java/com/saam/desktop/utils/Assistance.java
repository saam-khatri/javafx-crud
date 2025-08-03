package com.saam.desktop.utils;

import javafx.scene.Node;
import javafx.scene.control.Alert;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.FileChooser;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.UUID;

public class Assistance {

    public static void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    public static File choosePicture(ImageView imageView) {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Choose Profile Image");
        fileChooser.getExtensionFilters().addAll(
                new FileChooser.ExtensionFilter("Image Files", "*.png", "*.jpg", "*.jpeg")
        );

        File selectedFile = fileChooser.showOpenDialog(null);
        if (selectedFile != null) {
            Image image = new Image(selectedFile.toURI().toString());
            imageView.setImage(image);
        }

        return selectedFile; // return for upload
    }


    public static String uploadPicture(File selectedFile, ImageView imageView)
    {
        if (selectedFile == null) return null;

        String targetDir = "C:/Users/MSI/IdeaProjects/Desktop/src/main/resources/com/saam/desktop/images";
        File targetFolder = new File(targetDir);
        if (!targetFolder.exists()) {
            targetFolder.mkdirs();
        }

        String fileName = UUID.randomUUID().toString() + "_" + selectedFile.getName();
        File destinationFile = new File(targetFolder, fileName);

        try {
            Files.copy(selectedFile.toPath(), destinationFile.toPath(), StandardCopyOption.REPLACE_EXISTING);
            imageView.setImage(new Image(destinationFile.toURI().toString()));
            return fileName; // Return just the image name
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }



    public static void clearForm(Node[] fields){
        for(int i=0; i<fields.length; i++){
            fields[i]= null;

        }
    }
}
