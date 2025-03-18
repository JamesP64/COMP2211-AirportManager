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
    protected TextField leftThresholdField;

    @FXML
    protected TextField rightThresholdField;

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
        String leftThreshText = leftThresholdField.getText();
        String rightThreshText = rightThresholdField.getText();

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

        // Check the left threshold distance is an integer
        if (!isInt(leftThreshText)) {
            showAlert("Error: Left threshold distance must be an integer!");
            return;
        }

        // Check the right threshold distance is an integer
        if (!isInt(rightThreshText)) {
            showAlert("Error: Right threshold distance must be an integer!");
            return;
        }

        // Convert to valid inputs
        int height = Integer.parseInt(heightText);
        int leftThreshold = Integer.parseInt(leftThreshText);
        int rightThreshold = Integer.parseInt(rightThreshText);

        System.out.println("Obstacle Name: " + name + "\n" + "Height: " + height + "\n" + "Left Threshold Distance: " + leftThreshold + "\n" + "Right Threshold Distance: " + rightThreshold);

        try {
            Obstacle obstacle = new Obstacle(name, height, leftThreshold, rightThreshold);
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
