package com.softwarecoursework.Model;

import java.io.IOException;

// This class holds information about an obstacle
public class Obstacle 
{
    private String name; //Name of obstacle
    private int height; // Height of the obstacle
    private int leftThresholdDist;
    private int rightThresholdDist; // Distance from the left and right threshold
    private int slopeCalc; // The height multiplied by ratio
    private final int ratio = 50; // The slope ratio

    // Constructor for the obstacle class
    public Obstacle(String name, int height, int leftThresholdDist, int rightThresholdDist)
        throws Exception {

      //Error Messages for invalid inputs for Runway
      if (height < 0) throw new IOException("Negative Height");
      else if (name == null || name.isEmpty()) throw new IOException("Empty Name or Null");
      

        this.name = name;
        this.height = height;
        this.leftThresholdDist = leftThresholdDist;
        this.rightThresholdDist = rightThresholdDist;
        slopeCalc = height * ratio;

    }

    // Get the name of the obstacle
    public String getName() { return name; }

    // Get the height
    public int getHeight() { return height; }

    // Get the distance from the left threshold
    public int getLeftThresholdDistance() { return leftThresholdDist; }

    // Get the distance from the right threshold
    public int getRightThresholdDistance() { return rightThresholdDist; }

    // Get the slope calculation
    public int getSlopCalc() { return slopeCalc; }

    // Change the values of an obstacle if edited
    public void changeVals(Obstacle obstacle) {
        this.name = obstacle.getName();
        this.height = obstacle.getHeight();
        this.leftThresholdDist = obstacle.getLeftThresholdDistance();
        this.rightThresholdDist = obstacle.getRightThresholdDistance();
        slopeCalc = height * ratio;
    }

}
