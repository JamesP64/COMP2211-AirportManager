package com.softwarecoursework;

import com.softwarecoursework.Model.CalculationBreakdown;
import com.softwarecoursework.Model.RunwayCalculator;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;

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
    private RunwayCalculator calculator;

    @FXML
    private void handleNextView(ActionEvent event) throws IOException {
        String username = usernameField.getText();
        String password = passwordField.getText();

        if (!authenticate(username, password)) {
            Alert errorAlert = new Alert(Alert.AlertType.ERROR);
            errorAlert.setHeaderText("Input not valid");
            errorAlert.setContentText("Username or password is incorrect");
            errorAlert.showAndWait();
        } else {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/topView.fxml"));
            Parent root = loader.load();

            topViewController = loader.getController();

            topViewController.setCalculator(calculator);

            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();

            stage.setTitle("Runway Management System");
            Scene scene = new Scene(root, 1100, 700);

            stage.setScene(scene);
            stage.setMinWidth(400);
            stage.setMinHeight(300);
            stage.setResizable(true);
            stage.show();
        }
    }


    public void setTowardsBreakdown(CalculationBreakdown towardsBreakdown){
        this.towardsBreakdown = towardsBreakdown;
    }

    public void setAwayBreakdown(CalculationBreakdown awayBreakdown){
        this.awayBreakdown = awayBreakdown;
    }

    public void setCalculator(RunwayCalculator calculator){
        this.calculator = calculator;
    }

    private boolean authenticate(String username, String password)
    {
        return username.equals("") && password.equals("");
    }
}
