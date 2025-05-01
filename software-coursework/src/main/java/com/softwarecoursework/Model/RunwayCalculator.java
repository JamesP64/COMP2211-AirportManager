package com.softwarecoursework.Model;

import java.util.Observable;

// This class performs the calculations required in the runway re-declarations
public class RunwayCalculator extends Observable {

    private final int blastProt = 300; // The blast protection, safety area behind aircraft to prevent engine blast affecting any obstacles behind it
    private final int resa = 240; // The runway end safety area, to reduce risk of damage to an aircraft undershooting or overrunning runway
    private final int stripEnd = 60; // Area between end of runway and end of runway strip

    private final RunwayList runways;
    private final ObstacleList obstacles;
    private static RunwayCalculator instance;

    private CalculationBreakdown breakdownTowards, breakdownAway; // Handles the calculation breakdown for the two set of values for each direction of runway

    public RunwayCalculator(RunwayList runways, ObstacleList obstacles) {
        this.runways = runways;
        this.obstacles = obstacles;
    }

    public static RunwayCalculator getInstance() {
        if (instance == null) {
            instance = new RunwayCalculator(RunwayList.getInstance(), ObstacleList.getInstance());
        }
        return instance;
    }

    // Gets the list of runways
    public RunwayList getRunways() {
        return runways;
    }

    public ObstacleList getObstacles() {
        return obstacles;
    }

    public void resetValues(Runway runway) {
        try {
            runway.getLeftRunway().setReducedLda(runway.getLeftRunway().getLDA());
            runway.getLeftRunway().setReducedAsda(runway.getLeftRunway().getASDA());
            runway.getLeftRunway().setReducedToda(runway.getLeftRunway().getTODA());
            runway.getLeftRunway().setReducedTora(runway.getLeftRunway().getTORA());

            runway.getRightRunway().setReducedLda(runway.getRightRunway().getLDA());
            runway.getRightRunway().setReducedAsda(runway.getRightRunway().getASDA());
            runway.getRightRunway().setReducedToda(runway.getRightRunway().getTODA());
            runway.getRightRunway().setReducedTora(runway.getRightRunway().getTORA());
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    // Upon re-declaration, recalculate TODA, TORA, ASDA and LDA in both direction of the runway
    public void recalculateValues(Runway runway, Obstacle obstacle) {
        // Determine which situation we're in by threshold distances
        if (obstacle.getLeftThresholdDistance() > obstacle.getRightThresholdDistance()) {
            // Calculate TOALO and TOTLT for right and left runway respectively
            try {
                calcTOALO(runway.getRightRunway(), obstacle.getRightThresholdDistance(), obstacle);
                calcTOTLT(runway.getLeftRunway(), obstacle.getLeftThresholdDistance(), obstacle);
            } catch (Exception e) {
                System.err.println("1 " + e.getMessage() +
                        "\n Obstacle closer to " + runway.getRightRunway().getRunwayNum() + runway.getRightRunway().getRunwayLet() + " Threshold");
            }
            // Instantiate calculation breakdowns
            breakdownTowards = new CalculationBreakdown(this, runway.getLeftRunway(), obstacle,
                    obstacle.getLeftThresholdDistance(), false);
            breakdownAway = new CalculationBreakdown(this, runway.getRightRunway(), obstacle,
                    obstacle.getRightThresholdDistance(), true);

        } else {
            // Calculate TOALO and TOTLT for left and right runway respectively
            try {
                calcTOALO(runway.getLeftRunway(), obstacle.getLeftThresholdDistance(), obstacle);
                calcTOTLT(runway.getRightRunway(), obstacle.getRightThresholdDistance(), obstacle);
            } catch (Exception e) {
                System.err.println("2 " + e.getMessage() +
                        "\n Obstacle closer to " + runway.getLeftRunway().getRunwayNum() + runway.getLeftRunway().getRunwayLet() + " Threshold");
            }
            // Instantiate calculation breakdowns
            breakdownTowards = new CalculationBreakdown(this, runway.getRightRunway(), obstacle,
                    obstacle.getRightThresholdDistance(), false);
            breakdownAway = new CalculationBreakdown(this, runway.getLeftRunway(), obstacle,
                    obstacle.getLeftThresholdDistance(), true);

        }
    }

    public void printComparison(Runway runway, Obstacle obstacle) {
        recalculateValues(runway, obstacle);
        setChanged();

        notifyObservers(
                breakdownAway.getRunwayName() + "\n" +
                        "Parameters\t\tTORA\t\tTODA\t\tLDA\t\tASDA\n" +
                        "Original:\t\t\t" + breakdownAway.getRunway().getTORA() + "\t\t" + breakdownAway.getRunway().getTODA() + "\t\t" + breakdownAway.getRunway().getLDA() + "\t" + breakdownAway.getRunway().getASDA() + "\n" +
                        "Recalculated:\t" + breakdownAway.getRunway().getReducedTora() + "\t\t" + breakdownAway.getRunway().getReducedToda() + "\t\t" + breakdownAway.getRunway().getReducedLda() + "\t" + breakdownAway.getRunway().getReducedAsda() + "\n\n" +

                        breakdownTowards.getRunwayName() + "\n" +
                        "Parameters\t\tTORA\t\tTODA\t\tLDA\t\tASDA\n" +
                        "Original:\t\t\t" + breakdownTowards.getRunway().getTORA() + "\t\t" + breakdownTowards.getRunway().getTODA() + "\t\t" + breakdownTowards.getRunway().getLDA() + "\t" + breakdownTowards.getRunway().getASDA() + "\n" +
                        "Recalculated:\t" + breakdownTowards.getRunway().getReducedTora() + "\t\t" + breakdownTowards.getRunway().getReducedToda() + "\t\t" + breakdownTowards.getRunway().getReducedLda() + "\t" + breakdownTowards.getRunway().getReducedAsda()
        );
    }

    //Method to form the output message to be passed to view
    public void printBreakdown(Runway runway, Obstacle obstacle) {
        recalculateValues(runway, obstacle);
        setChanged();

        // Display the smaller number runway first
        if (breakdownAway.getRunwayNum() < breakdownTowards.getRunwayNum()) {
            notifyObservers(breakdownAway.getRunwayName() + " (Take Off Away, Landing Over)\n"
                    + breakdownAway.getTORACalculation().get() + "\n" + breakdownAway.getASDACalculation()
                    .get() + "\n" + breakdownAway.getTODACalculation().get() + "\n"
                    + breakdownAway.getLDACalculation().get() + "\n\n" + breakdownTowards.getRunwayName()
                    + " Take Off Towards, Landing Towards)\n" + breakdownTowards.getTORACalculation().get()
                    + "\n" + breakdownTowards.getASDACalculation().get() + "\n"
                    + breakdownTowards.getTODACalculation().get() + "\n"
                    + breakdownTowards.getLDACalculation().get());
        } else {
            notifyObservers(

                    breakdownTowards.getRunwayName() + " Take Off Towards, Landing Towards)\n"
                            + breakdownTowards.getTORACalculation().get() + "\n"
                            + breakdownTowards.getASDACalculation().get() + "\n"
                            + breakdownTowards.getTODACalculation().get() + "\n"
                            + breakdownTowards.getLDACalculation().get() + "\n\n" + breakdownAway.getRunwayName()
                            + " (Take Off Away, Landing Over)\n" + breakdownAway.getTORACalculation().get() + "\n"
                            + breakdownAway.getASDACalculation().get() + "\n" + breakdownAway.getTODACalculation()
                            .get() + "\n" + breakdownAway.getLDACalculation().get());
        }
    }

    // Calculates reduced values for Take-Off Away and Landing Over for a directed runway
    public void calcTOALO(DirectedRunway runway, int distFromThreshold, Obstacle obstacle)
            throws Exception {

        calcTakeOffAway(runway, distFromThreshold, obstacle);
        calcLandingOver(runway, distFromThreshold, obstacle);

        runway.setIsTOTLT(false);
    }

    // Calculates reduced values for Take-Off Towards and Landing Towards
    public void calcTOTLT(DirectedRunway runway, int distFromThreshold, Obstacle obstacle)
            throws Exception {

        calcTakeOffTowards(runway, distFromThreshold, obstacle);
        calcLandingTowards(runway, distFromThreshold, obstacle);

        runway.setIsTOTLT(true);
    }


    // Calculate the reduced LDA for Landing Over an obstacle
    public void calcLandingOver(DirectedRunway runway, int distFromThreshold, Obstacle obstacle)
            throws Exception {
        // Determine the safety margin by taking the max of (50 * height) and the RESA
        int als = Math.max(obstacle.getSlopCalc(), resa);

        // New LDA with the obstacle taken account for
        int newLDA = runway.getLDA() - distFromThreshold - stripEnd - als;

        // Set the reduced LDA in the directed runway
        try {
            runway.setReducedLda(newLDA);
        } catch (Exception e) {
            throw new Exception("ERROR: " + e.getMessage() +
                    "\n Runway: " + runway.getRunwayNum() + runway.getRunwayLet() +
                    "\n Landing Over");
        }

        // Return new runway object to hold the details
        //return new DirectedRunway(runway.getRunwayNum(), runway.getRunwayLet(), runway.getTORA(), runway.getTODA(), runway.getASDA(), newLDA, runway.getDisplacedThreshold(), runway.getStopway(), runway.getClearway());
    }

    // Calculate the reduced LDA for Landing Towards an obstacle
    public void calcLandingTowards(DirectedRunway runway, int distFromThreshold, Obstacle obstacle)
            throws Exception {
        int newLDA = distFromThreshold - resa - stripEnd;

        // Set the reduced LDA in the directed runway
        try {
            runway.setReducedLda(newLDA);
        } catch (Exception e) {
            throw new Exception("ERROR: " + e.getMessage() +
                    "\n Runway: " + runway.getRunwayNum() + runway.getRunwayLet() +
                    "\n Landing Towards");
        }

        // Return new runway object to hold the details
        //return new DirectedRunway(runway.getRunwayNum(), runway.getRunwayLet(), runway.getTORA(), runway.getTODA(), runway.getASDA(), newLDA, runway.getDisplacedThreshold(), runway.getStopway(), runway.getClearway());
    }

    // Calculate the reduced TORA, TODA and ASDA for Take-Off Towards the obstacle
    public void calcTakeOffTowards(DirectedRunway runway, int distFromThreshold, Obstacle obstacle)
            throws Exception {
        // Calculate new values
        int newTora =
                distFromThreshold + runway.getDisplacedThreshold() - obstacle.getSlopCalc() - stripEnd;
        int newToda = newTora;
        int newAsda = newTora;

        // Set the reduced TORA, TODA and ASDA in the directed runway
        try {
            runway.setReducedTora(newTora);
            runway.setReducedToda(newToda);
            runway.setReducedAsda(newAsda);
        } catch (Exception e) {
            throw new Exception("ERROR: " + e.getMessage() +
                    "\n Runway: " + runway.getRunwayNum() + runway.getRunwayLet() +
                    "\n TakeOff Towards");
        }


        // Return new runway object to hold the details
        //return new DirectedRunway(runway.getRunwayNum(), runway.getRunwayLet(), newTora, newToda, newAsda, runway.getLDA(), runway.getDisplacedThreshold(), runway.getStopway(), runway.getClearway());
    }

    // Calculate the reduced TORA, TODA and ASDA for Take-Off Away from the obstacle
    public void calcTakeOffAway(DirectedRunway runway, int distFromThreshold, Obstacle obstacle)
            throws Exception {
        // Calculate new values
        int newTora = runway.getTORA() - blastProt - distFromThreshold - runway.getDisplacedThreshold();
        int newAsda = newTora + runway.getStopway();
        int newToda = newTora + runway.getClearway();

        // Set the reduced TORA, TODA and ASDA in the directed runway
        try {
            runway.setReducedTora(newTora);
            runway.setReducedToda(newToda);
            runway.setReducedAsda(newAsda);
        } catch (Exception e) {
            throw new Exception("ERROR: " + e.getMessage() +
                    "\n Runway: " + runway.getRunwayNum() + runway.getRunwayLet() +
                    "\n TakeOff Away");
        }
        // Return new runway object to hold the details
        //return new DirectedRunway(runway.getRunwayNum(), runway.getRunwayLet(), newTora, newToda, newAsda, runway.getLDA(), runway.getDisplacedThreshold(), runway.getStopway(), runway.getClearway());
    }

    // Get the blast protection
    public int getBlastProtection() {
        return blastProt;
    }

    // Get the RESA
    public int getRESA() {
        return resa;
    }

    // Get the strip end
    public int getStripEnd() {
        return stripEnd;
    }

    // Get the towards breakdown calculation
    public CalculationBreakdown getTowardsBreakdown() {
        return breakdownTowards;
    }

    // Get the away breakdown calculation
    public CalculationBreakdown getAwayBreakdown() {
        return breakdownAway;
    }


}
