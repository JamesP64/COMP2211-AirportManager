package com.softwarecoursework.View.Controllers.Settings;

import com.softwarecoursework.InputForm;
import com.softwarecoursework.Model.Airport;
import com.softwarecoursework.Model.DirectedRunway;
import com.softwarecoursework.Model.Runway;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;

public class AddAirportController extends InputForm {

    // The text field for the airport that the runway is in
    @FXML
    protected TextField airportNameField;

    // The text fields
    @FXML
    protected TextField cityField;
    @FXML
    protected TextField latitudeField;
    @FXML
    protected TextField longitudeField;

    protected AirportConfigController airportConfigController;


    @FXML
    void addButtonClicked(ActionEvent event) {


        String airportName = airportNameField.getText();
        String city = cityField.getText();
        String lat = latitudeField.getText();
        String lon = longitudeField.getText();


        // Check if airport has a valid name
        if (airportName.trim().isEmpty()) {
            showAlert("Error: Airport name can't be empty!");
            return;
        }

        double latitude = Double.parseDouble(lat);
        double longitude = Double.parseDouble(lon);

        try {
            Airport airport = new Airport(airportName, city, latitude, longitude);
            airportConfigController.addAirport(airport);
            System.out.println("---ADDED---");
            System.out.println("airportName: " + airport.getName());
            System.out.println("city: " + airport.getCity() + "\n" + "latitude: " + airport.getLatitude() + "\n" + "longitude: " + airport.getLongitude());
            closeWindow(event); //Close window when there's a successful runway added
        } catch (Exception e) {
            showAlert(e.getMessage());
            System.err.println(e.getMessage());
        }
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
