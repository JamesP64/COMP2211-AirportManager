package com.softwarecoursework;

import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.pdf.PdfWriter;
import org.apache.poi.openxml4j.exceptions.InvalidFormatException;
import org.apache.poi.util.Units;
import org.apache.poi.xwpf.usermodel.XWPFDocument;
import org.apache.poi.xwpf.usermodel.XWPFParagraph;
import org.apache.poi.xwpf.usermodel.XWPFTable;
import org.apache.poi.xwpf.usermodel.XWPFTableRow;
import com.softwarecoursework.Model.DirectedRunway;
import javafx.scene.control.TableView;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;
import java.util.regex.Pattern;
import java.io.*;
import java.util.*;
import org.apache.poi.util.IOUtils;
import org.apache.poi.xwpf.usermodel.*;

public class ReportDOCX {

    static XWPFDocument document;

    public static void generateDOCX(String time, String TODA, String TORA, String ASDA, String LDA, TableView<DirectedRunway> originalValuesTable, TableView<DirectedRunway> recalcValuesTable, String obstacle, String airport, Boolean isObstacle) throws IOException {

        if (!validateTime(time)) {
            throw new IllegalArgumentException("Time format invalid");
        }

        try {
            System.out.println("Generating DOCX");
            document = new XWPFDocument();
            addTitlePage(document, time);
            if (isObstacle) {
                addCalculationsPage(document, TODA, TORA, ASDA, LDA);
            }
            addTablePage(document,originalValuesTable,recalcValuesTable, obstacle, airport);

            // Save the document
            FileOutputStream out = new FileOutputStream("report.docx");
            document.write(out);
            out.close();
            document.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void addTitlePage(XWPFDocument document, String time) throws DocumentException, IOException, InvalidFormatException {
        //Images
        XWPFParagraph par = document.createParagraph();
        XWPFRun run = par.createRun();

        File image1 = new File("src/main/resources/Images/ReportStyleTriangles.png");
        FileInputStream image1Data = new FileInputStream(image1);
        int image1Type = XWPFDocument.PICTURE_TYPE_JPEG;
        String image1FileName = image1.getName();
        int image1Width = 400;
        int image1Height = 400;
        run.addPicture(image1Data, image1Type, image1FileName,
                Units.toEMU(image1Width),
                Units.toEMU(image1Height));


        // Add title and other text
        XWPFParagraph title = document.createParagraph();
        title.createRun().setText("Airport Runway Redeclaration Report");

        XWPFParagraph timePara = document.createParagraph();
        timePara.createRun().setText(time);

        XWPFParagraph paragraph = document.createParagraph();
        paragraph.setPageBreak(true);
    }

    private static void addCalculationsPage(XWPFDocument document, String TODA, String TORA, String ASDA, String LDA) throws DocumentException, IOException {
        //Add calculations
        XWPFParagraph calculationsTitle = document.createParagraph();
        calculationsTitle.createRun().setText("Calculations");
        XWPFParagraph todaPara = document.createParagraph();
        todaPara.createRun().setText("TODA: " + TODA);
        XWPFParagraph toraPara = document.createParagraph();
        toraPara.createRun().setText("TORA: " + TORA);
        XWPFParagraph asdaPara = document.createParagraph();
        asdaPara.createRun().setText("ASDA: " + ASDA);
        XWPFParagraph ldaPara = document.createParagraph();
        ldaPara.createRun().setText("LDA: " + LDA);

        XWPFParagraph paragraph = document.createParagraph();
        paragraph.setPageBreak(true);
    }

    private static void addTablePage(XWPFDocument document, TableView<DirectedRunway> originalValuesTable, TableView<DirectedRunway> recalcValuesTable, String obstacle, String airport) throws DocumentException, IOException {
        // Add original values table
        XWPFParagraph originalTableTitle = document.createParagraph();
        originalTableTitle.createRun().setText("Original Values Table");
        XWPFTable originalTable = createTable(document, originalValuesTable.getItems());

        // Add recalculated values table
        XWPFParagraph recalcTableTitle = document.createParagraph();
        recalcTableTitle.createRun().setText("Recalculated Values Table");
        XWPFTable recalcTable = createTable(document, recalcValuesTable.getItems());

        XWPFParagraph paragraph = document.createParagraph();
        paragraph.setPageBreak(true);
    }

    private static XWPFTable createTable(XWPFDocument document, List<DirectedRunway> runways) {
        XWPFTable table = document.createTable();
        XWPFTableRow headerRow = table.getRow(0);
        headerRow.getCell(0).setText("Airport");
        headerRow.addNewTableCell().setText("Runway Name");
        headerRow.addNewTableCell().setText("Num");
        headerRow.addNewTableCell().setText("Let");
        headerRow.addNewTableCell().setText("TORA");
        headerRow.addNewTableCell().setText("TODA");
        headerRow.addNewTableCell().setText("ASDA");
        headerRow.addNewTableCell().setText("LDA");
        headerRow.addNewTableCell().setText("Displace");
        headerRow.addNewTableCell().setText("Stopway");
        headerRow.addNewTableCell().setText("Clearway");

        for (DirectedRunway runway : runways) {
            XWPFTableRow row = table.createRow();
            row.getCell(0).setText(runway.getAirportName());
            row.getCell(1).setText(runway.getRunwayName());
            row.getCell(2).setText(String.valueOf(runway.getRunwayNum()));
            row.getCell(3).setText(runway.getRunwayLet());
            row.getCell(4).setText(String.valueOf(runway.getTORA()));
            row.getCell(5).setText(String.valueOf(runway.getTODA()));
            row.getCell(6).setText(String.valueOf(runway.getASDA()));
            row.getCell(7).setText(String.valueOf(runway.getLDA()));
            row.getCell(8).setText(String.valueOf(runway.getDisplacedThreshold()));
            row.getCell(9).setText(String.valueOf(runway.getStopway()));
            row.getCell(10).setText(String.valueOf(runway.getClearway()));
        }
        return table;
    }

    private static Boolean validateTime(String time) {
        Pattern DATE_PATTERN = Pattern.compile(
                "^(Monday|Tuesday|Wednesday|Thursday|Friday|Saturday|Sunday)\\s"
                        + "(\\d{1,2})(st|nd|rd|th)\\s"
                        + "(January|February|March|April|May|June|July|August|September|October|November|December)\\s"
                        + "(\\d{4})\\s"
                        + "((0?[1-9]|1[0-2]):[0-5][0-9])(AM|PM)$"
        );
        return DATE_PATTERN.matcher(time).matches();
    }
}
