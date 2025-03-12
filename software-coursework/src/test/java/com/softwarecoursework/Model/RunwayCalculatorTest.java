package com.softwarecoursework.Model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RunwayCalculatorTest {

    @Test
    // runway calculator constructor
    void runwayCalcConst()  {
        System.out.println("\n----- runwayCalcConst test -----");

        System.out.println("Creating a runway list...");
        RunwayList runwayList = new RunwayList();
        System.out.println("Creating an obstacle list...");
        ObstacleList obstacleList = new ObstacleList();

        System.out.println("Creating a runway calculator...");
        RunwayCalculator runwayCalculator = new RunwayCalculator(runwayList, obstacleList);

        System.out.println("\n--- Validating calculator initialization ---");

        System.out.println("Checking if runway list is not null...");
        assertNotNull(runwayCalculator.getRunways(), "Runway list should not be null");
        System.out.println("Runway list is initialized");

        System.out.println("Checking if runway list is empty...");
        assertTrue(runwayCalculator.getRunways().isEmpty(), "Runway list should start empty");
        System.out.println("Runway list is empty");

        System.out.println("\nChecking if obstacle list is not null...");
        assertNotNull(runwayCalculator.getObstacles(), "Obstacle list should not be null");
        System.out.println("Obstacle list is initialized");

        System.out.println("Checking if obstacle list is empty...");
        assertTrue(runwayCalculator.getObstacles().isEmpty(), "Obstacle list should start empty");
        System.out.println("Obstacle list is empty");
    }

    @Test
    // Heathrow scenario one
    void scenarioOne()throws Exception {
        DirectedRunway leftRunway = new DirectedRunway(9,"L",3902,3902,3902,3595,306,0,0);
        DirectedRunway rightRunway = new DirectedRunway(27,"R",3884,3962,3884,3884,0,0,0);
        Runway runway = new Runway("09L/27R",leftRunway, rightRunway);
        Obstacle obstacle = new Obstacle("obstacle",12,-50,3646);

        RunwayList runwayList = new RunwayList();
        ObstacleList obstacleList = new ObstacleList();

        runwayList.addRunway(runway);
        obstacleList.addObstacle(obstacle);

        //recalculation of parameters
        RunwayCalculator runwayCalculator = new RunwayCalculator(runwayList,obstacleList);
        runwayCalculator.recalculateValues(runway,obstacle);

        //"09L" (take off away, landing over)
        assertEquals(3346,leftRunway.getReducedTora());
        assertEquals(3346,leftRunway.getReducedAsda());
        assertEquals(3346,leftRunway.getReducedToda());
        assertEquals(2985,leftRunway.getReducedLda());

        //"27R" (Take off towards, landing towards)
        assertEquals(2986, rightRunway.getReducedTora());
        assertEquals(2986, rightRunway.getReducedAsda());
        assertEquals(2986, rightRunway.getReducedToda());
        assertEquals(3346, rightRunway.getReducedLda());
    }
    @Test
    // heathrow scenario two
    void scenarioTwo() throws Exception{
        DirectedRunway runway09R = new DirectedRunway(9,"R",3660,3660,3660,3353,307,0,0);
        DirectedRunway runway27L = new DirectedRunway(27,"L",3660,3660,3660,3660,0,0,0);
        Runway runway = new Runway("09R/27L",runway09R, runway27L);
        Obstacle obstacle = new Obstacle("obstacle",25,2853,500);

        RunwayList runwayList = new RunwayList();
        ObstacleList obstacleList = new ObstacleList();

        runwayList.addRunway(runway);
        obstacleList.addObstacle(obstacle);

        //recalculation of parameters
        RunwayCalculator runwayCalculator = new RunwayCalculator(runwayList,obstacleList);
        runwayCalculator.recalculateValues(runway,obstacle);

        // "09R"(take off towards, landing towards)
        assertEquals(1850,runway09R.getReducedTora());
        assertEquals(1850,runway09R.getReducedAsda());
        assertEquals(1850,runway09R.getReducedToda());
        assertEquals(2553,runway09R.getReducedLda());

        //"27L"(take off away, landing over)
        assertEquals(2860,runway27L.getReducedTora());
        assertEquals(2860,runway27L.getReducedAsda());
        assertEquals(2860,runway27L.getReducedToda());
        assertEquals(1850,runway27L.getReducedLda());
    }

    @Test
    //heathrow scenario three
    void scenarioThree() throws Exception {
        DirectedRunway runway09R = new DirectedRunway(9,"R",3660,3660,3660,3353,307,0,0);
        DirectedRunway runway27L = new DirectedRunway(27,"L",3660,3660,3660,3660,0,0,0);
        Runway runway = new Runway("09R/27L",runway27L, runway09R);
        Obstacle obstacle = new Obstacle("obstacle",15,3203,150);

        RunwayList runwayList = new RunwayList();
        ObstacleList obstacleList = new ObstacleList();

        runwayList.addRunway(runway);
        obstacleList.addObstacle(obstacle);

        //recalculation of parameters
        RunwayCalculator runwayCalculator = new RunwayCalculator(runwayList,obstacleList);
        runwayCalculator.recalculateValues(runway,obstacle);

        // "09R"(take off away, landing over)
        assertEquals(2903,runway09R.getReducedTora());
        assertEquals(2903,runway09R.getReducedAsda());
        assertEquals(2903,runway09R.getReducedToda());
        assertEquals(2393,runway09R.getReducedLda());

        //"27L"(take off towards, landing towards)
        assertEquals(2393,runway27L.getReducedTora());
        assertEquals(2393,runway27L.getReducedAsda());
        assertEquals(2393,runway27L.getReducedToda());
        assertEquals(2903,runway27L.getReducedLda());
    }

    @Test
    //heathrow scenario four
    void scenarioFour() throws Exception {
        DirectedRunway runway09L = new DirectedRunway(9,"L",3902,3902,3902,3595,306,0,0);
        DirectedRunway runway27R = new DirectedRunway(27,"R",3884,3962,3884,3884,0,0,78);
        Runway runway = new Runway("09R/27L",runway09L, runway27R);
        Obstacle obstacle = new Obstacle("obstacle",20,3546,50);

        RunwayList runwayList = new RunwayList();
        ObstacleList obstacleList = new ObstacleList();

        runwayList.addRunway(runway);
        obstacleList.addObstacle(obstacle);

        //recalculation of parameters
        RunwayCalculator runwayCalculator = new RunwayCalculator(runwayList,obstacleList);
        runwayCalculator.recalculateValues(runway,obstacle);

        //"09L"(take off towards, landing towards)
        assertEquals(2792,runway09L.getReducedTora());
        assertEquals(2792,runway09L.getReducedAsda());
        assertEquals(2792,runway09L.getReducedToda());
        assertEquals(3246,runway09L.getReducedLda());

        //"27R"(take off Away, landing over)
        assertEquals(3534,runway27R.getReducedTora());
        assertEquals(3534,runway27R.getReducedAsda());
        assertEquals(3612,runway27R.getReducedToda());
        assertEquals(2774,runway27R.getReducedLda());
    }
}