package com.softwarecoursework.Model;

import com.softwarecoursework.ReportPDF;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.scene.control.TableView;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.File;

import static org.junit.jupiter.api.Assertions.*;

public class ReportPDFTest {
    private final String testFile = "report.pdf";
    private TableView<DirectedRunway> originalValuesTable;
    private TableView<DirectedRunway> recalcValuesTable;
    private String testTODA;
    private String testTORA;
    private String testASDA;
    private String testLDA;

    @BeforeAll
    static void javaFXSetUP() {
        Platform.startup(() -> {});
    }

    @BeforeEach
    void setUp() {
        originalValuesTable = new TableView<>(FXCollections.observableArrayList());
        recalcValuesTable = new TableView<>(FXCollections.observableArrayList());
        testTODA = "9R\n" +
                "TODA = (R) TORA\n" +
                " = 123\n" +
                "27L\n" +
                "TODA = (R) TORA + CLEARWAY\n" +
                " = 345 + 345\n" +
                " = 345\n";

        testTORA = "9R\n" +
                "TORA = Distance From Threshold + Displaced Threshold - TOCS - Strip End\n" +
                " = 3203 + 123 - 750 - 60\n" +
                " = 123\n" +
                "27L\n" +
                "TORA = Original TORA - Blast Protection - Distance from Threshold - Displaced Threshold\n" +
                " = 345 - 300 - 150 - 345\n" +
                " = 345";

        testASDA = "9R\n" +
                "ASDA = (R) TORA\n" +
                " = 123\n" +
                "27L\n" +
                "ASDA = (R) TORA + STOPWAY\n" +
                " = 345 + 345\n" +
                " = 345\n";

        testLDA = "9R\n" +
                "LDA = Distance From Threshold - RESA - Strip End\n" +
                " = 3203 - 240 - 60\n" +
                " = 123\n" +
                "27L\n" +
                "LDA = Original LDA - Distance From Threshold - Strip End - ALS\n" +
                " = 345 - 150 - 60 - 750\n" +
                " = 345";
    }

    @Test
    void testGeneratePDF_CreatesFileSuccessfully() {
        System.out.println("Generating a new PDF...");
        assertDoesNotThrow(() -> ReportPDF.generatePDF("Tuesday 25th March 2025 12:40PM", testTODA, testTORA, testASDA, testLDA, originalValuesTable, recalcValuesTable, "Obstacle1", "Airport1", true, 1));

        File file = new File(testFile);
        assertTrue(file.exists(), "PDF file was not created");
        assertTrue(file.length() > 0, "Generated PDF file is empty");
        System.out.println("PDF created successfully");
    }

    @Test
    void testGeneratePDF_invalidTime()  {
        System.out.println("Generating a new PDF with invalid time format...");

        String invalidTime = "March 25th 2025 12:40PM";

        assertThrows(IllegalArgumentException.class, () ->
                ReportPDF.generatePDF(invalidTime, "testTODA", "testTORA", "testASDA", "testLDA", null, null, "Obstacle1", "Airport1", true, 1)
        );
        System.out.println("Illegal Argument Exception successfully thrown");
    }
}
