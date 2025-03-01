package com.softwarecoursework;

import com.softwarecoursework.Model.Obstacle;
import com.softwarecoursework.Model.Runway;
import com.softwarecoursework.Model.RunwayCalculator;

public class Main 
{
    public static void main(String[] args) 
    {

        RunwayCalculator runwayCalculator = new RunwayCalculator();

        //Runway heathrow = new Runway(9, "L", 3902, 3902, 3902, 3595, 306, 0, 0);

        //Obstacle aircraft = new Obstacle(12, -50);

        //Runway recalcHeathrow = runwayCalculator.calcLandingOver(heathrow, aircraft);

        //System.out.println("New TORA is: " + recalcHeathrow.getTORA());
        //System.out.println("New ASDA is: " + recalcHeathrow.getASDA());
        //System.out.println("New TODA is: " + recalcHeathrow.getTODA());
        //System.out.println("New LDA is: " + recalcHeathrow.getLDA());

        Runway heathrow1 = new Runway(27, "R", 3884, 3962, 3884, 3884, 0, 0, 0);

        Obstacle aircraft1 = new Obstacle(25, 500);

        Runway recalcHeathrow1 = runwayCalculator.calcLandingOver(heathrow1, aircraft1);

        System.out.println("New TORA is: " + recalcHeathrow1.getTORA());
        System.out.println("New ASDA is: " + recalcHeathrow1.getASDA());
        System.out.println("New TODA is: " + recalcHeathrow1.getTODA());
        System.out.println("New LDA is: " + recalcHeathrow1.getLDA());

      Runway recalcHeathrow1 = null;
      try {
        recalcHeathrow1 = runwayCalculator.calcLandingOver(heathrow1, aircraft1);
      } catch (Exception e) {
        throw new RuntimeException(e);
      }

      System.out.println("New TORA is: " + recalcHeathrow1.getTORA());
            System.out.println("New ASDA is: " + recalcHeathrow1.getASDA());
            System.out.println("New TODA is: " + recalcHeathrow1.getTODA());
            System.out.println("New LDA is: " + recalcHeathrow1.getLDA());

  }
}