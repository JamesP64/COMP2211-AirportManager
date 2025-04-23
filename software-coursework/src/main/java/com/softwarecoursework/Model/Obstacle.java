package com.softwarecoursework.Model;

import java.io.IOException;

// This class holds information about an obstacle
public class Obstacle {

    private final int ratio = 50; // The slope ratio
    private String name; //Name of obstacle
    private int height; // Height of the obstacle
    private int leftThresholdDist;
    private int rightThresholdDist; // Distance from the left and right threshold
    private int centreLineDist;
    private int slopeCalc; // The height multiplied by ratio

    private Runway runway;

    // Constructor for the obstacle class
    public Obstacle(String name, int height, int leftThresholdDist, int rightThresholdDist, int centreLineDist, Runway runway) throws Exception {

        //Error Messages for invalid inputs for Runway
        if (name == null){
            throw new NullPointerException("Error: Obstacle is Null");
        }
        else if (name.isEmpty()) {
            throw new Exception("Error: Name is Empty");
        } else if (height <= 0) {
            throw new Exception("Error: Negative Height");
        }

        if (centreLineDist > 75 || centreLineDist < -75) {
            throw new IOException("Obstacle is not within 75m of centreline, therefore is not needed");
        }

        this.name = name;
        this.height = height;
        this.leftThresholdDist = leftThresholdDist;
        this.rightThresholdDist = rightThresholdDist;
        this.centreLineDist = centreLineDist;
        this.runway = runway;
        slopeCalc = height * ratio;

    }

    // Get the name of the obstacle
    public String getName() {
        return name;
    }

    // Get the height
    public int getHeight() {
        return height;
    }

    // Get the distance from the left threshold
    public int getLeftThresholdDistance() {
        return leftThresholdDist;
    }

    // Get the distance from the right threshold
    public int getRightThresholdDistance() {
        return rightThresholdDist;
    }

    // Get the distance from the centre line
    public int getCentreLineDistance() {
        return centreLineDist;
    }

    // Get the associated runway with the obstacle
    public Runway getRunway() { return runway; }

    // Get the slope calculation
    public int getSlopCalc() {
        return slopeCalc;
    }

    // Change the values of an obstacle if edited
    public void changeVals(Obstacle obstacle) {
        if (obstacle == null) {
            throw new NullPointerException("Obstacle is null");
        }
        this.name = obstacle.getName();
        this.height = obstacle.getHeight();
        this.leftThresholdDist = obstacle.getLeftThresholdDistance();
        this.rightThresholdDist = obstacle.getRightThresholdDistance();
        this.centreLineDist = obstacle.getCentreLineDistance();
        this.runway = obstacle.getRunway();
        slopeCalc = height * ratio;
    }

}
