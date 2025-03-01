package com.softwarecoursework.Model;

// This class performs the calculations required in the runway re-declarations
public class RunwayCalculator 
{
    
    private final int blastProt = 300; // The blast protection, safety area behind aircraft to prevent engine blast affecting any obstacles behind it
    private final int resa = 240; // The runway end safety area, to reduce risk of damage to an aircraft undershooting or overrunning runway
    private final int stripEnd = 60; // Area between end of runway and end of runway strip


    // Calculate the reduced LDA for Landing Over an obstacle
    public Runway calcLandingOver(Runway runway, Obstacle obstacle) throws Exception {
        // Determine the safety margin by taking the max of slop calc, RESA and blast protection
        int safetyMargin = Math.max(obstacle.getSlopCalc(), Math.max(resa, blastProt));

        // New LDA with the obstacle taken account for
        int newLDA = runway.getLDA() - obstacle.getDistanceFromThreshold() - safetyMargin - stripEnd;

        if (newLDA < 0) {
          throw new Exception ("LDA can't be negative therefore not necessary to do runway calculation");
        }

        // Return new runway object to hold the details
        return new Runway(runway.getRunwayNum(), runway.getRunwayLet(), runway.getTORA(), runway.getTODA(), runway.getASDA(), newLDA, runway.getDisplacedThreshold(), runway.getStopway(), runway.getClearway());
    }

    // Calculate the reduced LDA for Landing Towards an obstacle
    public Runway calcLandingTowards(Runway runway, Obstacle obstacle) throws Exception {
        int newLDA = obstacle.getDistanceFromThreshold() - resa - stripEnd;

      if (newLDA < 0) {
        throw new Exception ("LDA can't be negative therefore not necessary to do runway calculation");
      }

        // Return new runway object to hold the details
        return new Runway(runway.getRunwayNum(), runway.getRunwayLet(), runway.getTORA(), runway.getTODA(), runway.getASDA(), newLDA, runway.getDisplacedThreshold(), runway.getStopway(), runway.getClearway());
    }

    // Calculate the reduced TORA, TODA and ASDA for Take-Off Towards the obstacle
    public Runway calcTakeOffTowards(Runway runway, Obstacle obstacle) throws Exception {
        // Calculate new values
        int newTora = obstacle.getDistanceFromThreshold() - obstacle.getSlopCalc() - stripEnd;
        int newToda = newTora;
        int newAsda = newTora;

      if (newTora < 0) {
        throw new Exception ("TORA can't be negative as runway must have a positive TORA");
      }

        // Return new runway object to hold the details
        return new Runway(runway.getRunwayNum(), runway.getRunwayLet(), newTora, newToda, newAsda, runway.getLDA(), runway.getDisplacedThreshold(), runway.getStopway(), runway.getClearway());
    }

    // Calculate thre reduced TORA, TODA and ASDA for Take-Off Away from the obstacle
    public Runway calcTakeOffAway(Runway runway, Obstacle obstacle) throws Exception {
        // Calculate new values
        int newTora = runway.getTORA() - blastProt - obstacle.getDistanceFromThreshold() - runway.getDisplacedThreshold();
        int newAsda = newTora + runway.getStopway();
        int newToda = newTora + runway.getClearway();

      if (newTora < 0) {
        throw new Exception ("TORA can't be negative as runway must have a positive TORA");
      }

        // Return new runway object to hold the details
        return new Runway(runway.getRunwayNum(), runway.getRunwayLet(), newTora, newToda, newAsda, runway.getLDA(), runway.getDisplacedThreshold(), runway.getStopway(), runway.getClearway());
    } 




}
