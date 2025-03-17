package com.softwarecoursework;

import javafx.event.ActionEvent;
import javafx.scene.Node;
import javafx.scene.control.Alert;
import javafx.stage.Stage;

public class InputForm {

    // Close the popup window
    protected void closeWindow(ActionEvent event) {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.close();
    }

    // Returns true if the text is an integer
    protected boolean isInt(String str) {
        try {
            int val = Integer.parseInt(str);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    // Returns true if the text is a positive integer
    protected boolean isPosInt(String str) {
        try {
            int val = Integer.parseInt(str);
            return val >= 0;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    // Shows an alert message if there is an error
    protected void showAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Input Error");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

}
