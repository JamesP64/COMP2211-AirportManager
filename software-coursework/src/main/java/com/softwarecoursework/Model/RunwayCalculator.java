package com.softwarecoursework.Model;

// This class performs the calculations required in the runway redeclarations
public class RunwayCalculator 
{
    
    private final int blastProt = 300; // The blast protection, safety area behind aircarft to prevent engine blast affecting any obstacles behind it
    private final int resa = 240; // The runway end safety area, to reduce risk of damage to an aircraft undershooting or overrunning runway
    private final int stripEnd = 60; // Area between end of runway and end of runway strip


    // Calculate the reduced LDA for Landing Over an obstacle
    public Runway calcLandingOver(Runway runway, Obstacle obstacle)
    {
        // Determine the safety margin by taking the max of slop calc, RESA and blast protection
        int safetyMargin = Math.max(obstacle.getSlopCalc(), Math.max(resa, blastProt));

        // New LDA with the obstacle taken account for
        int newLDA = runway.getLDA() - obstacle.getDistanceFromThreshold() - safetyMargin - stripEnd;

        // Return new runway object to hold the details
        return new Runway(runway.getRunwayNum(), runway.getRunwayLet(), runway.getTORA(), runway.getTODA(), runway.getASDA(), newLDA, runway.getDisplacedThreshold(), runway.getStopway(), runway.getClearway());
    }

    // Calculate the reduced LDA for Landing Towards an obstacle
    public Runway calcLandingTowards(Runway runway, Obstacle obstacle)
    {
        int newLDA = obstacle.getDistanceFromThreshold() - resa - stripEnd;

        // Return new runway object to hold the details
        return new Runway(runway.getRunwayNum(), runway.getRunwayLet(), runway.getTORA(), runway.getTODA(), runway.getASDA(), newLDA, runway.getDisplacedThreshold(), runway.getStopway(), runway.getClearway());
    }

    // Calculate the reduced TORA, TODA and ASDA for Take-Off Towards the obstacle
    public Runway calcTakeOffTowards(Runway runway, Obstacle obstacle)
    {
        // Calculate new values
        int newTora = obstacle.getDistanceFromThreshold() - obstacle.getSlopCalc() - stripEnd;
        int newToda = newTora;
        int newAsda = newTora;

        // Return new runway object to hold the details
        return new Runway(runway.getRunwayNum(), runway.getRunwayLet(), newTora, newToda, newAsda, runway.getLDA(), runway.getDisplacedThreshold(), runway.getStopway(), runway.getClearway());
    }

    // Calculate thre reduced TORA, TODA and ASDA for Take-Off Away from the obstacle
    public Runway calcTakeOffAway(Runway runway, Obstacle obstacle)
    {
        // Calculate new values
        int newTora = runway.getTORA() - blastProt - obstacle.getDistanceFromThreshold() - runway.getDisplacedThreshold();
        int newAsda = newTora + runway.getStopway();
        int newToda = newTora + runway.getClearway();

        // Return new runway object to hold the details
        return new Runway(runway.getRunwayNum(), runway.getRunwayLet(), newTora, newToda, newAsda, runway.getLDA(), runway.getDisplacedThreshold(), runway.getStopway(), runway.getClearway());
    } 




}
