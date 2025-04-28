package com.softwarecoursework.View.Controllers.Settings;

import com.softwarecoursework.Model.Airport;
import com.softwarecoursework.Model.DirectedRunway;
import com.softwarecoursework.Model.Runway;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;

public class EditAirportController extends AddAirportController {

    private Airport airport;

    @FXML
    void confirmButtonClicked(ActionEvent event) {
        System.out.println("Confirm Button Pressed");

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
            Airport newAirport = new Airport(airportName, city, latitude, longitude);
            airportConfigController.editAirport(airport, newAirport);
            System.out.println("---ADDED---");
            System.out.println("airportName: " + airport.getName());
            System.out.println("city: " + airport.getCity() + "\n" + "latitude: " + airport.getLatitude() + "\n" + "longitude: " + airport.getLongitude());
            closeWindow(event); //Close window when there's a successful runway added
        } catch (Exception e) {
            System.err.println(e.getMessage());
            showAlert(e.getMessage());
        }

    }

    // Set the text entries for the airport to edit
    public void setAirportToEdit(Airport airport) {
        this.airport = airport;
        airportNameField.setText(airport.getName());
        cityField.setText(airport.getCity());
        latitudeField.setText(String.valueOf(airport.getLatitude()));
        longitudeField.setText(String.valueOf(airport.getLongitude()));
    }
}

