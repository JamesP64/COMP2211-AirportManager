package com.softwarecoursework.View.Controllers;

import com.softwarecoursework.Authenticator;
import com.softwarecoursework.Model.CalculationBreakdown;
import javafx.beans.value.ChangeListener;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.util.Pair;

import java.io.IOException;
import java.sql.SQLException;
import java.util.Optional;

public class LoginController
{
    @FXML
    private TextField usernameField;
    @FXML
    private PasswordField passwordField;
    @FXML
    private TopViewController topViewController;

    private Authenticator authenticator = new Authenticator();

    @FXML
    private void handleNextView(ActionEvent event) throws IOException {
        String username = usernameField.getText();
        String password = passwordField.getText();

        try {
            if (!authenticator.authenticate(username, password)) {
                Alert errorAlert = new Alert(Alert.AlertType.ERROR);
                errorAlert.setHeaderText("Input not valid");
                errorAlert.setContentText("Username or password is incorrect");
                errorAlert.showAndWait();
            } else {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/FXMLs/topView.fxml"));
                Parent root = loader.load();

                topViewController = loader.getController();

                Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
                Scene scene = stage.getScene();
                scene.setRoot(root);

                stage.setTitle("Runway Management System");
                stage.setScene(scene);
                stage.setMinWidth(400);
                stage.setMinHeight(300);
                stage.setResizable(true);
                stage.show();
            }
        } catch (SQLException e) {
            Alert errorAlert = new Alert(Alert.AlertType.ERROR);
            errorAlert.setHeaderText("Database Error");
            errorAlert.setContentText("An error occurred while accessing the database.");
            errorAlert.showAndWait();
            e.printStackTrace();
        }
    }

    @FXML
    private void addUser(ActionEvent event) {
        Dialog<Pair<String, String>> dialog = new Dialog<>();
        dialog.setTitle("Add User");
        dialog.setHeaderText("Enter username and password");

        ButtonType addButtonType = new ButtonType("Add", ButtonType.OK.getButtonData());
        dialog.getDialogPane().getButtonTypes().addAll(addButtonType, ButtonType.CANCEL);

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);

        TextField usernameField = new TextField();
        usernameField.setPromptText("Username");
        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Password");

        grid.add(new Label("Username:"), 0, 0);
        grid.add(usernameField, 1, 0);
        grid.add(new Label("Password:"), 0, 1);
        grid.add(passwordField, 1, 1);

        javafx.scene.Node addButton = dialog.getDialogPane().lookupButton(addButtonType);
        addButton.setDisable(true);

        // Enable button only if both fields are non-empty
        ChangeListener<String> fieldListener = (observable, oldValue, newValue) -> {
            addButton.setDisable(usernameField.getText().trim().isEmpty() || passwordField.getText().trim().isEmpty());
        };
        usernameField.textProperty().addListener(fieldListener);
        passwordField.textProperty().addListener(fieldListener);

        dialog.getDialogPane().setContent(grid);

        dialog.setResultConverter(dialogButton -> {
            if (dialogButton == addButtonType) {
                return new Pair<>(usernameField.getText(), passwordField.getText());
            }
            return null;
        });

        Optional<Pair<String, String>> result = dialog.showAndWait();

        result.ifPresent(usernamePassword -> {
            String username = usernamePassword.getKey().trim();
            String password = usernamePassword.getValue();

            if (username.length() < 8 || password.length() < 8) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Validation Error");
                alert.setHeaderText("Invalid Input");
                alert.setContentText("Username and password must be at least 8 characters long.");
                alert.showAndWait();
                return;
            }

            try {
                boolean added = authenticator.addUser(username, password, "Viewer");

                if (added) {
                    Alert alert = new Alert(Alert.AlertType.INFORMATION);
                    alert.setTitle("User Added");
                    alert.setHeaderText(null);
                    alert.setContentText("User '" + username + "' added successfully.");
                    alert.showAndWait();
                } else {
                    Alert alert = new Alert(Alert.AlertType.ERROR);
                    alert.setTitle("Error");
                    alert.setHeaderText("User not added");
                    alert.setContentText("Username already exists or an error occurred.");
                    alert.showAndWait();
                }

            } catch (SQLException e) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Database Error");
                alert.setHeaderText("Database Error");
                alert.setContentText("An error occurred while accessing the database: " + e.getMessage());
                alert.showAndWait();
                e.printStackTrace();
            }
        });
    }
}
