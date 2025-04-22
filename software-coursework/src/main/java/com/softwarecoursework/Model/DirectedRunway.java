package com.softwarecoursework.Model;

import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

// This class holds the information about a directed runway which makes up the two direction in a single physical runway
public class DirectedRunway {
    private int id; // Used for MYSQL connection

    private StringProperty airportName;
    private StringProperty runwayName;
    private int runwayNum; // Number which indicates the degree of heading direction from north for the runway
    private String runwayLet; // A letter which indicates position in case of parallel runways

    private int tora; // The length of runway available for take-off
    private int toda; // The length of runway plus any clearway, total distance aircraft can safely use for take-off and initial ascent
    private int asda; // The length of runway plus any stopway, total distance in case of aborted take-off
    private int lda; // The length of runway available for landing

    private int redTora, redToda, redAsda, redLda; // The reduced values given an obstacle is in the runway

    private int displaceThresh; // Threshold on point of runway, displaced portion can be used for take-off but not landing
    private int stopway; // The area beyond end of TORA, may be used in case of abandoned take-off so aircraft can stop safely
    private int clearway; // The area beyond end of TORA, may be used during aircraft's initial climb to specified height

    private DirectedRunway otherRunway; // The other directed runway from other heading direction

    // Constructor for the directed runway class
    public DirectedRunway(String airportName, int runwayNum, String runwayLet, int tora, int toda,
                          int asda, int lda) throws Exception {

        //Error Messages for invalid inputs for Runway
        if (runwayNum <= 0 || runwayNum > 36) {
            throw new IllegalArgumentException(
                    "Runway Number : " + runwayNum + " is invalid and must be between 1 and 36 inclusive");
        } else if (runwayLet == null || runwayLet.isEmpty() || !runwayLet.matches("[LCR]")) {
            throw new IllegalArgumentException(
                    "Runway Letter : " + runwayLet + " is invalid and can only be either R, L or C");
        } else if (tora < 0) {
            throw new Exception("Error: Runway " + runwayNum+runwayLet + " TORA is negative");
        } else if (toda < 0) {
            throw new Exception("Error: Runway " + runwayNum+runwayLet + " TODA is negative");
        } else if (asda < 0) {
            throw new Exception("Error: Runway " + runwayNum+runwayLet + " ASDA is negative");
        } else if (lda < 0) {
            throw new Exception("Error: Runway " + runwayNum+runwayLet + " LDA is negative");
        } else if (toda < tora){
            throw new Exception("Error: Runway " + runwayNum+runwayLet + " TODA is less than TORA");
        } else if (asda < tora){
            throw new Exception("Error: Runway " + runwayNum+runwayLet + " ASDA is less than TORA");
        } else if (tora < lda){
            throw new Exception("Error: Runway " + runwayNum+runwayLet + " TORA is less than LDA");
        }

        // Just set the values for now
        this.airportName = new SimpleStringProperty(airportName);
        this.runwayName = new SimpleStringProperty(runwayNum + runwayLet);
        this.runwayNum = runwayNum;
        this.runwayLet = runwayLet;
        this.tora = tora;
        this.toda = toda;
        this.asda = asda;
        this.lda = lda;
        this.displaceThresh = tora - lda;
        this.stopway = asda - tora;
        this.clearway = toda - tora;

        // Set reduced values to default and change if needed
        redTora = tora;
        redToda = toda;
        redAsda = asda;
        redLda = lda;
    }

    //--------------------------------------------------------------------------------------------------------------
    // Getters

    //Get airport name
    public String getAirportName() {
        return airportName.get();
    }

    //Get other runway
    public DirectedRunway getOtherRunway() {
        return otherRunway;
    }

    //Get runway name
    public String getRunwayName() {
        return runwayName.get();
    }

    // Get the runway letter
    public String getRunwayLet() {
        return runwayLet;
    }

    // Get the runway number
    public int getRunwayNum() {
        return runwayNum;
    }

    // Get the TORA
    public int getTORA() {
        return tora;
    }

    // Get the TODA
    public int getTODA() {
        return toda;
    }

    // Get the ASDA
    public int getASDA() {
        return asda;
    }

    // Get the LDA
    public int getLDA() {
        return lda;
    }

    // Get the displaced threshold
    public int getDisplacedThreshold() {
        return displaceThresh;
    }

    // Get the stopway
    public int getStopway() {
        return stopway;
    }

    // Get the clearway
    public int getClearway() {
        return clearway;
    }

    // Get the reduced TORA
    public int getReducedTora() {
        return redTora;
    }

    // Get the reduced TODA
    public int getReducedToda() {
        return redToda;
    }

    // Get the reduced ASDA
    public int getReducedAsda() {
        return redAsda;
    }

    // Get the reduced LDA
    public int getReducedLda() {
        return redLda;
    }

    public int getId() {
        return id;
    }

    public int getRunwayNumber() { return runwayNum; }

    public String getDesignator() {return runwayLet;}



    //--------------------------------------------------------------------------------------------------------------
    // Setters

    // Set the reduced TORA
    public void setReducedTora(int redTora) throws Exception {
        if (redTora < 0) {
            throw new Exception("TORA can't be negative");
        }
        this.redTora = redTora;
    }

    // Set the reduced TODA
    public void setReducedToda(int redToda) throws Exception {
        if (redToda < 0) {
            throw new Exception("TODA can't be negative");
        }
        this.redToda = redToda;
    }

    // Set the reduced ASDA
    public void setReducedAsda(int redAsda) throws Exception {
        if (redAsda < 0) {
            throw new Exception("ASDA can't be negative");
        }
        this.redAsda = redAsda;
    }

    // Set the reduced LDA
    public void setReducedLda(int redLda) throws Exception {
        if (redLda < 0) {
            throw new Exception("LDA can't be negative");
        }
        this.redLda = redLda;
    }

    // Set the other runway
    public void setOtherRunway(DirectedRunway otherRunway) {
        if (otherRunway == null) {
            throw new NullPointerException("Runway can't be null");
        }
        this.otherRunway = otherRunway;
    }

    public void setId(int id) {
        this.id = id;
    }

    //--------------------------------------------------------------------------------------------------------------
    // Properties

    public StringProperty airportNameProperty() {
        return airportName;
    }

    public StringProperty runwayNameProperty() {
        return runwayName;
    }

    public IntegerProperty runwayNumProperty() {
        return new SimpleIntegerProperty(runwayNum);
    }

    public StringProperty runwayLetProperty() {
        return new SimpleStringProperty(runwayLet);
    }

    public IntegerProperty toraProperty() {
        return new SimpleIntegerProperty(tora);
    }

    public IntegerProperty todaProperty() {
        return new SimpleIntegerProperty(toda);
    }

    public IntegerProperty asdaProperty() {
        return new SimpleIntegerProperty(asda);
    }

    public IntegerProperty ldaProperty() {
        return new SimpleIntegerProperty(lda);
    }

    public IntegerProperty toraPropertyReduced() {
        return new SimpleIntegerProperty(redTora);
    }

    public IntegerProperty todaPropertyReduced() {
        return new SimpleIntegerProperty(redToda);
    }

    public IntegerProperty asdaPropertyReduced() {
        return new SimpleIntegerProperty(redAsda);
    }

    public IntegerProperty ldaPropertyReduced() {
        return new SimpleIntegerProperty(redLda);
    }

    public IntegerProperty displaceThreshProperty() {
        return new SimpleIntegerProperty(displaceThresh);
    }

    public IntegerProperty stopwayProperty() {
        return new SimpleIntegerProperty(stopway);
    }

    public IntegerProperty clearwayProperty() {
        return new SimpleIntegerProperty(clearway);
    }

    //--------------------------------------------------------------------------------------------------------------
    // Misc

    // Change the values of a runway if edited
    public void changeVals(DirectedRunway runway) {
        if (runway == null) {
            throw new NullPointerException("Runway can't be null");
        }
        this.airportName.set(runway.getAirportName());
        runwayName = new SimpleStringProperty(runway.getRunwayName());
        this.runwayNum = runway.getRunwayNum();
        this.runwayLet = runway.getRunwayLet();
        this.tora = runway.getTORA();
        this.toda = runway.getTODA();
        this.asda = runway.getASDA();
        this.lda = runway.getLDA();
        this.displaceThresh = tora - lda;
        this.stopway = asda - tora;
        this.clearway = toda - tora;
    }

}
