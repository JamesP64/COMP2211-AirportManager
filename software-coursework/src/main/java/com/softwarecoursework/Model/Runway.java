package com.softwarecoursework.Model;

// This class holds the information for a given runway so that it can be used in calculations
public class Runway 
{
    private String name; // Holds the name of the runway so that it can be referenced
    private DirectedRunway leftRunway, rightRunway; // Holds the two directed runways associated with this physical runway

    // Constructor for the runway class
    public Runway(String name,DirectedRunway leftRunway, DirectedRunway rightRunway)
    {
      this.name = name;
      this.leftRunway = leftRunway;
      this.rightRunway = rightRunway;
    }

  public String getName() {
    return name;
  }

  // Get the left runway
    public DirectedRunway getLeftRunway() { return leftRunway; }

    // Get the right runway
    public DirectedRunway getRightRunway() { return rightRunway; }
    
}
