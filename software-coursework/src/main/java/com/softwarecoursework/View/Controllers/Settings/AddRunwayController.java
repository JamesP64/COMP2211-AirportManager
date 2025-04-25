package com.softwarecoursework.View.Controllers.Settings;

import com.softwarecoursework.InputForm;
import com.softwarecoursework.Model.DirectedRunway;
import com.softwarecoursework.Model.Runway;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;

public class AddRunwayController extends InputForm {

    // The text field for the airport that the runway is in
    @FXML
    protected TextField airportNameField;

    // The text field for the number associated with the heading direction of each runway
    @FXML
    protected TextField numField1, numField2;

    // The text field for the letter used to distinguish between parallel runways
    @FXML
    protected TextField letField1, letField2;

    // The text field for the TORA of each runway
    @FXML
    protected TextField toraField1, toraField2;

    // The text field for the TODA of each runway
    @FXML
    protected TextField todaField1, todaField2;

    // The text field for the ASDA of each runway
    @FXML
    protected TextField asdaField1, asdaField2;

    // The text field for the LDA of each runway
    @FXML
    protected TextField ldaField1, ldaField2;

    protected RunwayConfigController runwayConfigController;


    @FXML
    void addButtonClicked(ActionEvent event) {


        String airportName = airportNameField.getText();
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
        if (airportName.trim().isEmpty()) {
            showAlert("Error: Airport name can't be empty!");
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
            DirectedRunway runway1 = new DirectedRunway(airportName, num1, letText1, tora1, toda1, asda1, lda1);
            DirectedRunway runway2 = new DirectedRunway(airportName, num2, letText2, tora2, toda2, asda2, lda2);
            runway1.setOtherRunway(runway2);
            runway2.setOtherRunway(runway1);
            Runway runway = new Runway(runway1, runway2);
            runwayConfigController.addRunway(runway);
            System.out.println("---ADDED---");
            System.out.println("airportName: " + runway1.getAirportName());
            System.out.println("Runway 1: " + "\n" + "Runway Number: " + runway1.getRunwayNum() + "\n" + "Runway Letter: " + runway1.getRunwayLet() + "\n" + "TORA: " + runway1.getTORA() + "\n" + "TODA: " + runway1.getTODA() + "\n" + "ASDA: " + runway1.getASDA() + "\n" + "LDA: " + runway1.getLDA() + "\n" + "Displaced Threshold: " + runway1.getDisplacedThreshold() + "\n" + "Stopway: " + runway1.getStopway() + "\n" + "Clearway: " + runway1.getClearway());
            System.out.println("Runway 2: " + "\n" + "Runway Number: " + runway2.getRunwayNum() + "\n" + "Runway Letter: " + runway2.getRunwayLet() + "\n" + "TORA: " + runway2.getTORA() + "\n" + "TODA: " + runway2.getTODA() + "\n" + "ASDA: " + runway2.getASDA() + "\n" + "LDA: " + runway2.getLDA() + "\n" + "Displaced Threshold: " + runway2.getDisplacedThreshold() + "\n" + "Stopway: " + runway2.getStopway() + "\n" + "Clearway: " + runway2.getClearway());
            closeWindow(event); //Close window when there's a successful runway added
        } catch (Exception e) {
            showAlert(e.getMessage());
            System.err.println(e.getMessage());
        }
    }

    public void setAiportConfigController(RunwayConfigController runwayConfigController) {
        this.runwayConfigController = runwayConfigController;
    }

    @FXML
    void cancelButtonClicked(ActionEvent event) {
        closeWindow(event);
    }

    // Returns true if the text is an integer from 1 to 36
    protected boolean isDirNum(String str) {
        try {
            int val = Integer.parseInt(str);
            return val >= 1 && val <= 36;
        } catch (NumberFormatException e) {
            return false;
        }
    }

}
