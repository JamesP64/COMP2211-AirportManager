package com.softwarecoursework;

import java.io.*;
import java.util.*;

public class View1 implements Observer { // Text-based UI
  private final BufferedReader br;

  public View1(Reader reader) {
    this.br = new BufferedReader(reader);
  }

  public void update(Observable o, Object arg) {
    System.out.println("\n => " + arg);
  }

  public String prompt(String prompt) {
    try {
      System.out.print(prompt);
      return br.readLine();
    } catch (IOException ex) {
      throw new RuntimeException(ex);
    }
  }
}