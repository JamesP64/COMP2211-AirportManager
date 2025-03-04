package com.softwarecoursework;

import java.io.*;
import java.util.*;

public class View1 implements Observer { // Text-based UI
  private final BufferedReader br;

  public View1(Reader reader) {
    this.br = new BufferedReader(reader);
  }

  //Given a string (or other object) will print a response
  public void update(Observable o, Object arg) {
    System.out.println("\n => " + arg);
  }

  //Given a String, View will print out to Commandline and then expect to receive input from Commandline
  public String prompt(String prompt) {
    try {
      System.out.print(prompt);
      return br.readLine();
    } catch (IOException ex) {
      throw new RuntimeException(ex);
    }
  }
}