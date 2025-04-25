package com.softwarecoursework.Model;

import javafx.beans.property.*;

public class Airport {

    private String name; // Name of the airport
    private String city; // City the airport is located in
    private double latitude; // Latitude of the airport
    private double longitude; // Longitude of the airport


    // Constructor for an airport
    public Airport(String name, String city, double latitude, double longitude) {
        this.name = name;
        this.city = city;
        this.latitude = latitude;
        this.longitude = longitude;
    }

    // Get the name of the airport
    public String getName() { return name; }

    // Get the city the airport is in
    public String getCity() { return city; }

    // Get the latitude of the airport
    public double getLatitude() { return latitude; }

    // Get the longitude the airport is in
    public double getLongitude() { return longitude; }

    //--------------------------------------------------------------------------------------------------------------
    // Properties


    public StringProperty airportNameProperty() {
        return new SimpleStringProperty(name);
    }

    public StringProperty cityProperty() { return new SimpleStringProperty(city); }

    public DoubleProperty latitudeProperty() { return new SimpleDoubleProperty(latitude); }

    public DoubleProperty longitudeProperty() { return new SimpleDoubleProperty(longitude); }
}
