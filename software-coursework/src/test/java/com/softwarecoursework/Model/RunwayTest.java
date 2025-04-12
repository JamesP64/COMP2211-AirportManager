package com.softwarecoursework.Model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class RunwayTest {

    @Test
        //runway constructor
    void runwayConstructor() throws Exception{
        System.out.println("-----Starting runWayConstructor test-----");

        DirectedRunway leftRunway = new DirectedRunway("Heathrow", 9, "L", 3902, 3902, 3902, 3595);
        DirectedRunway rightRunway = new DirectedRunway("Heathrow", 27, "R", 3884, 3962,3884 , 3884);
        Runway runway = new Runway(leftRunway,rightRunway);
        System.out.println("Runway object created: " + runway);

        //retrieve left runway
        System.out.println("\nRetrieving the left runway...");
        DirectedRunway leftRunRetrieve = runway.getLeftRunway();

        System.out.println("Checking the left runway is correct");
        assertEquals(9,leftRunRetrieve.getRunwayNum());
        assertEquals("L",leftRunRetrieve.getRunwayLet());
        assertEquals(3902,leftRunRetrieve.getTORA());
        assertEquals(3902,leftRunRetrieve.getTODA());
        assertEquals(3902,leftRunRetrieve.getASDA());
        assertEquals(3595,leftRunRetrieve.getLDA());
        System.out.println("Left runway is correct");

        //retrieve right runway
        System.out.println("\nRetrieving the right runway...");
        DirectedRunway rightRunRetrieve = runway.getRightRunway();

        System.out.println("Checking the right runway is correct");
        assertEquals(27,rightRunRetrieve.getRunwayNum());
        assertEquals("R",rightRunRetrieve.getRunwayLet());
        assertEquals(3884,rightRunRetrieve.getTORA());
        assertEquals(3962,rightRunRetrieve.getTODA());
        assertEquals(3884,rightRunRetrieve.getASDA());
        assertEquals(3884,rightRunRetrieve.getLDA());
        System.out.println("Right runway is correct");
    }
}