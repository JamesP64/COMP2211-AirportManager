package com.softwarecoursework.View.Controllers.Settings;

import com.softwarecoursework.Model.Airport;
import com.softwarecoursework.Model.DirectedRunway;
import com.softwarecoursework.Model.Runway;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;

public class EditRunwayController extends AddRunwayController {

    private Runway runway;

    @FXML
    void confirmButtonClicked(ActionEvent event) {
        System.out.println("Confirm Button Pressed");

        Airport airport = airportComboBox.getSelectionModel().getSelectedItem();
        String numText1 = numField1.getText();
        String numText2 = numField2.getText();
        String letText1 = letField1.getText();
        String letText2 = letField2.getText();
        String toraText1 = toraField1.getText();
        String toraText2 = toraField2.getText();
        String todaText1 = todaField1.getText();
        String todaText2 = todaField2.getText();
        String asdaText1 = asdaField1.getText();
        String asdaText2 = asdaField2.getText();
        String ldaText1 = ldaField1.getText();
        String ldaText2 = ldaField2.getText();

        // Check if airport has a valid name
        if (airport.getName().trim().isEmpty()) {
            showAlert("Error: Airport can't be empty!");
            return;
        }

        //TODO: Check for empty fields

        // Convert to valid inputs
        int num1 = Integer.parseInt(numText1);
        int num2 = Integer.parseInt(numText2);
        int tora1 = Integer.parseInt(toraText1);
        int tora2 = Integer.parseInt(toraText2);
        int toda1 = Integer.parseInt(todaText1);
        int toda2 = Integer.parseInt(todaText2);
        int asda1 = Integer.parseInt(asdaText1);
        int asda2 = Integer.parseInt(asdaText2);
        int lda1 = Integer.parseInt(ldaText1);
        int lda2 = Integer.parseInt(ldaText2);

        try {
            System.out.println("TESTEST");
            DirectedRunway runway1 = new DirectedRunway(airport, num1, letText1, tora1, toda1, asda1, lda1);
            DirectedRunway runway2 = new DirectedRunway(airport, num2, letText2, tora2, toda2, asda2, lda2);
            Runway newRunway = new Runway(runway1, runway2);
            runwayConfigController.editRunway(runway, newRunway);
            System.out.println("---ADDED---");
            System.out.println("airportName: " + runway1.getAirport());
            System.out.println("Runway 1: " + "\n" + "Runway Number: " + runway1.getRunwayNum() + "\n" + "Runway Letter: " + runway1.getRunwayLet() + "\n" + "TORA: " + runway1.getTORA() + "\n" + "TODA: " + runway1.getTODA() + "\n" + "ASDA: " + runway1.getASDA() + "\n" + "LDA: " + runway1.getLDA() + "\n" + "Displaced Threshold: " + runway1.getDisplacedThreshold() + "\n" + "Stopway: " + runway1.getStopway() + "\n" + "Clearway: " + runway1.getClearway());
            System.out.println("Runway 2: " + "\n" + "Runway Number: " + runway2.getRunwayNum() + "\n" + "Runway Letter: " + runway2.getRunwayLet() + "\n" + "TORA: " + runway2.getTORA() + "\n" + "TODA: " + runway2.getTODA() + "\n" + "ASDA: " + runway2.getASDA() + "\n" + "LDA: " + runway2.getLDA() + "\n" + "Displaced Threshold: " + runway2.getDisplacedThreshold() + "\n" + "Stopway: " + runway2.getStopway() + "\n" + "Clearway: " + runway2.getClearway());
            closeWindow(event); //Close window when there's a successful runway added
        } catch (Exception e) {
            System.err.println(e.getMessage());
            showAlert(e.getMessage());
        }

    }

    // Set the text entries for the runway to edit
    public void setRunwayToEdit(Runway runway) {
        this.runway = runway;
        DirectedRunway runway1 = runway.getLeftRunway();
        DirectedRunway runway2 = runway.getRightRunway();
        airportComboBox.getSelectionModel().select(runway1.getAirport());
        numField1.setText(String.valueOf(runway1.getRunwayNum()));
        numField2.setText(String.valueOf(runway2.getRunwayNum()));
        letField1.setText(runway1.getRunwayLet());
        letField2.setText(runway2.getRunwayLet());
        toraField1.setText(String.valueOf(runway1.getTORA()));
        toraField2.setText(String.valueOf(runway2.getTORA()));
        todaField1.setText(String.valueOf(runway1.getTODA()));
        todaField2.setText(String.valueOf(runway2.getTODA()));
        asdaField1.setText(String.valueOf(runway1.getASDA()));
        asdaField2.setText(String.valueOf(runway2.getASDA()));
        ldaField1.setText(String.valueOf(runway1.getLDA()));
        ldaField2.setText(String.valueOf(runway2.getLDA()));
    }
}

