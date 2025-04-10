package com.softwarecoursework.Model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class InvalidCalculationBreakdownTest {

    private RunwayCalculator testRunwayCalculator;
    private DirectedRunway testLeftRunway;
    private DirectedRunway testRightRunway;
    private Obstacle testObstacle;


    @BeforeEach
    void setUp() throws Exception {
        System.out.println("Setting up Runways and Obstacles...");

        //Runways
        testLeftRunway = new DirectedRunway("Heathrow",9,"L",3902,3902,3902,3595,306,0,0);
        testRightRunway = new DirectedRunway("Heathrow",27,"R",3884,3962,3884,3884,0,0,0);
        testLeftRunway.setOtherRunway(testRightRunway);
        testRightRunway.setOtherRunway(testLeftRunway);
        Runway testRunway = new Runway(testLeftRunway,testRightRunway);

        //Runway List
        RunwayList testRunwayList = new RunwayList(new ArrayList<>());
        testRunwayList.addRunway(testRunway);

        //Obstacle List
        testObstacle = new Obstacle("obstacle",12,-50,3646,0);
        ObstacleList testObstacleList = new ObstacleList(new ArrayList<>());
        testObstacleList.addObstacle(testObstacle);

        //Calculator
        testRunwayCalculator = new RunwayCalculator(testRunwayList,testObstacleList);
    }

    //TODO:Should Complete this at later date

    @Test
    void maxThresholdBreakdown() {
        System.out.println("Testing TORA breakdown for take off away landing over when the threshold is on the integer boundary");
        int testThresholdDist = Integer.MAX_VALUE;
        CalculationBreakdown testCalcBreakdown = new CalculationBreakdown(
                testRunwayCalculator,
                testLeftRunway,
                testObstacle,
                testThresholdDist,
                true);

        String expectedResult = "";
        String actualResult = testCalcBreakdown.getTORACalculation().get();

        System.out.println("Expected result:");
        System.out.println(expectedResult);
        System.out.println("Actual result:");
        System.out.println(actualResult);
        assertEquals(expectedResult,actualResult);
    }

}
