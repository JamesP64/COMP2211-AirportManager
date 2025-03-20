package com.softwarecoursework.Model;

import org.junit.jupiter.api.Test;
import java.util.logging.Logger;

import static org.junit.jupiter.api.Assertions.*;

class DirectedRunwayTest {

    @Test
        //valid directed runway values
    void validDirectedRunway() throws Exception {
        System.out.println("-----Starting validDirectedRunway test-----");

        DirectedRunway directedRunway = new DirectedRunway("test","9R",9,"R",100,120,130,140,90,80,50);
        System.out.println("DirectedRunway object created: " + directedRunway);
        System.out.println("");

        System.out.println("Expected runway number: 9");
        assertEquals(9,directedRunway.getRunwayNum());
        System.out.println("Runway number verified: " + directedRunway.getRunwayNum());
        System.out.println("");

        System.out.println("Expected runway letter: R");
        assertEquals("R",directedRunway.getRunwayLet());
        System.out.println("Runway letter verified: " + directedRunway.getRunwayLet());
        System.out.println("");

        System.out.println("Expected TORA: 100");
        assertEquals(100,directedRunway.getTORA());
        System.out.println("TORA verified: " + directedRunway.getTORA());
        System.out.println("");

        System.out.println("Expected TODA: 120");
        assertEquals(120,directedRunway.getTODA());
        System.out.println("TODA verified: " + directedRunway.getTODA());
        System.out.println("");

        System.out.println("Expected ASDA: 130");
        assertEquals(130,directedRunway.getASDA());
        System.out.println("ASDA verified: " + directedRunway.getASDA());
        System.out.println("");

        System.out.println("Expected LDA: 140");
        assertEquals(140,directedRunway.getLDA());
        System.out.println("LDA verified: " + directedRunway.getLDA());
        System.out.println("");

        System.out.println("Expected DT: 90");
        assertEquals(90,directedRunway.getDisplacedThreshold());
        System.out.println("DT verified: " + directedRunway.getDisplacedThreshold());
        System.out.println("");

        System.out.println("Expected Stopway: 80");
        assertEquals(80,directedRunway.getStopway());
        System.out.println("Stopway verified: " + directedRunway.getStopway());
        System.out.println("");

        System.out.println("Expected Clearway: 50");
        assertEquals(50,directedRunway.getClearway());
        System.out.println("Clearway verified: " + directedRunway.getClearway());
    }

    @Test
        //invalid directed runway number(greater than 36)
    void invalidRunwayNumGreater(){
        System.out.println("");
        System.out.println("-----Starting invalidRunwayNumGreater test-----");

        System.out.println("Creating a runway with a number above 36");
        Exception exception = assertThrows(Exception.class,() ->{
            new DirectedRunway("test","40R",40,"R",100,120,130,140,90,80,50);
        });
        System.out.println("Caught exception: " + exception.getMessage());
        assertEquals("runwayNum is invalid 40 and must be between 0 and 36", exception.getMessage());
    }

    @Test
        //invalid directed runway number(less than 0)
    void invalidRunwayNumLess(){
        System.out.println("");
        System.out.println("-----Starting invalidRunwayNumLess test-----");

        System.out.println("Creating a runway with a number below 0");
        Exception exception = assertThrows(Exception.class,() ->{
            new DirectedRunway("test","-5R",-5,"R",100,120,130,140,90,80,50);
        });
        System.out.println("Caught exception: " + exception.getMessage());
        assertEquals("runwayNum is invalid -5 and must be between 0 and 36", exception.getMessage());
    }

    @Test
        //runway letter is null
    void invalidRunwayLetterNull(){
        System.out.println("");
        System.out.println("-----Starting invalidRunwayLetterNull test-----");

        System.out.println("Creating a runway with a null value");
        Exception exception = assertThrows(Exception.class,() ->{
            new DirectedRunway("test","9",9,null,100,120,130,140,90,80,50);
        });
        System.out.println("Caught exception: " + exception.getMessage());
        assertEquals("runwayLet is invalid as it is null and can only be either R, L or C", exception.getMessage());
    }

    @Test
        //runway letter is empty
    void invalidRunwayLetterEmpty(){
        System.out.println("");
        System.out.println("-----Starting invalidRunwayLetterEmpty test-----");

        System.out.println("Creating a runway with an empty value");
        Exception exception = assertThrows(Exception.class,() ->{
            new DirectedRunway("test","9",9,"",100,120,130,140,90,80,50);
        });
        System.out.println("Caught exception: " + exception.getMessage());
        assertEquals("runwayLet is invalid as it is  and can only be either R, L or C", exception.getMessage()); //suggest we edit this one to look better
    }

    @Test
        //runway letter input is l,c,r
    void invalidRunwayLetterInput(){
        System.out.println("");
        System.out.println("-----Starting invalidRunwayLetterInput test-----");

        System.out.println("Creating a runway with an invalid direction");
        Exception exception = assertThrows(Exception.class,() ->{
            new DirectedRunway("test","9Y",9,"Y",100,120,130,140,90,80,50);
        });
        System.out.println("Caught exception: " + exception.getMessage());
        assertEquals("runwayLet is invalid as it is Y and can only be either R, L or C", exception.getMessage());
    }

    @Test
        //tora value is negative
    void invalidToraNegative(){
        System.out.println("");
        System.out.println("-----Starting invalidToraNegative test-----");

        System.out.println("Creating a runway with a negative TORA value");
        Exception exception = assertThrows(Exception.class,() ->{
            new DirectedRunway("test","9R",9,"R",-100,120,130,140,90,80,50);
        });
        System.out.println("Caught exception: " + exception.getMessage());
        assertEquals("tora is negative", exception.getMessage());
    }

    @Test
        //toda value is negative
    void invalidTodaNegative(){
        System.out.println("");
        System.out.println("-----Starting invalidTodaNegative test-----");

        System.out.println("Creating a runway with a negative TODA value");
        Exception exception = assertThrows(Exception.class,() ->{
            new DirectedRunway("test","9R",9,"R",100,-120,130,140,90,80,50);
        });
        System.out.println("Caught exception: " + exception.getMessage());
        assertEquals("toda is negative", exception.getMessage());
    }

    @Test
        //asda is negative
    void invalidAsdaNegative(){
        System.out.println("");
        System.out.println("-----Starting invalidAsdaNegative test-----");

        System.out.println("Creating a runway with a negative ASDA value");
        Exception exception = assertThrows(Exception.class,() ->{
            new DirectedRunway("test","9R",9,"R",100,120,-130,140,90,80,50);
        });
        System.out.println("Caught exception: " + exception.getMessage());
        assertEquals("asda is negative", exception.getMessage());
    }

    @Test
        //lda is negative
    void invalidLdaNegative(){
        System.out.println("");
        System.out.println("-----Starting invalidLdaNegative test-----");

        System.out.println("Creating a runway with a negative LDA value");
        Exception exception = assertThrows(Exception.class,() ->{
            new DirectedRunway("test","9R",9,"R",100,120,130,-140,90,80,50);
        });
        System.out.println("Caught exception: " + exception.getMessage());
        assertEquals("lda is negative", exception.getMessage());
    }

    @Test
        //displaced threshold is negative
    void invalidDisplacedThreshNegative(){
        System.out.println("");
        System.out.println("-----Starting invalidDisplacedThreshNegative test-----");

        System.out.println("Creating a runway with a negative Displaced Threshold value");
        Exception exception = assertThrows(Exception.class,() ->{
            new DirectedRunway("test","9R",9,"R",100,120,130,140,-90,80,50);
        });
        System.out.println("Caught exception: " + exception.getMessage());
        assertEquals("displaceThresh is negative", exception.getMessage());
    }

    @Test
        //stopway is negative
    void invalidStopwayNegative(){
        System.out.println("");
        System.out.println("-----Starting invalidStopwayNegative test-----");

        System.out.println("Creating a runway with a negative Stopway value");
        Exception exception = assertThrows(Exception.class,() ->{
            new DirectedRunway("test","9R",9,"R",100,120,130,140,90,-80,50);
        });
        System.out.println("Caught exception: " + exception.getMessage());
        assertEquals("stopway is negative", exception.getMessage());
    }

    @Test
        //clearway is negative
    void invalidClearwayNegative(){
        System.out.println("");
        System.out.println("-----Starting invalidClearwayNegative test-----");

        System.out.println("Creating a runway with a negative Clearway value");
        Exception exception = assertThrows(Exception.class,() ->{
            new DirectedRunway("test","9R",9,"R",100,120,130,140,90,80,-50);
        });
        System.out.println("Caught exception: " + exception.getMessage());
        assertEquals("clearway is negative", exception.getMessage());
    }
}