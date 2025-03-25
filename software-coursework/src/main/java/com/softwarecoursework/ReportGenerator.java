package com.softwarecoursework;

import com.itextpdf.text.DocumentException;
import com.softwarecoursework.Model.DirectedRunway;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.TableView;

import java.io.IOException;

public class ReportGenerator {

    public static void main(String[] args) {
        Platform.startup(() -> {});
        try {
            // Sample data (replace with your actual data)
            ObservableList<DirectedRunway> originalValues = FXCollections.observableArrayList(
                    new DirectedRunway("Airport1", "Runway1", 1, "L", 1000, 1100, 1200, 900, 50, 100, 150),
                    new DirectedRunway("Airport2", "Runway2", 2, "R", 1500, 1600, 1700, 1400, 100, 200, 250)
            );

            ObservableList<DirectedRunway> recalcValues = FXCollections.observableArrayList(
                    new DirectedRunway("Airport1", "Runway1", 1, "L", 900, 1000, 1100, 800, 50, 100, 150),
                    new DirectedRunway("Airport2", "Runway2", 2, "R", 1400, 1500, 1600, 1300, 100, 200, 250)
            );

            // Create dummy TableViews (replace with your actual TableViews)
            TableView<DirectedRunway> originalValuesTable = new TableView<>();
            originalValuesTable.setItems(originalValues);

            TableView<DirectedRunway> recalcValuesTable = new TableView<>();
            recalcValuesTable.setItems(recalcValues);

            // Generate the DOCX report
            ReportDOCX.generateDOCX(
                    "Monday 1st January 2024 12:00PM", // Time
                    "1200", // TODA
                    "1100", // TORA
                    "1300", // ASDA
                    "1000", // LDA
                    originalValuesTable,
                    recalcValuesTable,
                    "Obstacle", // Obstacle
                    "Airport", // Airport
                    true // isObstacle
            );

            System.out.println("DOCX report generated successfully!");

        } catch (IOException | DocumentException e) {
            System.err.println("Error generating DOCX report: " + e.getMessage());
            e.printStackTrace();
        } catch (IllegalArgumentException e){
            System.err.println("Error invalid input: " + e.getMessage());
            e.printStackTrace();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
