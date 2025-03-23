package com.softwarecoursework;

import java.io.FileOutputStream;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;

import com.itextpdf.text.*;
import com.itextpdf.text.pdf.BaseFont;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;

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

    public static void generatePDF(String time, String TODA, String TORA, String ASDA, String LDA) {
        try {
            System.out.println("Generating PDF");
            Document document = new Document();
            PdfWriter.getInstance(document, new FileOutputStream(FILE));
            document.open();
            addTitlePage(document, time);
            addCalculationsPage(document, TODA, TORA, ASDA, LDA);
            document.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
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

        document.add(content);
        document.newPage();
    }

    private static void addEmptyLine(Paragraph paragraph, int number) {
        for (int i = 0; i < number; i++) {
            paragraph.add(new Paragraph(" "));
        }
    }


}
