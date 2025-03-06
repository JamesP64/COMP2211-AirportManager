package com.softwarecoursework.Model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import java.util.ArrayList;
import java.util.List;
class RunwayListTest {

    @Test
    //add runways to the list
    void addRunway() throws Exception {
        DirectedRunway leftRunway = new DirectedRunway(9,"L",1000,1200,1100,900,50,100,200);
        DirectedRunway rightRunway = new DirectedRunway(27,"R",1200,1400,1300,1100,60,150,250);
        RunwayList runwayList = new RunwayList();
        Runway runway = new Runway("09L/27R",leftRunway,rightRunway);

        runwayList.addRunway(runway);

        List<Runway> runways = runwayList.getRunways();
        assertNotNull(runways);
        assertEquals(1,runways.size());
        assertEquals("09L/27R", runways.get(0).getName());
        assertEquals(9,runways.get(0).getLeftRunway().getRunwayNum());
        assertEquals(27,runways.get(0).getRightRunway().getRunwayNum());
    }

    @Test
    //getting the runway from the list
    void getRunway() throws Exception {
        DirectedRunway leftRunway = new DirectedRunway(9,"L",1000,1200,1100,900,50,100,200);
        DirectedRunway rightRunway = new DirectedRunway(27,"R",1200,1400,1300,1100,60,150,250);
        RunwayList runwayList = new RunwayList();
        Runway runway = new Runway("09L/27R",leftRunway,rightRunway);

        runwayList.addRunway(runway);

        Runway gotRunway = runwayList.getRunway("09L/27R");
        assertNotNull(gotRunway);
        assertEquals("09L/27R",gotRunway.getName());
    }

    @Test
    // trying to get a nonexistent runway
    void getRunwayNonexistent() throws Exception {
        DirectedRunway leftRunway = new DirectedRunway(9,"L",1000,1200,1100,900,50,100,200);
        DirectedRunway rightRunway = new DirectedRunway(27,"R",1200,1400,1300,1100,60,150,250);
        RunwayList runwayList = new RunwayList();
        Runway runway = new Runway("09L/27R",leftRunway,rightRunway);

        runwayList.addRunway(runway);

        Runway gotRunway = runwayList.getRunway("08L,24R");
        assertNull(gotRunway);
    }

    @Test
    //trying to get a runway in an empty runway list
    void getEmptyRunwayList(){
        RunwayList runwayList = new RunwayList();

        Runway gotRunway = runwayList.getRunway("09L/27R");
        assertNull(gotRunway);
    }
}