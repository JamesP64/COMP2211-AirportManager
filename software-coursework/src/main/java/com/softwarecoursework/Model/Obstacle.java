package com.softwarecoursework.Model;

// This class holds information about an obstacle
public class Obstacle 
{
    private String name; //Name of obstacle
    private int height; // Height of the obstacle
    private int leftThresholdDist, rightThresholdDist; // Distance from the left and right threshold
    private int slopeCalc; // The height multiplied by ratio
    private final int ratio = 50; // The slope ratio

    // Constructor for the obstacle class
    public Obstacle(String name, int height, int leftThresholdDist, int rightThresholdDist)
    {

      //Error Messages for invalid inputs for Runway
      if (height < 0) {
        throw new IllegalArgumentException("height is invalid as it is " + height + " and should be greater than 0");


      // Threshold distance can be negative so not an issue!
      /*
      } else if (leftThresholdDist < 0) {
        throw new IllegalArgumentException(
          "leftThresholdDist is invalid as it is "
              + leftThresholdDist
              + " and should be greater than 0");
      } else if (rightThresholdDist < 0) {
        throw new IllegalArgumentException(
          "rightThresholdDist is invalid as it is "
              + rightThresholdDist
              + " and should be greater than 0");
      */
      } else if (name == null || name.isEmpty()){
        throw new IllegalArgumentException("name is invalid as it is null or empty");
      }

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

}
