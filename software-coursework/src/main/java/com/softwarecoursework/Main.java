package com.softwarecoursework;

public class Main 
{
    public static void main(String[] args) 
    {
        System.out.println("Hello world!");

        Runway heathrow = new Runway(9, "L", 3902, 3902, 3902, 3595, 306);

        System.out.println("Runway Designator is: " + heathrow.getRunwayDesignator());
    }
}