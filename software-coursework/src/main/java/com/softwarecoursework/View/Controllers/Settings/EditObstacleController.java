package com.softwarecoursework.View.Controllers.Settings;

import com.softwarecoursework.Model.Obstacle;
import com.softwarecoursework.Model.ObstacleList;
import com.softwarecoursework.Model.Runway;
import javafx.fxml.FXML;
import javafx.event.ActionEvent;

public class EditObstacleController extends AddObstacleController {

    private Obstacle obstacle;
    private ObstacleList obstacleList = ObstacleList.getInstance();

    @FXML
    private void confirmButtonClicked(ActionEvent event) {
        System.out.println("Confirm button clicked");

        // Get text field inputs
        String name = obstacleNameField.getText();
        String heightText = heightField.getText();
        String leftThreshText = leftThresholdField.getText();
        String rightThreshText = rightThresholdField.getText();
        String centrelineText = centrelineField.getText();

      //Parameter Checking

      // Check it has a valid name
      if (name.trim().isEmpty()) {
        showAlert("Error: Name can't be empty!");
        return;
      }

      for (Obstacle obs : obstacleList.getObstacleList()) {
        if (obs.getName().equalsIgnoreCase(name) && obs != obstacle) {
          showAlert("Error: Name already exists!");
          return;
        }
      }


        // Check the left threshold distance is an integer
        if (!isInt(heightText)) {
            showAlert("Error: Height must be an integer!");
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

        Runway runway = runwayComboBox.getSelectionModel().getSelectedItem();

        if (runway == null) {
            showAlert("Error: Please select a runway!");
            return;
        }

        System.out.println("Obstacle Name: " + name + "\n" + "Height: " + height + "\n" + "Left Threshold Distance: " + leftThreshold + "\n" + "Right Threshold Distance: " + rightThreshold + "\n" + "Centre Line Distance: " + centreline);

        try {
            Obstacle newObstacle = new Obstacle(name, height, leftThreshold, rightThreshold, centreline, runway);
            obstacleConfigController.editObstacle(obstacle, newObstacle);
            closeWindow(event); //Close window when there's a successful obstacle added
        } catch (Exception e){
            System.err.println(e.getMessage());
            showAlert(e.getMessage());
        }

    }

    // Set the text entries for the obstacle to edit
    public void setObstacleToEdit(Obstacle obstacle) {
        this.obstacle = obstacle;
        runwayComboBox.getSelectionModel().select(obstacle.getRunway());
        obstacleNameField.setText(obstacle.getName());
        heightField.setText(String.valueOf(obstacle.getHeight()));
        leftThresholdField.setText(String.valueOf(obstacle.getLeftThresholdDistance()));
        rightThresholdField.setText(String.valueOf(obstacle.getRightThresholdDistance()));
        centrelineField.setText(String.valueOf(obstacle.getCentreLineDistance()));
    }

}
