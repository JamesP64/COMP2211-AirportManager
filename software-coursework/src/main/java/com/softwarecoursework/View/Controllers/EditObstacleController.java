package com.softwarecoursework.View.Controllers;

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
            Obstacle newObstacle = new Obstacle(name, height, leftThreshold, rightThreshold);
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
        leftThresholdField.setText(String.valueOf(obstacle.getLeftThresholdDistance()));
        rightThresholdField.setText(String.valueOf(obstacle.getRightThresholdDistance()));
    }

}
