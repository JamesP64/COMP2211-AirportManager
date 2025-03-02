package com.softwarecoursework.Model;

import javafx.beans.property.StringProperty;

// Handles the calculation breakdown so the user can compare the results to the paper results
public class CalculationBreakdown 
{
    private StringProperty toraCalculation;
    private StringProperty todaCalculation;
    private StringProperty asdaCalculation;
    private StringProperty ldaCalculation;

    // Constrcutor for calculation breakdown class
    public CalculationBreakdown(RunwayCalculator calculator, DirectedRunway runway, int distFromThreshold, Boolean isTOALO)
    {
        // Is it a TOALO calculation breakdown or TOTLT
        if (isTOALO)
        {
            toraCalculation.set("TORA = Original TORA - Blast Protection - Distance from Threshold - Displaced Threshold\n"
                              + "     = " + runway.getTORA() + " - " + calculator.getBlastProtection() + " - " + distFromThreshold + " - " + runway.getDisplacedThreshold() + "\n"
                              + "     = " + runway.getReducedTora());

        }
        else
        {

        }

    }

}
