package com.softwarecoursework.Model;

import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.IllegalFormatWidthException;

import static org.junit.jupiter.api.Assertions.*;

class DirectedRunwayTest {
    @Test
    //valid directed runway values
    void validDirectedRunway() throws Exception {
        DirectedRunway directedRunway = new DirectedRunway(9,"R",100,120,130,140,90,80,50);

        assertEquals(9,directedRunway.getRunwayNum());
        assertEquals("R",directedRunway.getRunwayLet());
        assertEquals(100,directedRunway.getTORA());
        assertEquals(120,directedRunway.getTODA());
        assertEquals(130,directedRunway.getASDA());
        assertEquals(140,directedRunway.getLDA());
        assertEquals(90,directedRunway.getDisplacedThreshold());
        assertEquals(80,directedRunway.getStopway());
        assertEquals(50,directedRunway.getClearway());
    }

    @Test
    //invalid directed runway number(greater than 36)
    void invalidRunwayNumGreater(){
        Exception exception = assertThrows(Exception.class,() ->{
            new DirectedRunway(40,"R",100,120,130,140,90,80,50);
        });
        assertEquals("runwayNum is invalid 40 and must be between 0 and 36", exception.getMessage());
    }

    @Test
    //invalid directed runway number(less than 0)
    void invalidRunwayNumLess(){
        Exception exception = assertThrows(Exception.class,() ->{
           new DirectedRunway(-5,"R",100,120,130,140,90,80,50);
        });
        assertEquals("runwayNum is invalid -5 and must be between 0 and 36", exception.getMessage());
    }

    @Test
    //runway letter is null
    void invalidRunwayLetterNull(){
        Exception exception = assertThrows(Exception.class,() ->{
            new DirectedRunway(9,null,100,120,130,140,90,80,50);
        });
        assertEquals("runwayLet is invalid as it is null and can only be either R, L or C", exception.getMessage());
    }

    @Test
    //runway letter is empty
    void invalidRunwayLetterEmpty(){
        Exception exception = assertThrows(Exception.class,() ->{
            new DirectedRunway(9,"",100,120,130,140,90,80,50);
        });
        assertEquals("runwayLet is invalid as it is  and can only be either R, L or C", exception.getMessage()); //suggest we edit this one to look better
    }

    @Test
    //runway letter input is l,c,r
    void invalidRunwayLetterInput(){
        Exception exception = assertThrows(Exception.class,() ->{
            new DirectedRunway(9,"Y",100,120,130,140,90,80,50);
        });
        assertEquals("runwayLet is invalid as it is Y and can only be either R, L or C", exception.getMessage());
    }

    @Test
    //tora value is negative
    void invalidToraNegative(){
        Exception exception = assertThrows(Exception.class,() ->{
            new DirectedRunway(9,"R",-100,120,130,140,90,80,50);
        });
        assertEquals("tora is negative", exception.getMessage());
    }

    @Test
    //toda value is negative
    void invalidTodaNegative(){
        Exception exception = assertThrows(Exception.class,() ->{
            new DirectedRunway(9,"R",100,-120,130,140,90,80,50);
        });
        assertEquals("toda is negative", exception.getMessage());
    }

    @Test
    //asda is negative
    void invalidAsdaNegative(){
        Exception exception = assertThrows(Exception.class,() ->{
            new DirectedRunway(9,"R",100,120,-130,140,90,80,50);
        });
        assertEquals("asda is negative", exception.getMessage());
    }

    @Test
    //lda is negative
    void invalidLdaNegative(){
        Exception exception = assertThrows(Exception.class,() ->{
            new DirectedRunway(9,"R",100,120,130,-140,90,80,50);
        });
        assertEquals("lda is negative", exception.getMessage());
    }

    @Test
    //displaced threshold is negative
    void invalidDisplacedThreshNegative(){
        Exception exception = assertThrows(Exception.class,() ->{
            new DirectedRunway(9,"R",100,120,130,140,-90,80,50);
        });
        assertEquals("displaceThresh is negative", exception.getMessage());
    }

    @Test
    //stopway is negative
    void invalidStopwayNegative(){
        Exception exception = assertThrows(Exception.class,() ->{
            new DirectedRunway(9,"R",100,120,130,140,90,-80,50);
        });
        assertEquals("stopway is negative", exception.getMessage());
    }

    @Test
    //clearway is negative
    void invalidClearwayNegative(){
        Exception exception = assertThrows(Exception.class,() ->{
            new DirectedRunway(9,"R",100,120,130,140,90,80,-50);
        });
        assertEquals("clearway is negative", exception.getMessage());
    }
}