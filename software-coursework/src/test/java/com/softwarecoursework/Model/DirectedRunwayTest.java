package com.softwarecoursework.Model;

import org.junit.jupiter.api.Test;

import java.util.logging.Logger;

import static org.junit.jupiter.api.Assertions.*;

class DirectedRunwayTest {

    //DirectedRunway Constructor Testing -------------------------------------------------------------------------------------------

    @Test
        //valid directed runway values
    void validDirectedRunway() throws Exception {
        System.out.println("-----Starting validDirectedRunway test-----");

        DirectedRunway directedRunway = new DirectedRunway("test", 1, "R", 100, 120, 130, 140, 90, 80, 50);
        System.out.println("DirectedRunway object created: " + directedRunway + "\n");

        System.out.println("Expected runway number: 1");
        assertEquals(1, directedRunway.getRunwayNum());
        System.out.println("Runway number verified: " + directedRunway.getRunwayNum() + "\n");

        System.out.println("Expected runway letter: R");
        assertEquals("R", directedRunway.getRunwayLet());
        System.out.println("Runway letter verified: " + directedRunway.getRunwayLet() + "\n");

        System.out.println("Expected TORA: 100");
        assertEquals(100, directedRunway.getTORA());
        System.out.println("TORA verified: " + directedRunway.getTORA() + "\n");

        System.out.println("Expected TODA: 120");
        assertEquals(120, directedRunway.getTODA());
        System.out.println("TODA verified: " + directedRunway.getTODA() + "\n");

        System.out.println("Expected ASDA: 130");
        assertEquals(130, directedRunway.getASDA());
        System.out.println("ASDA verified: " + directedRunway.getASDA() + "\n");

        System.out.println("Expected LDA: 140");
        assertEquals(140, directedRunway.getLDA());
        System.out.println("LDA verified: " + directedRunway.getLDA() + "\n");

        System.out.println("Expected DT: 90");
        assertEquals(90, directedRunway.getDisplacedThreshold());
        System.out.println("DT verified: " + directedRunway.getDisplacedThreshold() + "\n");

        System.out.println("Expected Stopway: 80");
        assertEquals(80, directedRunway.getStopway());
        System.out.println("Stopway verified: " + directedRunway.getStopway() + "\n");

        System.out.println("Expected Clearway: 50");
        assertEquals(50, directedRunway.getClearway());
        System.out.println("Clearway verified: " + directedRunway.getClearway());
    }

    @Test
    void invalidRunwayNumOutOfBounds() {
        System.out.println("\n-----Starting invalidRunwayNumOutOfBounds test-----");

        // Greater than 36
        System.out.println("Creating a runway with a number above 36");
        Exception exceptionHigh = assertThrows(Exception.class, () -> {
            new DirectedRunway("test", 37, "R", 100, 120, 130, 140, 90, 80, 50);
        });
        System.out.println("Caught exception (high): " + exceptionHigh.getMessage());

        // Less than or equal to 0
        System.out.println("Creating a runway with a number below or equal to 0");
        Exception exceptionLow = assertThrows(Exception.class, () -> {
            new DirectedRunway("test", 0, "R", 100, 120, 130, 140, 90, 80, 50);
        });
        System.out.println("Caught exception (low): " + exceptionLow.getMessage());
    }

    @Test
        //runway letter is null
    void invalidRunwayLetterNull() {
        System.out.println("\n-----Starting invalidRunwayLetterNull test-----");

        System.out.println("Creating a runway with a null value");
        Exception exception = assertThrows(Exception.class, () -> {
            new DirectedRunway("test", 9, null, 100, 120, 130, 140, 90, 80, 50);
        });
        System.out.println("Caught exception: " + exception.getMessage());
    }

    @Test
        //runway letter is empty
    void invalidRunwayLetterEmpty() {
        System.out.println("\n-----Starting invalidRunwayLetterEmpty test-----");

        System.out.println("Creating a runway with an empty value");
        Exception exception = assertThrows(Exception.class, () -> {
            new DirectedRunway("test", 9, "", 100, 120, 130, 140, 90, 80, 50);
        });
        System.out.println("Caught exception: " + exception.getMessage());
    }

    @Test
        //runway letter input is L,C,R
    void invalidRunwayLetterInput() {
        System.out.println("\n-----Starting invalidRunwayLetterInput test-----");

        System.out.println("Creating a runway with an invalid direction");
        Exception exception = assertThrows(Exception.class, () -> {
            new DirectedRunway("test", 9, "Y", 100, 120, 130, 140, 90, 80, 50);
        });
        System.out.println("Caught exception: " + exception.getMessage());
    }

    @Test
        //tora value is negative
    void invalidToraNegative() {
        System.out.println("\n-----Starting invalidToraNegative test-----");

        System.out.println("Creating a runway with a negative TORA value");
        Exception exception = assertThrows(Exception.class, () -> {
            new DirectedRunway("test", 9, "R", -1, 120, 130, 140, 90, 80, 50);
        });
        System.out.println("Caught exception: " + exception.getMessage());
    }

    @Test
        //toda value is negative
    void invalidTodaNegative() {
        System.out.println("\n-----Starting invalidTodaNegative test-----");

        System.out.println("Creating a runway with a negative TODA value");
        Exception exception = assertThrows(Exception.class, () -> {
            new DirectedRunway("test", 9, "R", 100, -1, 130, 140, 90, 80, 50);
        });
        System.out.println("Caught exception: " + exception.getMessage());
    }

    @Test
        //asda is negative
    void invalidAsdaNegative() {
        System.out.println("\n-----Starting invalidAsdaNegative test-----");

        System.out.println("Creating a runway with a negative ASDA value");
        Exception exception = assertThrows(Exception.class, () -> {
            new DirectedRunway("test", 9, "R", 100, 120, -1, 140, 90, 80, 50);
        });
        System.out.println("Caught exception: " + exception.getMessage());
    }

    @Test
        //lda is negative
    void invalidLdaNegative() {
        System.out.println("\n-----Starting invalidLdaNegative test-----");

        System.out.println("Creating a runway with a negative LDA value");
        Exception exception = assertThrows(Exception.class, () -> {
            new DirectedRunway("test", 9, "R", 100, 120, 130, -1, 90, 80, 50);
        });
        System.out.println("Caught exception: " + exception.getMessage());
    }

    @Test
        //displaced threshold is negative
    void invalidDisplacedThreshNegative() {
        System.out.println("\n-----Starting invalidDisplacedThreshNegative test-----");

        System.out.println("Creating a runway with a negative Displaced Threshold value");
        Exception exception = assertThrows(Exception.class, () -> {
            new DirectedRunway("test", 9, "R", 100, 120, 130, 140, -1, 80, 50);
        });
        System.out.println("Caught exception: " + exception.getMessage());
    }

    @Test
        //stopway is negative
    void invalidStopwayNegative() {
        System.out.println("\n-----Starting invalidStopwayNegative test-----");

        System.out.println("Creating a runway with a negative Stopway value");
        Exception exception = assertThrows(Exception.class, () -> {
            new DirectedRunway("test", 9, "R", 100, 120, 130, 140, 90, -1, 50);
        });
        System.out.println("Caught exception: " + exception.getMessage());
    }

    @Test
        //clearway is negative
    void invalidClearwayNegative() {
        System.out.println("\n-----Starting invalidClearwayNegative test-----");

        System.out.println("Creating a runway with a negative Clearway value");
        Exception exception = assertThrows(Exception.class, () -> {
            new DirectedRunway("test", 9, "R", 100, 120, 130, 140, 90, 80, -1);
        });
        System.out.println("Caught exception: " + exception.getMessage());
    }


    //DirectedRunway Setter Testing -------------------------------------------------------------------------------------------

    @Test
    void testReducedSetterswithInvalidInputs() throws Exception {
        System.out.println("\n-----Starting invalidRedTora test-----");

        System.out.println("Creating new runway");

        DirectedRunway dr = new DirectedRunway("test", 9, "R", 100, 120, 130, 140, 90, 80, 1);
        System.out.println("Setting with negative Reduced TORA");
        Exception toraexception = assertThrows(Exception.class, () -> {
            dr.setReducedTora(-1);
        });
        System.out.println("Caught exception: " + toraexception.getMessage());

        System.out.println("Setting with negative Reduced TORA");
        Exception todaexception = assertThrows(Exception.class, () -> {
            dr.setReducedToda(-1);
        });
        System.out.println("Caught exception: " + todaexception.getMessage());

        System.out.println("Setting with negative Reduced TORA");
        Exception asdaexception = assertThrows(Exception.class, () -> {
            dr.setReducedAsda(-1);
        });
        System.out.println("Caught exception: " + asdaexception.getMessage());

        System.out.println("Setting with negative Reduced TORA");
        Exception ldaexception = assertThrows(Exception.class, () -> {
            dr.setReducedLda(-1);
        });
        System.out.println("Caught exception: " + ldaexception.getMessage());

    }

    @Test
    void testRunwayLinking() throws Exception {
        System.out.println("\n-----Starting invalidRunwayLinking test-----");

        System.out.println("Creating 2 new runway");
        DirectedRunway dr = new DirectedRunway("test", 9, "R", 100, 120, 130, 140, 90, 80, 1);
        DirectedRunway dr1 = new DirectedRunway("test", 9, "R", 100, 120, 130, 140, 90, 80, 1);
        DirectedRunway nulldr = null;

        System.out.println("Checking with valid runway linking");
        dr.setOtherRunway(dr1);
        dr1.setOtherRunway(dr);
        assertEquals(dr1, dr.getOtherRunway());
        assertEquals(dr, dr1.getOtherRunway());
        System.out.println("Runway Linking Verified");

        System.out.println("Testing with a null runway");
        Exception exception = assertThrows(Exception.class, () -> {
            dr.setOtherRunway(nulldr);
        });
        System.out.println("Caught exception: " + exception.getMessage());
    }


    //DirectedRunway changeVal Testing -------------------------------------------------------------------------------------------

    @Test
    void testChangeVal() throws Exception {
        System.out.println("\n-----Starting invalidChangeVal test-----");

        System.out.println("Creating runways...");
        DirectedRunway dr = new DirectedRunway("Heathrow", 9, "R", 100, 120, 130, 140, 90, 80, 1);
        DirectedRunway dr1 = new DirectedRunway("Gatwick", 27, "L", 1, 1, 1, 1, 1, 1, 1);
        DirectedRunway nulldr = null;

        System.out.println("Changing values...");
        dr.changeVals(dr1);

        System.out.println("Checking that values were correctly changed...\n");
        assertEquals("Gatwick", dr.getAirportName());
        assertEquals(27, dr.getRunwayNum());
        assertEquals("L", dr.getRunwayLet());
        assertEquals(1, dr.getTORA());
        assertEquals(1, dr.getTODA());
        assertEquals(1, dr.getASDA());
        assertEquals(1, dr.getLDA());
        assertEquals(1, dr.getDisplacedThreshold());
        assertEquals(1, dr.getStopway());
        assertEquals(1, dr.getClearway());
        System.out.println("All values successfully changed and verified\n");

        System.out.println("Testing with a null runway");
        Exception exception = assertThrows(Exception.class, () -> {dr.changeVals(nulldr);});
        System.out.println("Caught exception: " + exception.getMessage());
    }
}