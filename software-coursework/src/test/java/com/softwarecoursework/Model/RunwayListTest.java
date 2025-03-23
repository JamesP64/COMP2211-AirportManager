package com.softwarecoursework.Model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import java.util.ArrayList;
import java.util.List;
class RunwayListTest {

    @Test
        //add runways to the list
    void addRunway() throws Exception {
        System.out.println("\n----- addRunway test -----");

        System.out.println("Creating a multidirectional runway...");
        DirectedRunway leftRunway = new DirectedRunway("test","9L",9,"L",1000,1200,1100,900,50,100,200);
        DirectedRunway rightRunway = new DirectedRunway("test","27R",27,"R",1200,1400,1300,1100,60,150,250);

        System.out.println("Adding it to a runway list...");
        RunwayList runwayList = RunwayList.getInstance();
        Runway runway = new Runway("09L/27R",leftRunway,rightRunway);
        runwayList.addRunway(runway);

        System.out.println("\nTesting runway was added to the list");
        List<Runway> runways = runwayList.getRunways();
        assertNotNull(runways);
        System.out.println("Runway list is not null");

        System.out.println("\nTesting runway has the correct name, which shows both directions");
        System.out.println("Expected result: 09L/27R");
        assertEquals("09L/27R", runways.get(0).getName());
        System.out.println("Runway has the correct name: " + runways.get(0).getName());

        System.out.println("\nTesting runway has the correct left number");
        System.out.println("Expected result: 9");
        assertEquals(9,runways.get(0).getLeftRunway().getRunwayNum());
        System.out.println("Runway has the correct left number: " + runways.get(0).getLeftRunway().getRunwayNum());

        System.out.println("\nTesting runway has the correct right number");
        System.out.println("Expected result: 27");
        assertEquals(27,runways.get(0).getRightRunway().getRunwayNum());
        System.out.println("Runway has the correct right number: " + runways.get(0).getRightRunway().getRunwayNum());
    }

    @Test
        //getting the runway from the list
    void getRunway() throws Exception {
        System.out.println("\n----- getRunway test -----");

        System.out.println("Creating a multidirectional runway...");
        DirectedRunway leftRunway = new DirectedRunway("test","9L",9,"L",1000,1200,1100,900,50,100,200);
        DirectedRunway rightRunway = new DirectedRunway("test","27R",27,"R",1200,1400,1300,1100,60,150,250);

        System.out.println("Adding it to a runway list...");
        RunwayList runwayList = RunwayList.getInstance();
        Runway runway = new Runway("09L/27R",leftRunway,rightRunway);
        runwayList.addRunway(runway);

        System.out.println("\nUsing getRunway() to retrieve the runway");
        System.out.println("Checking runway is not null");
        Runway gotRunway = runwayList.getRunway("09L/27R");
        assertNotNull(gotRunway);
        System.out.println("Runway retrieved successfully");

        System.out.println("\nChecking retrieved runway is correct");
        assertEquals("09L/27R",gotRunway.getName());
        System.out.println("Runway retrieved successfully");
    }

    @Test
        // trying to get a nonexistent runway
    void getRunwayNonexistent() throws Exception {
        System.out.println("\n----- getRunwayNonexistent test -----");

        System.out.println("Creating a multidirectional runway...");
        DirectedRunway leftRunway = new DirectedRunway("test","9L",9,"L",1000,1200,1100,900,50,100,200);
        DirectedRunway rightRunway = new DirectedRunway("test","27R",27,"R",1200,1400,1300,1100,60,150,250);
        RunwayList runwayList = RunwayList.getInstance();
        Runway runway = new Runway("09L/27R",leftRunway,rightRunway);
        runwayList.addRunway(runway);

        System.out.println("\nUsing getRunway() to retrieve a runway that is not on the list");
        System.out.println("Checking retrieved runway is null");
        Runway gotRunway = runwayList.getRunway("08L,24R");
        assertNull(gotRunway);
        System.out.println("Retrieved runway is null");
    }

    @Test
        //trying to get a runway in an empty runway list
    void getEmptyRunwayList(){
        System.out.println("\n----- getEmptyRunwayList test -----");
        RunwayList runwayList = RunwayList.getInstance();

        System.out.println("\nUsing getRunway() to retrieve a runway from an empty list");
        System.out.println("Checking retrieved runway is null");
        Runway gotRunway = runwayList.getRunway("09L/27R");
        assertNull(gotRunway);
        System.out.println("Retrieved runway is null");
    }
}