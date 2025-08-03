package com.saam.desktop.controller;

import com.saam.desktop.model.User;
import com.saam.desktop.repo.UseRepo;
import com.saam.desktop.utils.Assistance;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.util.List;
import java.util.Optional;
import java.util.ResourceBundle;

public class DashboardController implements Initializable {

    @FXML private TextField searchField;

    @FXML private TableView<User> tableView;
    @FXML private TableColumn<User, Number> snColumn;
    @FXML private TableColumn<User, String> nameColumn;
    @FXML private TableColumn<User, String> emailColumn;
    @FXML private TableColumn<User, String> roleColumn;
    @FXML private TableColumn<User, String> dobColumn;
    @FXML private TableColumn<User, String> addressColumn;
    @FXML private TableColumn<User, Boolean> statusColumn;
    @FXML private TableColumn<User, String> imageColumn;
    @FXML private TableColumn<User, Void> actionColumn;

    private ObservableList<User> masterData;
    private FilteredList<User> filteredData;

    @FXML    private Button logoutBtn;


    @Override
    public void initialize(URL location, ResourceBundle resources) {
        masterData = FXCollections.observableArrayList(new UseRepo().getAllUsers());
        filteredData = new FilteredList<>(masterData, p -> true);

        tableView.setItems(filteredData);
        tableView.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        // Bind columns to User fields
        snColumn.setCellValueFactory(cellData -> new javafx.beans.property.SimpleIntegerProperty(cellData.getValue().getId()));
        nameColumn.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(cellData.getValue().getName()));
        emailColumn.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(cellData.getValue().getEmail()));
        roleColumn.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(cellData.getValue().getRole()));
        dobColumn.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(
                cellData.getValue().getDob() != null ? cellData.getValue().getDob().toString() : ""));
        addressColumn.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(cellData.getValue().getAddress()));
        imageColumn.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(cellData.getValue().getImage()));

        // ✅ Status column with toggle icon
        statusColumn.setCellValueFactory(cellData -> cellData.getValue().statusProperty());


        statusColumn.setCellFactory(column -> new TableCell<User, Boolean>() {
            private final Button statusButton = new Button();

            {
                statusButton.setStyle("-fx-font-size: 16;  -fx-text-fill: white;");
                statusButton.setTooltip(new Tooltip("Click to toggle status"));
                statusButton.setOnAction(event -> {
                    User user = getTableView().getItems().get(getIndex());
                    user.setStatus(!user.isStatus()); // Toggle status
                    getTableView().refresh(); // Refresh UI
                    new UseRepo().updateUserStatus(user.getId(), user.isStatus()); // Persist change
                });
            }

            @Override
            protected void updateItem(Boolean status, boolean empty) {
                super.updateItem(status, empty);
                if (empty || status == null) {
                    setGraphic(null);
                } else {
                    statusButton.setText(status ? "✅" : "❌");
                    statusButton.setStyle(
                            status
                                    ? "-fx-background-color: green;"
                                    : "-fx-background-color: red;"
                    );
                    setGraphic(statusButton);
                }
            }
        });


        addActionButtonsToTable();
        setupSearchFilter();

        logoutBtn.setOnAction(event -> {
            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/saam/desktop/view/login.fxml"));
                Parent loginRoot = loader.load();

                Stage stage = (Stage) logoutBtn.getScene().getWindow(); // Get current stage
                stage.setScene(new Scene(loginRoot));
                stage.setTitle("Login");
                stage.show();
            } catch (IOException e) {
                e.printStackTrace();
            }
        });

    }

    private void loadUsers() {
        List<User> userList = new UseRepo().getAllUsers();
        masterData.setAll(userList);
        filteredData = new FilteredList<>(masterData, p -> true);
        tableView.setItems(filteredData);
    }

    private void addActionButtonsToTable() {
        actionColumn.setCellFactory(col -> new TableCell<>() {
            private final Button editBtn = new Button("edit");
            private final Button deleteBtn = new Button("delete");
            private final HBox actionBox = new HBox(5, editBtn, deleteBtn);

            {
                actionBox.setAlignment(Pos.CENTER);
                editBtn.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white;");
                deleteBtn.setStyle("-fx-background-color: #f44336; -fx-text-fill: white;");

                editBtn.setOnAction(e -> {
                    User user = getTableView().getItems().get(getIndex());
                    try {
                        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/saam/desktop/view/edituser.fxml"));
                        Parent root = loader.load();

                        EditUserController controller = loader.getController();
                        controller.setUser(user);

                        Stage popupStage = new Stage();
                        popupStage.setTitle("Edit User");
                        popupStage.setScene(new Scene(root));
                        popupStage.initModality(Modality.APPLICATION_MODAL);
                        popupStage.showAndWait();

                        tableView.refresh();
                    } catch (IOException ex) {
                        ex.printStackTrace();
                    }
                });

                deleteBtn.setOnAction(e -> {
                    User user = getTableView().getItems().get(getIndex());
                    Assistance.showAlert("Delete User", "Are you sure you want to delete this user?");
                    new UseRepo().deleteUserById(user.getId());
                    loadUsers();

                });
            }

            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                setGraphic(empty ? null : actionBox);
            }
        });
    }

    private void setupSearchFilter() {
        searchField.textProperty().addListener((observable, oldValue, newValue) -> {
            String lowerCaseFilter = newValue.toLowerCase();

            filteredData.setPredicate(user -> {
                if (lowerCaseFilter.isEmpty()) return true;

                return user.getName().toLowerCase().contains(lowerCaseFilter)
                        || user.getEmail().toLowerCase().contains(lowerCaseFilter)
                        || user.getRole().toLowerCase().contains(lowerCaseFilter);
            });
        });
    }
}


