package com.softwarecoursework;

import com.softwarecoursework.Model.DirectedRunway;
import com.softwarecoursework.Model.Obstacle;
import com.softwarecoursework.Model.Runway;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;

public class AddRunwayController extends InputForm {

    @FXML
    private TextField runwayNameField;

    @FXML
    private TextField todaField;

    @FXML
    private TextField toraField;

    @FXML
    private TextField asdaField;

    @FXML
    private TextField ldaField;

    @FXML
    void addButtonClicked(ActionEvent event) {

        // Get text field inputs
        String name = runwayNameField.getText();
        String todaText = todaField.getText();
        String toraText = toraField.getText();
        String asdaText = asdaField.getText();
        String ldaText = ldaField.getText();

        // Check it has a valid name
        if (name.trim().isEmpty()) {
            showAlert("Error: Name can't be empty!");
            return;
        }

        // Check the toda is a positive integer
        if (!isPosInt(todaText)) {
            showAlert("Error: TODA must be a positive integer!");
            return;
        }

        // Check the tora is a positive integer
        if (!isPosInt(toraText)) {
            showAlert("Error: TORA must be a positive integer!");
            return;
        }

        // Check the asda is a positive integer
        if (!isPosInt(asdaText)) {
            showAlert("Error: ASDA must be a positive integer!");
            return;
        }

        // Check the lda is a positive integer
        if (!isPosInt(ldaText)) {
            showAlert("Error: LDA must be a positive integer!");
            return;
        }

        // Convert to valid inputs
        int toda = Integer.parseInt(todaText);
        int tora = Integer.parseInt(toraText);
        int asda = Integer.parseInt(asdaText);
        int lda = Integer.parseInt(ldaText);

        System.out.println("Runway Name: " + name + "\n" + "TODA: " + toda + "\n" + "TORA: " + tora + "\n" + "ASDA: " + asda + "\n" + "LDA: " + lda);

        try {
            DirectedRunway runway = new DirectedRunway(999, name, tora, toda, asda, lda, 999, 999, 999);
        } catch (Exception e){
            System.err.println(e.getMessage());
        }

        closeWindow(event);
    }

    @FXML
    void cancelButtonClicked(ActionEvent event) {
        closeWindow(event);
    }

}
