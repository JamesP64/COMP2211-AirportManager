package com.softwarecoursework;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class settingsController {

    // Back button is clicked so return to top view
    @FXML
    void backButtonClicked(ActionEvent event) {
        System.out.println("backButtonClicked");

        // Try load the top view scene
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/topView.fxml"));
            Parent topView = loader.load();
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(topView));
            stage.show();
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }

    // Airport settings button is clicked so open up airport settings
    @FXML
    void airportSettingButtonClicked(ActionEvent event) {
        System.out.println("airportSettingButtonClicked");

        // Try load the airport settings scene
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/airportConfig.fxml"));
            Parent topView = loader.load();
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(topView));
            stage.show();
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }

    // Obstacle settings button is clicked so open up obstacle settings
    @FXML
    void obstacleSettingsButtonClicked(ActionEvent event) {
        System.out.println("obstacleSettingsButtonClicked");

        // Try load the obstacle settings scene
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/obstacleConfig.fxml"));
            Parent topView = loader.load();
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(topView));
            stage.show();
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }

}
