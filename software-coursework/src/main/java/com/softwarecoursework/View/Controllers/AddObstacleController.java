package com.softwarecoursework.View.Controllers;

import com.softwarecoursework.InputForm;
import com.softwarecoursework.Model.Obstacle;
import com.softwarecoursework.Model.ObstacleList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;

public class AddObstacleController extends InputForm {

    @FXML
    protected TextField obstacleNameField;

    @FXML
    protected TextField heightField;

    @FXML
    protected TextField leftThresholdField;

    @FXML
    protected TextField rightThresholdField;
    @FXML
    protected TextField centrelineField;

    protected ObstacleConfigController obstacleConfigController;
    private ObstacleList obstacleList = ObstacleList.getInstance();

    @FXML
    protected void cancelButtonClicked(ActionEvent event) {
        closeWindow(event);
    }

    @FXML
    private void addButtonClicked(ActionEvent event) {

        // Get text field inputs
        String inputname = obstacleNameField.getText();
        String heightText = heightField.getText();
        String leftThreshText = leftThresholdField.getText();
        String rightThreshText = rightThresholdField.getText();
        String centrelineText = centrelineField.getText();

        //Parameter Checking

        // Check it has a valid name
        if (inputname.trim().isEmpty()) {
            showAlert("Error: Name can't be empty!");
            return;
        }

        // Check the height is an integer
        if (!isInt(heightText)) {
            showAlert("Error: Height is not an integer!");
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

      if (!isInt(centrelineText)) {
        showAlert("Error: Centre line distance must be an integer!");
        return;
      }

        // Convert to valid inputs
        int height = Integer.parseInt(heightText);
        int leftThreshold = Integer.parseInt(leftThreshText);
        int rightThreshold = Integer.parseInt(rightThreshText);
        int centreline = Integer.parseInt(centrelineText);

        System.out.println("Obstacle Name: " + inputname + "\n" + "Height: " + height + "\n" + "Left Threshold Distance: " + leftThreshold + "\n" + "Right Threshold Distance: " + rightThreshold + "\n" + "Centre Line Distance: " + centreline);

        try {
            Obstacle obstacle = new Obstacle(inputname, height, leftThreshold, rightThreshold,centreline);
            obstacleConfigController.addObstacle(obstacle);
            closeWindow(event); //Close window when there's a successful obstacle added
        } catch (Exception e){
            showAlert("Error: " + e.getMessage());
            System.err.println(e.getMessage());
        }

    }

    public void setObstacleConfigController(ObstacleConfigController obstacleConfigController) {
        this.obstacleConfigController = obstacleConfigController;
    }
}
