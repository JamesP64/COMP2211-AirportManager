package com.softwarecoursework.Model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RunwayTest {

    @Test
    //runway constructor
    void runWayConstructor() throws Exception{
        DirectedRunway leftRunway = new DirectedRunway(9,"L",1000,1200,1100,900,50,100,200);
        DirectedRunway rightRunway = new DirectedRunway(27,"R",1200,1400,1300,1100,60,150,250);

        Runway runway = new Runway("Runway 09L/27R",leftRunway,rightRunway);
        //get runway name
        assertEquals("Runway 09L/27R",runway.getName());

        //retrieve left runway
        DirectedRunway leftRunRetrieve = runway.getLeftRunway();

        assertEquals(9,leftRunRetrieve.getRunwayNum());
        assertEquals("L",leftRunRetrieve.getRunwayLet());
        assertEquals(1000,leftRunRetrieve.getTORA());
        assertEquals(1200,leftRunRetrieve.getTODA());
        assertEquals(1100,leftRunRetrieve.getASDA());
        assertEquals(900,leftRunRetrieve.getLDA());
        assertEquals(50,leftRunRetrieve.getDisplacedThreshold());
        assertEquals(100,leftRunRetrieve.getStopway());
        assertEquals(200,leftRunRetrieve.getClearway());

        //retrieve right runway
        DirectedRunway rightRunRetrieve = runway.getRightRunway();

        assertEquals(27,rightRunRetrieve.getRunwayNum());
        assertEquals("R",rightRunRetrieve.getRunwayLet());
        assertEquals(1200,rightRunRetrieve.getTORA());
        assertEquals(1400,rightRunRetrieve.getTODA());
        assertEquals(1300,rightRunRetrieve.getASDA());
        assertEquals(1100,rightRunRetrieve.getLDA());
        assertEquals(60,rightRunRetrieve.getDisplacedThreshold());
        assertEquals(150,rightRunRetrieve.getStopway());
        assertEquals(250,rightRunRetrieve.getClearway());




    }
}