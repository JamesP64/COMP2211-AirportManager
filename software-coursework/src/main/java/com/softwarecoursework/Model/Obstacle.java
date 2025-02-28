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
