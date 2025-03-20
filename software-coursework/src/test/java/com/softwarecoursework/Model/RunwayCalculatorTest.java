package com.softwarecoursework.Model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class RunwayCalculatorTest {

    @Test
        // runway calculator constructor
    void runwayCalcConst()  {
        System.out.println("\n----- runwayCalcConst test -----");

        System.out.println("Creating a runway list...");
        RunwayList runwayList = RunwayList.getInstance();
        System.out.println("Creating an obstacle list...");
        ObstacleList obstacleList = ObstacleList.getInstance();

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
        System.out.println("\n----- Testing first working scenario ------");
        System.out.println("Creating runways...");
        DirectedRunway leftRunway = new DirectedRunway("test","9L",9,"L",3902,3902,3902,3595,306,0,0);
        DirectedRunway rightRunway = new DirectedRunway("test","27R",27,"R",3884,3962,3884,3884,0,0,0);
        Runway runway = new Runway("09L/27R",leftRunway, rightRunway);

        System.out.println("Creating an obstacle");
        Obstacle obstacle = new Obstacle("obstacle",12,-50,3646);

        RunwayList runwayList = RunwayList.getInstance();
        ObstacleList obstacleList = ObstacleList.getInstance();

        runwayList.addRunway(runway);
        obstacleList.addObstacle(obstacle);

        //recalculation of parameters
        System.out.println("\nAdding obstacle to runway...");
        System.out.println("Recalculating values...");
        RunwayCalculator runwayCalculator = new RunwayCalculator(runwayList,obstacleList);
        runwayCalculator.recalculateValues(runway,obstacle);

        //"09L" (take off away, landing over)
        System.out.println("\nTesting take off away, landing over");
        System.out.println("Expected results:");
        System.out.println("TORA: 3346m");
        System.out.println("ASDA: 3346m");
        System.out.println("TODA: 3346m");
        System.out.println("LDA: 2985m");
        assertEquals(3346,leftRunway.getReducedTora());
        assertEquals(3346,leftRunway.getReducedAsda());
        assertEquals(3346,leftRunway.getReducedToda());
        assertEquals(2985,leftRunway.getReducedLda());
        System.out.println("Values were recalculated correctly");


        //"27R" (Take off towards, landing towards)
        System.out.println("\nTesting take off towards, landing towards");
        System.out.println("Expected results:");
        System.out.println("TORA: 2986m");
        System.out.println("ASDA: 2986m");
        System.out.println("TODA: 2986m");
        System.out.println("LDA: 3346m");
        assertEquals(2986, rightRunway.getReducedTora());
        assertEquals(2986, rightRunway.getReducedAsda());
        assertEquals(2986, rightRunway.getReducedToda());
        assertEquals(3346, rightRunway.getReducedLda());
        System.out.println("Values were recalculated correctly");
    }
    @Test
        // heathrow scenario two
    void scenarioTwo() throws Exception{
        System.out.println("\n----- Testing second working scenario ------");
        System.out.println("Creating runways...");
        DirectedRunway runway09R = new DirectedRunway("test","9R",9,"R",3660,3660,3660,3353,307,0,0);
        DirectedRunway runway27L = new DirectedRunway("test","27L",27,"L",3660,3660,3660,3660,0,0,0);
        Runway runway = new Runway("09R/27L",runway09R, runway27L);

        System.out.println("Creating an obstacle");
        Obstacle obstacle = new Obstacle("obstacle",25,2853,500);

        RunwayList runwayList = RunwayList.getInstance();
        ObstacleList obstacleList = ObstacleList.getInstance();

        runwayList.addRunway(runway);
        obstacleList.addObstacle(obstacle);

        //recalculation of parameters
        System.out.println("\nAdding obstacle to runway...");
        System.out.println("Recalculating values...");
        RunwayCalculator runwayCalculator = new RunwayCalculator(runwayList,obstacleList);
        runwayCalculator.recalculateValues(runway,obstacle);

        // "09R"(take off towards, landing towards)
        System.out.println("\nTesting take off towards, landing towards");
        System.out.println("Expected results:");
        System.out.println("TORA: 1850m");
        System.out.println("ASDA: 1850m");
        System.out.println("TODA: 1850m");
        System.out.println("LDA: 2553m");
        assertEquals(1850,runway09R.getReducedTora());
        assertEquals(1850,runway09R.getReducedAsda());
        assertEquals(1850,runway09R.getReducedToda());
        assertEquals(2553,runway09R.getReducedLda());
        System.out.println("Values were recalculated correctly");

        //"27L"(take off away, landing over)
        System.out.println("\nTesting take off away, landing over");
        System.out.println("Expected results:");
        System.out.println("TORA: 2860m");
        System.out.println("ASDA: 2860m");
        System.out.println("TODA: 2680m");
        System.out.println("LDA: 1850m");
        assertEquals(2860,runway27L.getReducedTora());
        assertEquals(2860,runway27L.getReducedAsda());
        assertEquals(2860,runway27L.getReducedToda());
        assertEquals(1850,runway27L.getReducedLda());
        System.out.println("Values were recalculated correctly");
    }

    @Test
        //heathrow scenario three
    void scenarioThree() throws Exception {
        System.out.println("\n----- Testing third working scenario ------");
        System.out.println("Creating runways...");
        DirectedRunway runway09R = new DirectedRunway("test","9R",9,"R",3660,3660,3660,3353,307,0,0);
        DirectedRunway runway27L = new DirectedRunway("test","27L",27,"L",3660,3660,3660,3660,0,0,0);
        Runway runway = new Runway("09R/27L",runway27L, runway09R);

        System.out.println("Creating an obstacle");
        Obstacle obstacle = new Obstacle("obstacle",15,3203,150);

        RunwayList runwayList = RunwayList.getInstance();
        ObstacleList obstacleList = ObstacleList.getInstance();

        System.out.println("\nAdding obstacle to runway...");
        System.out.println("Recalculating values...");
        runwayList.addRunway(runway);
        obstacleList.addObstacle(obstacle);

        //recalculation of parameters
        RunwayCalculator runwayCalculator = new RunwayCalculator(runwayList,obstacleList);
        runwayCalculator.recalculateValues(runway,obstacle);

        // "09R"(take off away, landing over)
        System.out.println("\nTesting take off away, landing over");
        System.out.println("Expected results:");
        System.out.println("TORA: 2903m");
        System.out.println("ASDA: 2903m");
        System.out.println("TODA: 2903m");
        System.out.println("LDA: 2393m");
        assertEquals(2903,runway09R.getReducedTora());
        assertEquals(2903,runway09R.getReducedAsda());
        assertEquals(2903,runway09R.getReducedToda());
        assertEquals(2393,runway09R.getReducedLda());
        System.out.println("Values were recalculated correctly");

        //"27L"(take off towards, landing towards)
        System.out.println("\nTesting take off towards, landing towards");
        System.out.println("Expected results:");
        System.out.println("TORA: 2393m");
        System.out.println("ASDA: 2393m");
        System.out.println("TODA: 2393m");
        System.out.println("LDA: 2903m");
        assertEquals(2393,runway27L.getReducedTora());
        assertEquals(2393,runway27L.getReducedAsda());
        assertEquals(2393,runway27L.getReducedToda());
        assertEquals(2903,runway27L.getReducedLda());
        System.out.println("Values were recalculated correctly");
    }

    @Test
        //heathrow scenario four
    void scenarioFour() throws Exception {
        System.out.println("\n----- Testing four working scenario ------");
        System.out.println("Creating runways...");
        DirectedRunway runway09L = new DirectedRunway("test","9L",9,"L",3902,3902,3902,3595,306,0,0);
        DirectedRunway runway27R = new DirectedRunway("test","27R",27,"R",3884,3962,3884,3884,0,0,78);
        Runway runway = new Runway("09R/27L",runway09L, runway27R);

        System.out.println("Creating an obstacle");
        Obstacle obstacle = new Obstacle("obstacle",20,3546,50);

        RunwayList runwayList = RunwayList.getInstance();
        ObstacleList obstacleList = ObstacleList.getInstance();

        System.out.println("\nAdding obstacle to runway...");
        System.out.println("Recalculating values...");
        runwayList.addRunway(runway);
        obstacleList.addObstacle(obstacle);

        //recalculation of parameters
        RunwayCalculator runwayCalculator = new RunwayCalculator(runwayList,obstacleList);
        runwayCalculator.recalculateValues(runway,obstacle);

        //"09L"(take off towards, landing towards)
        System.out.println("\nTesting take off towards, landing towards");
        System.out.println("Expected results:");
        System.out.println("TORA: 2792m");
        System.out.println("ASDA: 2792m");
        System.out.println("TODA: 2792m");
        System.out.println("LDA: 3246m");
        assertEquals(2792,runway09L.getReducedTora());
        assertEquals(2792,runway09L.getReducedAsda());
        assertEquals(2792,runway09L.getReducedToda());
        assertEquals(3246,runway09L.getReducedLda());
        System.out.println("Values were recalculated correctly");

        //"27R"(take off Away, landing over)
        System.out.println("\nTesting take off away, landing over");
        System.out.println("Expected results:");
        System.out.println("TORA: 3534m");
        System.out.println("ASDA: 3534m");
        System.out.println("TODA: 3612m");
        System.out.println("LDA: 2774m");
        assertEquals(3534,runway27R.getReducedTora());
        assertEquals(3534,runway27R.getReducedAsda());
        assertEquals(3612,runway27R.getReducedToda());
        assertEquals(2774,runway27R.getReducedLda());
        System.out.println("Values were recalculated correctly");
    }
}