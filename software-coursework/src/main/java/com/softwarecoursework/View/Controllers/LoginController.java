package com.softwarecoursework.View.Controllers;

import com.softwarecoursework.Authenticator;
import com.softwarecoursework.Model.CalculationBreakdown;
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

import java.io.IOException;
import java.sql.SQLException;

public class LoginController
{
    @FXML
    private TextField usernameField;
    @FXML
    private PasswordField passwordField;
    @FXML
    private TopViewController topViewController;

    private CalculationBreakdown towardsBreakdown;
    private CalculationBreakdown awayBreakdown;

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

                stage.setTitle("Runway Management System");
                Scene scene = new Scene(root, 1100, 700);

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
    private void addUser(ActionEvent event) throws IOException, SQLException {
        String username = usernameField.getText();
        String password = passwordField.getText();

        authenticator.addUser(username,password,"admin");
    }
}
