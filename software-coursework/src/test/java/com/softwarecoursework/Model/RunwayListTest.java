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
        DirectedRunway leftRunway = new DirectedRunway("test", 9, "L", 1000, 1200, 1100, 900, 50, 100, 200);
        DirectedRunway rightRunway = new DirectedRunway("test", 27, "R", 1200, 1400, 1300, 1100, 60, 150, 250);

        System.out.println("Adding it to a runway list...");
        RunwayList runwayList = new RunwayList(new ArrayList<>());
        Runway runway = new Runway(leftRunway, rightRunway);
        runwayList.addRunway(runway);

        System.out.println("\nTesting runway was added to the list");
        List<Runway> runways = runwayList.getRunways();
        assertNotNull(runways);
        System.out.println("Runway list is not null");

        System.out.println("Testing that runway list contains correct runway");
        assertTrue(runways.contains(runway));
        System.out.println("Runway list contains correct runway");

        System.out.println("Testing that runway list prevents duplicate runway names being added");
        DirectedRunway lr = new DirectedRunway("test", 9, "L", 1, 1200, 1100, 900, 50, 100, 200);
        DirectedRunway rr = new DirectedRunway("test", 27, "R", 1, 1200, 1100, 900, 50, 100, 200);
        Runway r = new Runway(lr, rr);
        Exception exception = assertThrows(Exception.class, () -> {
            runwayList.addRunway(r);
        });
        System.out.println("Exception caught: " + exception.getMessage());
    }

    @Test
    void testGetRunway() throws Exception {
        System.out.println("\n----- getRunway Tests -----");

        RunwayList runwayList = new RunwayList(new ArrayList<>());
        runwayList.clear();

        // --- Setup: Add a known runway ---
        System.out.println("\n--- Setting up known runway for further tests ---");
        DirectedRunway leftRunway = new DirectedRunway("test", 9, "L", 1000, 1200, 1100, 900, 50, 100, 200);
        DirectedRunway rightRunway = new DirectedRunway("test", 27, "R", 1200, 1400, 1300, 1100, 60, 150, 250);
        Runway runway = new Runway(leftRunway, rightRunway);

        // --- Scenario 1: Empty runway list ---
        System.out.println("\n--- Scenario 1: Retrieving from empty list ---");
        Runway gotRunwayEmpty = runwayList.getRunway(runway.getName());
        assertNull(gotRunwayEmpty);
        System.out.println("Null Caught: " + gotRunwayEmpty);

        // --- Scenario 2: Existing runway ---
        System.out.println("\n--- Scenario 2: Retrieving existing runway ---");
        runwayList.addRunway(runway);
        Runway gotRunway = runwayList.getRunway(runway.getName());
        assertNotNull(gotRunway);
        assertEquals(runway.getName(), gotRunway.getName());
        System.out.println("Retrieved correct runway");

        // --- Scenario 3: Non-existent runway ---
        System.out.println("\n--- Scenario 3: Retrieving non-existent runway ---");
        Runway gotRunwayNonexistent = runwayList.getRunway("08L,24R");
        assertNull(gotRunwayNonexistent);
        System.out.println("Non-existent runway returned null as expected");
    }

    @Test
    void testRemoveRunway() throws Exception {
        System.out.println("\n----- removeRunway Tests -----");

        RunwayList runwayList = new RunwayList(new ArrayList<>());
        runwayList.clear();

        System.out.println("Setting up tests and populating runway list...");
        DirectedRunway leftRunway = new DirectedRunway("test", 9, "L", 1000, 1200, 1100, 900, 50, 100, 200);
        DirectedRunway rightRunway = new DirectedRunway("test", 27, "R", 1200, 1400, 1300, 1100, 60, 150, 250);
        Runway runway = new Runway(leftRunway, rightRunway);
        runwayList.addRunway(runway);

        System.out.println("Removing runway with directed runway");
        runwayList.removeRunwaywithDirected(leftRunway);
        assertEquals(0, runwayList.getRunways().size());
        System.out.println("Succesfully removed runway");

        System.out.println("Removing runway with empty list");
        Exception exception = assertThrows(Exception.class, () -> {
            runwayList.removeRunwaywithDirected(leftRunway);
        });
        System.out.println("Exception caught: " + exception.getMessage());

        System.out.println("Testing with a null runway");
        DirectedRunway nullRunway = null;
        Exception exception1 = assertThrows(Exception.class, () -> {runwayList.removeRunwaywithDirected(nullRunway);});
        System.out.println("Exception caught: " + exception1.getMessage());
    }
}