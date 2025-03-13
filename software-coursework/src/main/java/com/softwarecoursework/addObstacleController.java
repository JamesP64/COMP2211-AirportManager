package com.softwarecoursework;

import com.softwarecoursework.Model.Obstacle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class addObstacleController {

    @FXML
    private TextField obstacleNameField;

    @FXML
    private TextField heightField;

    @FXML
    private TextField widthField;

    @FXML
    private TextField displacedThresholdField;

    private obstacleConfigController obstacleConfigController;

    @FXML
    void cancelButtonClicked(ActionEvent event) {
        closeWindow(event);
    }

    @FXML
    void okayButtonClicked(ActionEvent event) {

        // Get text field inputs
        String name = obstacleNameField.getText();
        String heightText = heightField.getText();
        String widthText = widthField.getText();
        String displacedThresholdText = displacedThresholdField.getText();

        // Check it has a valid name
        if (name.trim().isEmpty()) {
            showAlert("Error: Name can't be empty!");
            return;
        }

        // Check the height is a positive integer
        if (!isPosInt(heightText)) {
            showAlert("Error: Height must be a positive integer!");
            return;
        }
        
        // Check the width is a positive integer
        if (!isPosInt(widthText)) {
            showAlert("Error: Width must be a positive integer!");
            return;
        }

        // Check the displaced threshold is an integer
        if (!isInt(displacedThresholdText)) {
            showAlert("Error: Displaced threshold must be an integer!");
            return;
        }

        // Convert to valid inputs
        int height = Integer.parseInt(heightText);
        int width = Integer.parseInt(widthText);
        int displacedThreshold = Integer.parseInt(displacedThresholdText);

        System.out.println("Obstacle Name: " + obstacleNameField.getText() + "\n" + "Height: " + heightField.getText() + "\n" + "Width: " + widthField.getText() + "\n" + "Displaced Threshold: " + displacedThresholdField.getText());

        try {
            Obstacle obstacle = new Obstacle(obstacleNameField.getText(), Integer.parseInt(heightField.getText()), Integer.parseInt(widthField.getText()), Integer.parseInt(displacedThresholdField.getText()));
            obstacleConfigController.addObstacle(obstacle);
        } catch (Exception e){
            System.err.println(e.getMessage());
        }

        closeWindow(event);
    }

    // Close the popup window
    private void closeWindow(ActionEvent event) {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.close();
    }

    // Returns true if the text is an integer
    private boolean isInt(String str) {
        try {
            int val = Integer.parseInt(str);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    // Returns true if the text is a positive integer
    private boolean isPosInt(String str) {
        try {
            int val = Integer.parseInt(str);
            return val > 0;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    // Shows an alert message if there is an error
    private void showAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Input Error");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    // Set obstacle config controller
    public void setObstacleConfigController(obstacleConfigController obstacleConfigController) { this.obstacleConfigController = obstacleConfigController; }

}
