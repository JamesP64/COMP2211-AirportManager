package com.softwarecoursework.View.Controllers;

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
    protected TextField toraField1,toraField2;

    // The text field for the TODA of each runway
    @FXML
    protected TextField todaField1, todaField2;

    // The text field for the ASDA of each runway
    @FXML
    protected TextField asdaField1, asdaField2;

    // The text field for the LDA of each runway
    @FXML
    protected TextField ldaField1, ldaField2;

    // The text field for the displaced threshold of each runway
    @FXML
    protected TextField displaceThreshField1, displaceThreshField2;

    // The text field for the stopway of each runway
    @FXML
    protected TextField stopwayField1, stopwayField2;

    // The text field for the clearway of each runway
    @FXML
    protected TextField clearwayField1, clearwayField2;
    protected AirportConfigController airportConfigController;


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
        String displaceThreshText1 = displaceThreshField1.getText();
        String displaceThreshText2 = displaceThreshField2.getText();
        String stopwayText1 = stopwayField1.getText();
        String stopwayText2 = stopwayField2.getText();
        String clearwayText1 = clearwayField1.getText();
        String clearwayText2 = clearwayField2.getText();


        // Check if airport has a valid name
        if (airportName.trim().isEmpty()) {
            showAlert("Error: Airport name can't be empty!");
            return;
        }

        // Check if runway 1 has number from 1 to 36
        if (!isDirNum(numText1)) {
            showAlert("Error: Runway 1 number has to be between 1 and 36!");
            return;
        }

        // Check if runway 2 has number from 1 to 36
        if (!isDirNum(numText2)) {
            showAlert("Error: Runway 2 number has to be between 1 and 36!");
            return;
        }

        // Check if runway 1 has a letter that is L, C or R
        if (!(letText1.equals("L") || letText1.equals("C") || letText1.equals("R"))) {
            showAlert("Error: Runway 1 letter has to be left, right or centre!");
            return;
        }

        // Check if runway 2 has a letter that is L, C or R
        if (!(letText2.equals("L") || letText2.equals("C") || letText2.equals("R"))) {
            showAlert("Error: Runway 2 letter has to be left, right or centre!");
            return;
        }

        // Check if runway 1 has TORA that is positive integer
        if (!isPosInt(toraText1)) {
            showAlert("Error: Runway 1 TORA needs to be a positive integer!");
            return;
        }

        // Check if runway 2 has TORA that is positive integer
        if (!isPosInt(toraText2)) {
            showAlert("Error: Runway 2 TORA needs to be a positive integer!");
            return;
        }

        // Check if runway 1 has TODA that is positive integer
        if (!isPosInt(todaText1)) {
            showAlert("Error: Runway 1 TODA needs to be a positive integer!");
            return;
        }

        // Check if runway 2 has TODA that is positive integer
        if (!isPosInt(todaText2)) {
            showAlert("Erorr: Runway 2 TODA needs to be a positive integer!");
            return;
        }

        // Check if runway 1 has ASDA that is positive integer
        if (!isPosInt(asdaText1)) {
            showAlert("Error: Runway 1 ASDA needs to be a positive integer!");
            return;
        }

        // Check if runway 2 has ASDA that is positive integer
        if (!isPosInt(asdaText2)) {
            showAlert("Error: Runway 2 ASDA needs to be a positive integer!");
            return;
        }

        // Check if runway 1 has LDA that is positive integer
        if (!isPosInt(ldaText1)) {
            showAlert("Error: Runway 1 LDA needs to be a positive integer!");
            return;
        }

        // Check if runway 2 has LDA that is positive integer
        if (!isPosInt(ldaText2)) {
            showAlert("Error: Runway 2 LDA needs to be a positive integer!");
            return;
        }

        // Check if runway 1 has an integer displaced threshold
        if (!isInt(displaceThreshText1)) {
            showAlert("Error: Runway 1 displaced threshold needs to be an integer!");
            return;
        }

        // Check if runway 2 has an integer displaced threshold
        if (!isInt(displaceThreshText2)) {
            showAlert("Error: Runway 2 displaced threshold needs to be an integer!");
            return;
        }

        // Check if runway 1 stopway is positive integer
        if (!isPosInt(stopwayText1)) {
            showAlert("Error: Runway 1 stopway needs to be a positive integer!");
            return;
        }

        // Check if runway 2 stopway is a positive integer
        if (!isPosInt(stopwayText2)) {
            showAlert("Error: Runway 2 stopway needs to be a positive integer!");
            return;
        }

        // Check if runway 1 clearway is a positive integer
        if (!isPosInt(clearwayText1)) {
            showAlert("Error: Runway 1 clearway needs to be a positive integer!");
            return;
        }

        // Check if runway 2 clearway is a positive integer
        if (!isPosInt(clearwayText2)) {
            showAlert("Error: Runway 2 clearway needs to be a positive integer!");
            return;
        }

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
        int displaceThresh1 = Integer.parseInt(displaceThreshText1);
        int displaceThresh2 = Integer.parseInt(displaceThreshText2);
        int stopway1 = Integer.parseInt(stopwayText1);
        int stopway2 = Integer.parseInt(stopwayText2);
        int clearway1 = Integer.parseInt(clearwayText1);
        int clearway2 = Integer.parseInt(clearwayText2);

        // Check num1 and num2 are opposite
        if ((num1 + 18) % 36 != num2) {
            showAlert("Error: Runway 1 and 2 must be heading in the opposite direction!");
            return;
        }

        // Check runway letters match up correctly L and R
        if (letText1.equals("L") && !letText2.equals("R")) {
            showAlert("Erorr: A left runway must be matched up with a right runway!");
            return;
        }

        // Check runway letters match up correctly R and L
        if (letText1.equals("R") && !letText2.equals("L")) {
            showAlert("Error: A right runway must be matched up with a left runway!");
            return;
        }

        // Check runway letters match up correctly C and C
        if (letText1.equals("C") && !letText2.equals("C")) {
            showAlert("Error: A centre runway must be matched up with a centre runway!");
            return;
        }




        System.out.println("airportName: " + airportName);
        System.out.println("Runway 1: " + "\n" + "Runway Number: " + num1 + "\n"
                + "Runway Letter: " + letText1 + "\n" + "TORA: " + tora1 + "\n"
                + "TODA: " + toda1 + "\n" + "ASDA: " + asda1 + "\n" + "LDA: " + lda1 + "\n"
                + "Displaced Threshold: " + displaceThresh1 + "\n" + "Stopway: " + stopway1 + "\n"
                + "Clearway: " + clearway1);
        System.out.println("Runway 2: " + "\n" + "Runway Number: " + num2 + "\n"
                + "Runway Letter: " + letText2 + "\n" + "TORA: " + tora2 + "\n"
                + "TODA: " + toda2 + "\n" + "ASDA: " + asda2 + "\n" + "LDA: " + lda2 + "\n"
                + "Displaced Threshold: " + displaceThresh2 + "\n" + "Stopway: " + stopway2 + "\n"
                + "Clearway: " + clearway2);



        try {
            DirectedRunway runway1 = new DirectedRunway(airportName,num1+letText1,num1, letText1, tora1, toda1, asda1, lda1, displaceThresh1, stopway1, clearway1);
            DirectedRunway runway2 = new DirectedRunway(airportName,num2+letText1,num2, letText2, tora2, toda2, asda2, lda2, displaceThresh2, stopway2, clearway2);
            runway1.setOtherRunway(runway2);
            runway2.setOtherRunway(runway1);
            Runway runway = new Runway(numText1 + letText1 + " & " + numText2 + letText2, runway1, runway2);
            airportConfigController.addRunway(runway);
        } catch (Exception e) {
            showAlert("Error: " + e.getMessage());
            System.err.println(e.getMessage());
        }
        closeWindow(event);
    }

    public void setAiportConfigController(AirportConfigController airportConfigController) {
        this.airportConfigController = airportConfigController;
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
