package com.softwarecoursework.Model;

// This class holds the information for a given runway so that it can be used in calculations
public class Runway 
{
    // Named with a number from 01 to 36 based on degree of heading direction from north as well as L, C or R if there are parellel runways
    private String runwayDes;

    // The length of runway available for take-off
    private int tora;

    // The length of runway plus any clearway, total distance aircraft can safely use for take-off and initial ascent
    private int toda;

    // The length of runway plus any stopway, total distance in case of aborted take-off
    private int asda;

    // The length of runway available for landing
    private int lda;

    // Threshold on point of runway, displaced portion can be used for take-off but not landing
    private int displaceThresh;

    // Constructor for the runway class
    public Runway(int runwayNum, String runwayLet, int tora, int toda, int asda, int lda, int displaceThresh)
    {
        if (runwayNum < 0 || runwayNum > 36) {
      throw new IllegalArgumentException("runwayNum is invalid " + runwayNum + " and must be between 0 and 36");
        } else if (!runwayLet.equals("L") && !runwayLet.equals("C") && !runwayLet.equals("R")) {
          throw new IllegalArgumentException("runwayLet is invalid as it is " + runwayLet + " and can only be either R, L or C");
        } else if (tora <0){
          throw new IllegalArgumentException("tora is negative");
        } else if (toda <0){
          throw new IllegalArgumentException("toda is negative");
        } else if (asda <0){
          throw new IllegalArgumentException("asda is negative");
        }else if (lda <0){
          throw new IllegalArgumentException("lda is negative");
        }else if (displaceThresh <0){
          throw new IllegalArgumentException("displaceThresh is negative");
        }
        runwayDes = String.valueOf(runwayNum) + runwayLet; // Create runway designator

        // Just set the values for now
        this.tora = tora;
        this.toda = toda;
        this.asda = asda;
        this.lda = lda;
    }

    // Get the runway designator
    public String getRunwayDesignator() { return runwayDes; }

    // Get the TORA
    public int getTORA() { return tora; }

    // Get the TODA
    public int getTODA() { return toda; }

    // Get the ASDA
    public int getASDA() { return asda; }

    // Get the LDA
    public int getLDA() { return lda; }
    
}
