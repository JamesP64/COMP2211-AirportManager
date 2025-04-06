package com.softwarecoursework.Model;

import javafx.beans.binding.Bindings;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

// This class holds the information for a given runway so that it can be used in calculations
public class Runway {

    private StringProperty name = new SimpleStringProperty(""); // Holds the name of the runway so that it can be referenced
    private DirectedRunway leftRunway;
    private DirectedRunway rightRunway; // Holds the two directed runways associated with this physical runway

    // Constructor for the runway class
    public Runway(DirectedRunway leftRunway,
                  DirectedRunway rightRunway) {
        name.bind(Bindings.createStringBinding(() ->
                leftRunway.getAirportName() + " " + leftRunway.getRunwayName() + " / " + rightRunway.getRunwayName(),
                leftRunway.airportNameProperty(),  // Assuming these property methods exist
                leftRunway.runwayNameProperty(),
                rightRunway.runwayNameProperty()));
        this.leftRunway = leftRunway;
        this.rightRunway = rightRunway;
    }

    public String getName() {
        return name.get();
    }
    public String getReverseName() { return (rightRunway.getAirportName() + " " + rightRunway.getRunwayName() + " / " + leftRunway.getRunwayName());}

    public void setName(String name) {
        this.name.set(name);
    }

    public StringProperty nameProperty() {
        return name;
    }

    // Get the left runway
    public DirectedRunway getLeftRunway() {
        return leftRunway;
    }

    // Get the right runway
    public DirectedRunway getRightRunway() {
        return rightRunway;
    }

}
