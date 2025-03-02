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

    // Constructor for calculation breakdown class
    public CalculationBreakdown(RunwayCalculator calculator, DirectedRunway runway, Obstacle obstacle, int distFromThreshold, Boolean isTOALO)
    {
        toraCalculation = new SimpleStringProperty();
        todaCalculation = new SimpleStringProperty();
        asdaCalculation = new SimpleStringProperty();
        ldaCalculation = new SimpleStringProperty();

        // Is it a TOALO calculation breakdown or TOTLT
        if (isTOALO)
        {
            toraCalculation.set("TORA = Original TORA - Blast Protection - Distance from Threshold - Displaced Threshold\n"
                              + "     = " + runway.getTORA() + " - " + calculator.getBlastProtection() + " - " + distFromThreshold + " - " + runway.getDisplacedThreshold() + "\n"
                              + "     = " + runway.getReducedTora());

            // ASDA calculation breakdown
            if (runway.getStopway() != 0)
            {
                asdaCalculation.set("ASDA = (R) TORA + STOPWAY\n"
                              + "     = " + runway.getReducedTora() + " + " + runway.getStopway() + "\n"
                              + "     = " + runway.getReducedAsda());
            }
            else // Stopway not included
            {
                asdaCalculation.set("ASDA = (R) TORA + STOPWAY\n"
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
                todaCalculation.set("TODA = (R) TORA + CLEARWAY\n"
                              + "     = " + runway.getReducedToda());
            }
            

            ldaCalculation.set("LDA = Original LDA - Distance From Threshold - Strip End - Slope Calculation\n"
                             + "    = " + runway.getLDA() + " - " + distFromThreshold + " - " + calculator.getStripEnd() + " - " + obstacle.getSlopCalc() + "\n"
                             + "    = " + runway.getReducedLda());
        }
        else // TOTLT breakdown
        {
            toraCalculation.set("TORA = Distance From Threshold - Slope Calculation - Strip End\n"
                              + "     = " + distFromThreshold + " - " + obstacle.getSlopCalc() + " - " + calculator.getStripEnd() + "\n"
                              + "     = " + runway.getReducedTora());

            asdaCalculation.set("ASDA = (R) TORA\n"
                              + "     = " + runway.getReducedAsda());

            todaCalculation.set("TODA = (R) TORA\n"
                              + "     = " + runway.getReducedAsda());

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

}
