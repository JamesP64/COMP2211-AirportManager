package com.softwarecoursework.Model;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

// Handles the calculation breakdown so the user can compare the results to the paper results
public class CalculationBreakdown 
{
    private StringProperty toraCalculation;
    private StringProperty todaCalculation;
    private StringProperty asdaCalculation;
    private StringProperty ldaCalculation;

    private int runwayNum;
    private String runwayName;
    private DirectedRunway runway;

    // Constructor for calculation breakdown class
    public CalculationBreakdown(RunwayCalculator calculator, DirectedRunway runway, Obstacle obstacle, int distFromThreshold, Boolean isTOALO)
    {
        toraCalculation = new SimpleStringProperty();
        todaCalculation = new SimpleStringProperty();
        asdaCalculation = new SimpleStringProperty();
        ldaCalculation = new SimpleStringProperty();

        runwayNum = runway.getRunwayNum();
        runwayName = runwayNum + runway.getRunwayLet();
        this.runway = runway;

        // Is it a TOALO calculation breakdown or TOTLT
        if (isTOALO)
        {
            // TORA calculation breakdown
            if (runway.getDisplacedThreshold() != 0)
            {
                toraCalculation.set("TORA = Original TORA - Blast Protection - Distance from Threshold - Displaced Threshold\n"
                              + "     = " + runway.getTORA() + " - " + calculator.getBlastProtection() + " - " + distFromThreshold + " - " + runway.getDisplacedThreshold() + "\n"
                              + "     = " + runway.getReducedTora());
            }
            else // Displaced threshold not included
            {
                toraCalculation.set("TORA = Original TORA - Blast Protection - Distance from Threshold\n"
                              + "     = " + runway.getTORA() + " - " + calculator.getBlastProtection() + " - " + distFromThreshold + "\n"
                              + "     = " + runway.getReducedTora());
            }
            

            // ASDA calculation breakdown
            if (runway.getStopway() != 0)
            {
                asdaCalculation.set("ASDA = (R) TORA + STOPWAY\n"
                              + "     = " + runway.getReducedTora() + " + " + runway.getStopway() + "\n"
                              + "     = " + runway.getReducedAsda());
            }
            else // Stopway not included
            {
                asdaCalculation.set("ASDA = (R) TORA\n"
                              + "     = " + runway.getReducedAsda());
            }
            
            // TODA calculation breakdown
            if (runway.getClearway() != 0) // Clearway included
            {
                todaCalculation.set("TODA = (R) TORA + CLEARWAY\n"
                              + "     = " + runway.getReducedTora() + " + " + runway.getClearway() + "\n"
                              + "     = " + runway.getReducedToda());
            }
            else // Clearway not included
            {
                todaCalculation.set("TODA = (R) TORA\n"
                              + "     = " + runway.getReducedToda());
            }
            
            // LDA calculation breakdown
            ldaCalculation.set("LDA = Original LDA - Distance From Threshold - Strip End - ALS\n"
                             + "    = " + runway.getLDA() + " - " + distFromThreshold + " - " + calculator.getStripEnd() + " - " + Math.max(obstacle.getSlopCalc(), calculator.getRESA()) + "\n"
                             + "    = " + runway.getReducedLda());
        }
        else // TOTLT breakdown
        {
            // TORA calculation breakdown
            if (runway.getDisplacedThreshold() != 0)
            {
                toraCalculation.set("TORA = Distance From Threshold + Displaced Threshold - TOCS - Strip End\n"
                              + "     = " + distFromThreshold + " + " + runway.getDisplacedThreshold() + " - " + Math.max(obstacle.getSlopCalc(), calculator.getRESA()) + " - " + calculator.getStripEnd() + "\n"
                              + "     = " + runway.getReducedTora());
            } 
            else // Displaced threshold not included
            {
                toraCalculation.set("TORA = Distance From Threshold - TOCS - Strip End\n"
                              + "     = " + distFromThreshold + " - " + Math.max(obstacle.getSlopCalc(), calculator.getRESA()) + " - " + calculator.getStripEnd() + "\n"
                              + "     = " + runway.getReducedTora());
            }
            
            // ASDA calculation breakdown
            asdaCalculation.set("ASDA = (R) TORA\n"
                              + "     = " + runway.getReducedAsda());

            // TODA calculation breakdown
            todaCalculation.set("TODA = (R) TORA\n"
                              + "     = " + runway.getReducedAsda());

            // LDA calculation breakdown
            ldaCalculation.set("LDA = Distance From Threshold - RESA - Strip End\n"
                             + "    = " + distFromThreshold + " - " + calculator.getRESA() + " - " + calculator.getStripEnd() + "\n"
                             + "    = " + runway.getReducedLda());
        }
    }

    // Get TORA Calculation
    public StringProperty getTORACalculation() { return toraCalculation; }

    // Get TODA Calculation
    public StringProperty getTODACalculation() { return todaCalculation; }

    // Get ASDA Calculation
    public StringProperty getASDACalculation() { return asdaCalculation; }

    // Get LDA Calculation
    public StringProperty getLDACalculation() { return ldaCalculation; }

    // Get runway number for breakdown
    public int getRunwayNum() { return runwayNum; }

    // Get runway name for breakdown
    public String getRunwayName() { return runwayName; }

  public DirectedRunway getRunway() {return runway;}
}
