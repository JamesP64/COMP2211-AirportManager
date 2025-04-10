package com.softwarecoursework.Model;

import org.junit.Before;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ValidCalculationBreakdownTest {

    private RunwayCalculator testRunwayCalculator;
    private DirectedRunway testLeftRunway;
    private DirectedRunway testRightRunway;
    private Obstacle testObstacle;
    private int testThresholdDist;


    @BeforeEach
    void setUp() throws Exception {
        System.out.println("Setting up Runways and Obstacles...");

        //Runways
        testLeftRunway = new DirectedRunway("test",9,"L",3902,3902,3902,3595,306,0,0);
        testRightRunway = new DirectedRunway("test",27,"R",3884,3962,3884,3884,0,0,0);
        Runway testRunway = new Runway(
                testLeftRunway,
                testRightRunway);

        //Runway List
        RunwayList testRunwayList = new RunwayList(new ArrayList<>());
        testRunwayList.addRunway(testRunway);

        //Obstacle List
        testObstacle = new Obstacle("obstacle",12,-50,3646,0);
        ObstacleList testObstacleList = new ObstacleList(new ArrayList<>());
        testObstacleList.addObstacle(testObstacle);

        //Calculator
        testRunwayCalculator = new RunwayCalculator(testRunwayList,testObstacleList);

        testThresholdDist = 500;
    }

    @Test
    void validTOALObreakdownTODA() {
        System.out.println("Testing TODA breakdown for take off away landing over");
        CalculationBreakdown testCalcBreakdown = new CalculationBreakdown(
                testRunwayCalculator,
                testLeftRunway,
                testObstacle,
                testThresholdDist,
                true);

        String expectedResult = "TODA = (R) TORA\n" +
                "     = 3902";
        String actualResult = testCalcBreakdown.getTODACalculation().get();

        System.out.println("Expected result:");
        System.out.println(expectedResult);
        System.out.println("Actual result:");
        System.out.println(actualResult);
        assertEquals(expectedResult,actualResult);
    }

    @Test
    void validTOALObreakdownTORA() {
        System.out.println("Testing TORA breakdown for take off away landing over");
        CalculationBreakdown testCalcBreakdown = new CalculationBreakdown(
                testRunwayCalculator,
                testLeftRunway,
                testObstacle,
                testThresholdDist,
                true);

        String expectedResult = "TORA = Original TORA - Blast Protection - Distance from Threshold - Displaced Threshold\n" +
                "     = 3902 - 300 - 500 - 306\n" +
                "     = 3902";
        String actualResult = testCalcBreakdown.getTORACalculation().get();

        System.out.println("Expected result:");
        System.out.println(expectedResult);
        System.out.println("Actual result:");
        System.out.println(actualResult);
        assertEquals(expectedResult,actualResult);
    }

    @Test
    void validTOALObreakdownASDA() {
        System.out.println("Testing ASDA breakdown for take off away landing over");
        CalculationBreakdown testCalcBreakdown = new CalculationBreakdown(
                testRunwayCalculator,
                testLeftRunway,
                testObstacle,
                testThresholdDist,
                true);

        String expectedResult = "ASDA = (R) TORA\n" +
                "     = 3902";
        String actualResult = testCalcBreakdown.getASDACalculation().get();

        System.out.println("Expected result:");
        System.out.println(expectedResult);
        System.out.println("Actual result:");
        System.out.println(actualResult);
        assertEquals(expectedResult,actualResult);
    }

    @Test
    void validTOALObreakdownLDA() {
        System.out.println("Testing LDA breakdown for take off away landing over");
        CalculationBreakdown testCalcBreakdown = new CalculationBreakdown(
                testRunwayCalculator,
                testLeftRunway,
                testObstacle,
                testThresholdDist,
                true);

        String expectedResult = "LDA = Original LDA - Distance From Threshold - Strip End - ALS\n" +
                "    = 3595 - 500 - 60 - 600\n" +
                "    = 3595";
        String actualResult = testCalcBreakdown.getLDACalculation().get();

        System.out.println("Expected result:");
        System.out.println(expectedResult);
        System.out.println("Actual result:");
        System.out.println(actualResult);
        assertEquals(expectedResult,actualResult);
    }

    @Test
    void validTOTLTbreakdownTODA() {
        System.out.println("Testing TODA breakdown for take off towards landing towards");
        CalculationBreakdown testCalcBreakdown = new CalculationBreakdown(
                testRunwayCalculator,
                testLeftRunway,
                testObstacle,
                testThresholdDist,
                false);

        String expectedResult = "TODA = (R) TORA\n" +
                "     = 3902";
        String actualResult = testCalcBreakdown.getTODACalculation().get();

        System.out.println("Expected result:");
        System.out.println(expectedResult);
        System.out.println("Actual result:");
        System.out.println(actualResult);
        assertEquals(expectedResult,actualResult);
    }

    @Test
    void validTOTLTbreakdownTORA() {
        System.out.println("Testing TORA breakdown for take off towards landing towards");
        CalculationBreakdown testCalcBreakdown = new CalculationBreakdown(
                testRunwayCalculator,
                testLeftRunway,
                testObstacle,
                testThresholdDist,
                false);

        String expectedResult = "TORA = Distance From Threshold + Displaced Threshold - TOCS - Strip End\n" +
                "     = 500 + 306 - 600 - 60\n" +
                "     = 3902";
        String actualResult = testCalcBreakdown.getTORACalculation().get();

        System.out.println("Expected result:");
        System.out.println(expectedResult);
        System.out.println("Actual result:");
        System.out.println(actualResult);
        assertEquals(expectedResult,actualResult);
    }

    @Test
    void validTOTLTbreakdownASDA() {
        System.out.println("Testing ASDA breakdown for take off towards landing towards");
        CalculationBreakdown testCalcBreakdown = new CalculationBreakdown(
                testRunwayCalculator,
                testLeftRunway,
                testObstacle,
                testThresholdDist,
                false);

        String expectedResult = "ASDA = (R) TORA\n" +
                "     = 3902";
        String actualResult = testCalcBreakdown.getASDACalculation().get();

        System.out.println("Expected result:");
        System.out.println(expectedResult);
        System.out.println("Actual result:");
        System.out.println(actualResult);
        assertEquals(expectedResult,actualResult);
    }

    @Test
    void validTOTLTbreakdownLDA() {
        System.out.println("Testing LDA breakdown for take off towards landing towards");
        CalculationBreakdown testCalcBreakdown = new CalculationBreakdown(
                testRunwayCalculator,
                testLeftRunway,
                testObstacle,
                testThresholdDist,
                false);

        String expectedResult = "LDA = Distance From Threshold - RESA - Strip End\n" +
                "    = 500 - 240 - 60\n" +
                "    = 3595";
        String actualResult = testCalcBreakdown.getLDACalculation().get();

        System.out.println("Expected result:");
        System.out.println(expectedResult);
        System.out.println("Actual result:");
        System.out.println(actualResult);
        assertEquals(expectedResult,actualResult);
    }
}
