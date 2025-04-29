package com.softwarecoursework.Model;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

// This class stores the airport into a List so that users are able to select different runways
public class AirportList {

    private static AirportList instance;
    private final ObservableList<Airport> airportList;

    public AirportList(List<Airport> airportList) {
        this.airportList = FXCollections.observableArrayList(airportList);
    }

    public static AirportList getInstance() {
        if (instance == null) {
            try {
                Airport heathrow = new Airport("Heathrow", "London", 51.4680, 0.4551);
                Airport gatwick = new Airport("Gatwick", "London", 51.1537, 0.1821);

                instance = new AirportList(new ArrayList<>(List.of(heathrow, gatwick)));
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
        return instance;
    }

    public void addAirport(Airport airport) throws IOException {
        for (Airport ap : airportList) {
            System.out.println(ap.getName());
            if (ap.getName().equals(airport.getName())) {
                throw new IOException("Airport already exists: " + airport.getName());
            }
        }
        System.out.println(airport.getName());
        airportList.add(airport);
    }

    public ObservableList<Airport> getAirports() {
        return airportList;
    }

    public Airport getAirport(String airportName) {
        for (Airport airport : airportList) {
            if (airport.getName().equals(airportName)) {
                return airport;
            }
        }
        return null;
    }

    public boolean isEmpty() {
        return airportList.isEmpty();
    }

    public void removeAirport(Airport airport) {
        if (airportList.isEmpty()){
            throw new IllegalArgumentException("Airport list is empty");
        } else if (airportList.contains(airport)) {
            System.out.println("Airport removed from list");
            airportList.remove(airport);
        } else {
            throw new IllegalArgumentException("Airport does not exist");
        }
    }

    public ArrayList<String> getAirportList() {
        ArrayList<String> airportList = new ArrayList<>();
        for (Airport airport : this.airportList) {
            String airportName = airport.getName();
            if (!airportList.contains(airportName)) {
                airportList.add(airportName);
            }
        }
        return airportList;
    }

    public void clear() {
        airportList.clear();
    }
}
