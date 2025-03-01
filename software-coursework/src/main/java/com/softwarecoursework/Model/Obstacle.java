package com.softwarecoursework.Model;

// This class holds information about an obstacle
public class Obstacle 
{

    //Name of obstacle
    private String name;

    // Height of the obstacle
    private int height;

    // Distance from the threshold
    private int distanceFromThresh;

    // The height multiplied by ratio
    private int slopeCalc;

    // The slope ratio
    private final int ratio = 50;

    // Constructor for the obstacle class
    public Obstacle(String name, int height, int distanceFromThresh)
    {

      //Error Messages for invalid inputs for Runway
      if (height < 0) {
        throw new IllegalArgumentException("height is invalid as it is " + height + " and should be greater than 0");
      } else if (distanceFromThresh < 0) {
        throw new IllegalArgumentException(
          "distanceFromThresh is invalid as it is "
              + distanceFromThresh
              + " and should be greater than 0");
      } else if (name == null || name.isEmpty()){
        throw new IllegalArgumentException("name is invalid as it is null or empty");
      }

        this.name = name;
        this.height = height;
        this.distanceFromThresh = distanceFromThresh;
        slopeCalc = height * ratio;

    }

    // Get the name of the obstacle
    public String getName() { return name; }

    // Get the height
    public int getHeight() { return height; }

    // Get the distance from threshold
    public int getDistanceFromThreshold() { return distanceFromThresh; }

    // Get the slope calculation
    public int getSlopCalc() { return slopeCalc; }

}
