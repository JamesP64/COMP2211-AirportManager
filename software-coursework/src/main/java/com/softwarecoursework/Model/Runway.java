package com.softwarecoursework.Model;

import javafx.beans.binding.Bindings;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

import java.util.Objects;

// This class holds the information for a given runway so that it can be used in calculations
public class Runway {

    private StringProperty name = new SimpleStringProperty(""); // Holds the name of the runway so that it can be referenced
    private DirectedRunway leftRunway;
    private DirectedRunway rightRunway; // Holds the two directed runways associated with this physical runway

    // Constructor for the runway class
    public Runway(DirectedRunway leftRunway,
                  DirectedRunway rightRunway) throws Exception {
        if (leftRunway == null || rightRunway == null){
            throw new NullPointerException("Error: Runway is null");
        } else if (((leftRunway.getRunwayNum() + 18) % 36 != rightRunway.getRunwayNum()) && !(leftRunway.getRunwayNum() == 18 && rightRunway.getRunwayNum() == 36) && !(rightRunway.getRunwayNum() == 18 && leftRunway.getRunwayNum() == 36)) {
            throw new Exception("Error: Runway numbers must face opposite directions");
        } else if ((Objects.equals(leftRunway.getRunwayLet(), "C") && !Objects.equals(rightRunway.getRunwayLet(), "C"))) {
            throw new Exception("Error: Invalid Runway Designator Combinations \n Runway Combination should be: (R, L) (L, R) (C, C)");
        }

        name.bind(Bindings.createStringBinding(() ->
                leftRunway.getAirport().getName() + " " + leftRunway.getRunwayName() + " / " + rightRunway.getRunwayName(),
                leftRunway.airportProperty(),  // Assuming these property methods exist
                leftRunway.runwayNameProperty(),
                rightRunway.runwayNameProperty()));
        this.leftRunway = leftRunway;
        this.rightRunway = rightRunway;
    }

    public String getName() {
        return (leftRunway.getAirport().getName() + " " + leftRunway.getRunwayName() + " / " + rightRunway.getRunwayName());
    }
    public String getReverseName() { return (rightRunway.getAirport().getName() + " " + rightRunway.getRunwayName() + " / " + leftRunway.getRunwayName());}

    public void setName(String name) {
        this.name = new SimpleStringProperty(name);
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
