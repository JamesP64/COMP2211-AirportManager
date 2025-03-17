package com.softwarecoursework;

import com.softwarecoursework.Model.Obstacle;
import javafx.fxml.FXML;
import javafx.event.ActionEvent;

public class EditObstacleController extends AddObstacleController {

    private Obstacle obstacle;

    @FXML
    private void confirmButtonClicked(ActionEvent event) {
        System.out.println("Confirm button clicked");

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
            Obstacle newObstacle = new Obstacle(obstacleNameField.getText(), Integer.parseInt(heightField.getText()), Integer.parseInt(widthField.getText()), Integer.parseInt(displacedThresholdField.getText()));
            obstacleConfigController.editObstacle(obstacle, newObstacle);
        } catch (Exception e){
            System.err.println(e.getMessage());
        }

        closeWindow(event);
    }

    // Set the text entries for the obstacle to edit
    public void setObstacleToEdit(Obstacle obstacle) {
        this.obstacle = obstacle;
        obstacleNameField.setText(obstacle.getName());
        heightField.setText(String.valueOf(obstacle.getHeight()));
        widthField.setText(String.valueOf(obstacle.getLeftThresholdDistance()));
        displacedThresholdField.setText(String.valueOf(obstacle.getRightThresholdDistance()));
    }

}
