package com.softwarecoursework;

import java.io.FileOutputStream;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.List;
import java.util.regex.Pattern;

import com.itextpdf.text.*;
import com.itextpdf.text.pdf.BaseFont;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
import com.softwarecoursework.Model.DirectedRunway;
import com.softwarecoursework.Model.RunwayList;
import javafx.scene.control.TableView;

public class ReportPDF {

    //File path
    private static String FILE = "report.pdf";

    //Fonts
    static String interFontPath = "src/main/resources/Inter-VariableFont_opsz,wght.ttf";
    static BaseFont interBaseFont;

    static {
        try {
            interBaseFont = BaseFont.createFont(interFontPath, BaseFont.IDENTITY_H, BaseFont.EMBEDDED);
        } catch (DocumentException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private static Font titleFont = new Font(interBaseFont, 40, Font.BOLD);
    private static Font subtitleFont = new Font(interBaseFont, 20, Font.BOLD);
    private static Font subtitle2Font = new Font(interBaseFont, 15, Font.BOLD);
    private static Font normalFont = new Font(interBaseFont, 12);

    public ReportPDF() throws DocumentException, IOException {
    }

    public static void generatePDF(String time, String TODA, String TORA, String ASDA, String LDA, TableView<DirectedRunway> originalValuesTable, TableView<DirectedRunway> recalcValuesTable, String obstacle, String airport, Boolean isObstacle, int selectedFormat) {
        if (!validateTime(time)) {
            throw new IllegalArgumentException("Time format invalid");
        }
        
        try {
            System.out.println("Generating PDF");
            Document document = new Document();
            PdfWriter.getInstance(document, new FileOutputStream(FILE));
            document.open();
            addTitlePage(document, time);
            if (isObstacle) {
                addCalculationsPage(document, TODA, TORA, ASDA, LDA);
            }
            addTablePage(document,originalValuesTable,recalcValuesTable, obstacle, airport);

            document.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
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

    private static void addTitlePage(Document document, String time) throws DocumentException, IOException {
        Paragraph preface = new Paragraph();
        addEmptyLine(preface,8);
        preface.add(new Paragraph("Airport Runway Redeclaration Report", titleFont));
        addEmptyLine(preface,1);

        preface.add(new Paragraph("Software Engineering Group Project - COMP 2211", subtitleFont));
        preface.add(new Paragraph("Group 38", subtitleFont));
        addEmptyLine(preface,8);

        preface.add(new Paragraph(time, subtitleFont));
        addEmptyLine(preface,1);

        String image1Path = "src/main/resources/Images/ReportStyleTriangles.png";
        Image image1 = Image.getInstance(image1Path);
        image1.setAbsolutePosition(-40,-60);
        image1.scaleAbsolute(400,400);
        preface.add(image1);

        String image2Path = "src/main/resources/Images/orangeBubble.png";
        Image image2 = Image.getInstance(image2Path);
        image2.setAbsolutePosition(475,-60);
        image2.scaleAbsolute(300,800);
        preface.add(image2);

        String image3Path = "src/main/resources/Images/orangeLine.png";
        Image image3 = Image.getInstance(image3Path);
        image3.setAbsolutePosition(40,660);
        image3.scaleAbsolute(380,5);
        preface.add(image3);


        document.add(preface);
        document.newPage();
    }

    private static void addCalculationsPage(Document document, String TODA, String TORA, String ASDA, String LDA) throws DocumentException, IOException {
        Paragraph content = new Paragraph();

        Paragraph title = new Paragraph("Calculations", subtitleFont);
        title.setAlignment(Element.ALIGN_CENTER);
        content.add(title);
        addEmptyLine(content,1);

        content.add(new Paragraph("TODA:", subtitle2Font));
        Paragraph toda = new Paragraph(TODA, normalFont);
        content.add(toda);

        content.add(new Paragraph("TORA:", subtitle2Font));
        Paragraph tora = new Paragraph(TORA, normalFont);
        content.add(tora);

        content.add(new Paragraph("ASDA:", subtitle2Font));
        Paragraph asda = new Paragraph(ASDA, normalFont);
        content.add(asda);

        content.add(new Paragraph("LDA:", subtitle2Font));
        Paragraph lda = new Paragraph(LDA, normalFont);
        content.add(lda);

        String image1Path = "src/main/resources/Images/ReportStyleTriangles.png";
        Image image1 = Image.getInstance(image1Path);
        image1.setAbsolutePosition(-40,-60);
        image1.scaleAbsolute(400,400);
        content.add(image1);

        document.add(content);
        document.newPage();
    }

    private static void addTablePage(Document document, TableView<DirectedRunway> originalValuesTable, TableView<DirectedRunway> recalcValuesTable, String obstacle, String airport) throws DocumentException, IOException {
        Paragraph content = new Paragraph();

        //Page Title
        Paragraph title = new Paragraph("Tables", subtitleFont);
        title.setAlignment(Element.ALIGN_CENTER);
        content.add(title);
        addEmptyLine(content,1);

        Paragraph obstacleInfo = new Paragraph("Selected obstacle: " + obstacle, subtitle2Font);
        content.add(obstacleInfo);
        Paragraph airportInfo = new Paragraph("Selected airport: " + airport, subtitle2Font);
        content.add(airportInfo);

        //Original values table
        Paragraph tableTitle = new Paragraph("Original Values Table", subtitle2Font);
        content.add(tableTitle);
        addEmptyLine(content,1);
        //Create table
        PdfPTable pdfTable = setupTable();
        //Populate table
        List<DirectedRunway> runwayList = originalValuesTable.getItems();
        for (DirectedRunway runway : runwayList) {
            pdfTable.addCell(runway.getAirportName());
            pdfTable.addCell(runway.getRunwayName());
            pdfTable.addCell(String.valueOf(runway.getRunwayNum()));
            pdfTable.addCell(runway.getRunwayLet());
            pdfTable.addCell(String.valueOf(runway.getTORA()));
            pdfTable.addCell(String.valueOf(runway.getTODA()));
            pdfTable.addCell(String.valueOf(runway.getASDA()));
            pdfTable.addCell(String.valueOf(runway.getLDA()));
            pdfTable.addCell(String.valueOf(runway.getDisplacedThreshold()));
            pdfTable.addCell(String.valueOf(runway.getStopway()));
            pdfTable.addCell(String.valueOf(runway.getClearway()));
        }
        content.add(pdfTable);
        addEmptyLine(content,1);

        //Recalc values table
        Paragraph recalcTableTitle = new Paragraph("Recalculated Values Table", subtitle2Font);
        content.add(recalcTableTitle);
        addEmptyLine(content,1);
        //Create table
        PdfPTable recalcPDFTable = setupTable();
        //Populate table
        List<DirectedRunway> recalcRunwayList = recalcValuesTable.getItems();
        for (DirectedRunway runway : recalcRunwayList) {
            recalcPDFTable.addCell(runway.getAirportName());
            recalcPDFTable.addCell(runway.getRunwayName());
            recalcPDFTable.addCell(String.valueOf(runway.getRunwayNum()));
            recalcPDFTable.addCell(runway.getRunwayLet());
            recalcPDFTable.addCell(String.valueOf(runway.getTORA()));
            recalcPDFTable.addCell(String.valueOf(runway.getTODA()));
            recalcPDFTable.addCell(String.valueOf(runway.getASDA()));
            recalcPDFTable.addCell(String.valueOf(runway.getLDA()));
            recalcPDFTable.addCell(String.valueOf(runway.getDisplacedThreshold()));
            recalcPDFTable.addCell(String.valueOf(runway.getStopway()));
            recalcPDFTable.addCell(String.valueOf(runway.getClearway()));
        }
        content.add(recalcPDFTable);

        String image1Path = "src/main/resources/Images/ReportStyleTriangles.png";
        Image image1 = Image.getInstance(image1Path);
        image1.setAbsolutePosition(-40,-60);
        image1.scaleAbsolute(400,400);
        content.add(image1);

        document.add(content);
        document.newPage();
    }

    private static PdfPTable setupTable() {
        float[] columnWidths = {1.5f, 1.4f, 0.8f, 0.8f, 1.1f, 1.1f, 1.1f, 1.1f, 1.3f, 1.4f, 1.4f};
        PdfPTable pdfTable = new PdfPTable(columnWidths);
        pdfTable.addCell("Airport");
        pdfTable.addCell("Runway Name");
        pdfTable.addCell("Num");
        pdfTable.addCell("Let");
        pdfTable.addCell("TORA");
        pdfTable.addCell("TODA");
        pdfTable.addCell("ASDA");
        pdfTable.addCell("LDA");
        pdfTable.addCell("Displace");
        pdfTable.addCell("Stopway");
        pdfTable.addCell("Clearway");
        pdfTable.setWidthPercentage(97);
        return pdfTable;
    }

    private static void addEmptyLine(Paragraph paragraph, int number) {
        for (int i = 0; i < number; i++) {
            paragraph.add(new Paragraph(" "));
        }
    }


}
