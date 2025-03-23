package com.softwarecoursework.Model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RunwayTest {

    @Test
        //runway constructor
    void runwayConstructor() throws Exception{
        System.out.println("-----Starting runWayConstructor test-----");

        DirectedRunway leftRunway = new DirectedRunway("test","9L",9,"L",1000,1200,1100,900,50,100,200);
        DirectedRunway rightRunway = new DirectedRunway("test","27R",27,"R",1200,1400,1300,1100,60,150,250);
        Runway runway = new Runway("Runway 09L/27R",leftRunway,rightRunway);
        System.out.println("Runway object created: " + runway);

        //get runway name
        System.out.println("\nExpected runway name: 09L/27R");
        assertEquals("Runway 09L/27R",runway.getName());
        System.out.println("Runway number verified: " + runway.getName());

        //retrieve left runway
        System.out.println("\nRetrieving the left runway...");
        DirectedRunway leftRunRetrieve = runway.getLeftRunway();

        System.out.println("Checking the left runway is correct");
        assertEquals(9,leftRunRetrieve.getRunwayNum());
        assertEquals("L",leftRunRetrieve.getRunwayLet());
        assertEquals(1000,leftRunRetrieve.getTORA());
        assertEquals(1200,leftRunRetrieve.getTODA());
        assertEquals(1100,leftRunRetrieve.getASDA());
        assertEquals(900,leftRunRetrieve.getLDA());
        assertEquals(50,leftRunRetrieve.getDisplacedThreshold());
        assertEquals(100,leftRunRetrieve.getStopway());
        assertEquals(200,leftRunRetrieve.getClearway());
        System.out.println("Left runway is correct");

        //retrieve right runway
        System.out.println("\nRetrieving the right runway...");
        DirectedRunway rightRunRetrieve = runway.getRightRunway();

        System.out.println("Checking the left runway is correct");
        assertEquals(27,rightRunRetrieve.getRunwayNum());
        assertEquals("R",rightRunRetrieve.getRunwayLet());
        assertEquals(1200,rightRunRetrieve.getTORA());
        assertEquals(1400,rightRunRetrieve.getTODA());
        assertEquals(1300,rightRunRetrieve.getASDA());
        assertEquals(1100,rightRunRetrieve.getLDA());
        assertEquals(60,rightRunRetrieve.getDisplacedThreshold());
        assertEquals(150,rightRunRetrieve.getStopway());
        assertEquals(250,rightRunRetrieve.getClearway());
        System.out.println("Left runway is correct");
    }
}