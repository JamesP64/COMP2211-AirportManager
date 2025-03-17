package com.softwarecoursework;

import com.softwarecoursework.Model.DirectedRunway;
import com.softwarecoursework.Model.Obstacle;
import com.softwarecoursework.Model.Runway;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;

public class AddRunwayController extends InputForm {

    // The text field for the airport that the runway is in
    @FXML
    private TextField airportNameField;

    // The text field for the number associated with the heading direction of each runway
    @FXML
    private TextField numField1, numField2;

    // The text field for the letter used to distinguish between parallel runways
    @FXML
    private TextField letField1, letField2;

    // The text field for the TORA of each runway
    @FXML
    private TextField toraField1,toraField2;

    // The text field for the TODA of each runway
    @FXML
    private TextField todaField1, todaField2;

    // The text field for the ASDA of each runway
    @FXML
    private TextField asdaField1, asdaField2;

    // The text field for the LDA of each runway
    @FXML
    private TextField ldaField1, ldaField2;

    // The text field for the displaced threshold of each runway
    @FXML
    private TextField displaceThreshField1, displaceThreshField2;

    // The text field for the stopway of each runway
    @FXML
    private TextField stopwayField1, stopwayField2;

    // The text field for the clearway of each runway
    @FXML
    private TextField clearwayField1, clearwayField2;
    private AirportConfigController airportConfigController;


    /*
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
     */

    @FXML
    void addButtonClicked(ActionEvent event) {

        // Get text field inputs
        /*
        String name = runwayNameField.getText();
        String todaText = todaField.getText();
        String toraText = toraField.getText();
        String asdaText = asdaField.getText();
        String ldaText = ldaField.getText();
         */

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


        // Check it has a valid name
        /*
        if (name.trim().isEmpty()) {
            showAlert("Error: Name can't be empty!");
            return;
        }
         */

        // Check the toda is a positive integer
        /*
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
         */

        // Check if airport has a valid name
        if (airportName.trim().isEmpty()) {
            showAlert("Error: Airport name can't be empty!");
            return;
        }

        // Check THE REST OF THE THINGS (ILL DO LATER - PASCAL)

        // Convert to valid inputs
        /*
        int toda = Integer.parseInt(todaText);
        int tora = Integer.parseInt(toraText);
        int asda = Integer.parseInt(asdaText);
        int lda = Integer.parseInt(ldaText);
         */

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



        //System.out.println("Runway Name: " + name + "\n" + "TODA: " + toda + "\n" + "TORA: " + tora + "\n" + "ASDA: " + asda + "\n" + "LDA: " + lda);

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

        /*
        try {
            DirectedRunway runway = new DirectedRunway(999, name, tora, toda, asda, lda, 999, 999, 999);
        } catch (Exception e){
            System.err.println(e.getMessage());
        }
         */

        try {
            DirectedRunway runway1 = new DirectedRunway(airportName,num1+letText1,num1, letText1, tora1, toda1, asda1, lda1, displaceThresh1, stopway1, clearway1);
            DirectedRunway runway2 = new DirectedRunway(airportName,num2+letText1,num2, letText2, tora2, toda2, asda2, lda2, displaceThresh2, stopway2, clearway2);
            Runway runway = new Runway(numText1 + letText1 + " & " + numText2 + letText2, runway1, runway2);
            airportConfigController.addRunway(runway);
        } catch (Exception e) {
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

}
