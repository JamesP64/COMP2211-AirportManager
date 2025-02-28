package com.softwarecoursework.Model;

public class Obstacle 
{

    // Height of the obstacle
    private int height;

    // Distance from the threshold
    private int distanceFromThresh;

    // The height multiplied by ratio
    private int slopeCalc;

    // The slope ratio
    private final int ratio = 50;

    // Constructor for the obstacle class
    public Obstacle(int height, int distanceFromThresh)
    {
      if (height < 0) {
        throw new IllegalArgumentException("height is invalid as it is " + height + " and should be greater than 0");
    } else if (distanceFromThresh < 0) {
      throw new IllegalArgumentException(
          "distanceFromThresh is invalid as it is "
              + distanceFromThresh
              + " and should be greater than 0");
      }

        this.height = height;
        this.distanceFromThresh = distanceFromThresh;
        slopeCalc = height * ratio;
    }

    // Get the height
    public int getHeight() { return height; }

    // Get the distance from threshold
    public int getDistanceFromThreshold() { return distanceFromThresh; }

    // Get the slope calculation
    public int getSlopCalc() { return slopeCalc; }

}
