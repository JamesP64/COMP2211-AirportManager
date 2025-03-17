package com.softwarecoursework;

import com.softwarecoursework.Model.Obstacle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class AddObstacleController extends InputForm {

    @FXML
    protected TextField obstacleNameField;

    @FXML
    protected TextField heightField;

    @FXML
    protected TextField widthField;

    @FXML
    protected TextField displacedThresholdField;

    protected ObstacleConfigController obstacleConfigController;

    @FXML
    protected void cancelButtonClicked(ActionEvent event) {
        closeWindow(event);
    }

    @FXML
    private void addButtonClicked(ActionEvent event) {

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

        System.out.println("Obstacle Name: " + name + "\n" + "Height: " + height + "\n" + "Width: " + width + "\n" + "Displaced Threshold: " + displacedThreshold);

        try {
            Obstacle obstacle = new Obstacle(obstacleNameField.getText(), Integer.parseInt(heightField.getText()), Integer.parseInt(widthField.getText()), Integer.parseInt(displacedThresholdField.getText()));
            obstacleConfigController.addObstacle(obstacle);
        } catch (Exception e){
            System.err.println(e.getMessage());
        }

        closeWindow(event);
    }

    public void setObstacleConfigController(ObstacleConfigController obstacleConfigController) {
        this.obstacleConfigController = obstacleConfigController;
    }
}
