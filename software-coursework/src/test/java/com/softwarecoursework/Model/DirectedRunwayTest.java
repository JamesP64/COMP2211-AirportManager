package com.softwarecoursework.Model;

import org.junit.jupiter.api.Test;
import java.util.logging.Logger;

import static org.junit.jupiter.api.Assertions.*;

class DirectedRunwayTest {
    private static final Logger logger = Logger.getLogger(DirectedRunwayTest.class.getName());

    @Test
    //valid directed runway values
    void validDirectedRunway() throws Exception {
        logger.info("Starting validDirectedRunway test");

        DirectedRunway directedRunway = new DirectedRunway(9,"R",100,120,130,140,90,80,50);
        logger.info("DirectedRunway object created: " + directedRunway);
        logger.info("");

        logger.info("Expected runway number: 9");
        assertEquals(9,directedRunway.getRunwayNum());
        logger.info("Runway number verified");

        logger.info("Expected runway letter: R");
        assertEquals("R",directedRunway.getRunwayLet());
        logger.info("Runway letter verified");

        logger.info("Expected TORA: 100");
        assertEquals(100,directedRunway.getTORA());
        logger.info("TORA verified");

        logger.info("Expected TODA: 120");
        assertEquals(120,directedRunway.getTODA());
        logger.info("TODA verified");

        logger.info("Expected ASDA: 130");
        assertEquals(130,directedRunway.getASDA());
        logger.info("ASDA verified");

        logger.info("Expected LDA: 140");
        assertEquals(140,directedRunway.getLDA());
        logger.info("LDA verified");

        logger.info("Expected DT: 90");
        assertEquals(90,directedRunway.getDisplacedThreshold());
        logger.info("DT verified");

        logger.info("Expected Stopway: 80");
        assertEquals(80,directedRunway.getStopway());
        logger.info("Stopway verified");

        logger.info("Expected Clearway: 50");
        assertEquals(50,directedRunway.getClearway());
        logger.info("Clearway verified");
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