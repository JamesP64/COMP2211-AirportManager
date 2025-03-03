package com.softwarecoursework.Model;

// This class holds the information about a directed runway which makes up the two direction in a single physical runway
public class DirectedRunway 
{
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

    // Constructor for the directed runway class
    public DirectedRunway(int runwayNum, String runwayLet, int tora, int toda, int asda, int lda, int displaceThresh, int stopway, int clearway)
    {

      //Error Messages for invalid inputs for Runway
        if (runwayNum < 0 || runwayNum > 36) {
          throw new IllegalArgumentException("runwayNum is invalid " + runwayNum + " and must be between 0 and 36");
        } else if (runwayLet == null || runwayLet.isEmpty() || !runwayLet.matches("[LCR]")) {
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
        }else if (stopway <0){
          throw new IllegalArgumentException("stopway is negative");
        }else if (clearway <0){
          throw new IllegalArgumentException("clearway is negative");
        }

        // Just set the values for now
        this.runwayNum = runwayNum;
        this.runwayLet = runwayLet;
        this.tora = tora;
        this.toda = toda;
        this.asda = asda;
        this.lda = lda;
        this.displaceThresh = displaceThresh;
        this.stopway = stopway;
        this.clearway = clearway;

        // Set reduced values to default and change if needed
        redTora = tora;
        redToda = toda;
        redAsda = asda;
        redLda = lda;
    }

    // Get the runway number
    public int getRunwayNum() { return runwayNum; }
    
    // Get the runway letter
    public String getRunwayLet() { return runwayLet; }

    // Get the TORA
    public int getTORA() { return tora; }

    // Get the TODA
    public int getTODA() { return toda; }

    // Get the ASDA
    public int getASDA() { return asda; }

    // Get the LDA
    public int getLDA() { return lda; }

    // Get the displaced threshold
    public int getDisplacedThreshold() { return displaceThresh; }

    // Get the stopway
    public int getStopway() { return stopway; }

    // Get the clearway
    public int getClearway() { return clearway; }

    // Get the reduced TORA
    public int getReducedTora() { return redTora; }

    // Get the reduced TODA
    public int getReducedToda() { return redToda; }

    // Get the reduced ASDA
    public int getReducedAsda() { return redAsda; }

    // Get the reduced LDA
    public int getReducedLda() { return redLda; }

    // Set the reduced TORA
    public void setReducedTora(int redTora) {
      if (redTora < 0){throw new IllegalArgumentException("TORA can't be negative");
      }
      this.redTora = redTora;
    }

    // Set the reduced TODA
    public void setReducedToda(int redToda) {
      if (redToda < 0){
        throw new IllegalArgumentException("TODA can't be negative");
      }
      this.redToda = redToda;
    }

    // Set the reduced ASDA
    public void setReducedAsda(int redAsda ) {
      if (redAsda < 0){
        throw new IllegalArgumentException("ASDA can't be negative");
      }
      this.redAsda = redAsda;
    }

    // Set the reduced LDA
    public void setReducedLda(int redLda ) {
      if (redLda < 0){throw new IllegalArgumentException("LDA can't be negative");
      }
      this.redLda = redLda;
    }



}
