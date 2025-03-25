package com.softwarecoursework.Utils;

import com.softwarecoursework.Model.DirectedRunway;
import com.softwarecoursework.Model.Obstacle;
import com.softwarecoursework.Model.Runway;
import org.w3c.dom.*;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/**
 * Utility class for importing/exporting obstacles and runways with full field preservation
 */
public class ImportExportUtils {

    private static String exportDirectory;
    /**
     * Exports all obstacles and runways to XML with complete field data
     * @param outputFile Target XML file
     * @param obstacles List of obstacles
     * @param runways List of runways
     */
    public static void exportObstaclesAndRunways(File outputFile, List<Obstacle> obstacles, List<Runway> runways) {
        try {
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document doc = builder.newDocument();

            // Root element
            Element root = doc.createElement("AirportData");
            doc.appendChild(root);

            // 1. Export Obstacles
            Element obstaclesElem = doc.createElement("Obstacles");
            for (Obstacle obs : obstacles) {
                Element obsElem = doc.createElement("Obstacle");
                
                createTextElement(doc, obsElem, "name", obs.getName());
                createTextElement(doc, obsElem, "height", String.valueOf(obs.getHeight()));
                createTextElement(doc, obsElem, "leftThresholdDist", String.valueOf(obs.getLeftThresholdDistance()));
                createTextElement(doc, obsElem, "rightThresholdDist", String.valueOf(obs.getRightThresholdDistance()));
                createTextElement(doc, obsElem, "centrelineDist", String.valueOf(obs.getCentreLineDistance()));
                
                obstaclesElem.appendChild(obsElem);
            }
            root.appendChild(obstaclesElem);

            // 2. Export Runways
            Element runwaysElem = doc.createElement("Runways");
            for (Runway rwy : runways) {
                Element rwyElem = doc.createElement("Runway");
                
                // Runway name
                createTextElement(doc, rwyElem, "name", rwy.getName());
                
                // Left directed runway
                DirectedRunway left = rwy.getLeftRunway();
                Element leftElem = createDirectedRunwayElement(doc, left, "LeftRunway");
                rwyElem.appendChild(leftElem);
                
                // Right directed runway
                DirectedRunway right = rwy.getRightRunway();
                Element rightElem = createDirectedRunwayElement(doc, right, "RightRunway");
                rwyElem.appendChild(rightElem);
                
                runwaysElem.appendChild(rwyElem);
            }
            root.appendChild(runwaysElem);

            // Write to file
            Transformer transformer = TransformerFactory.newInstance().newTransformer();
            transformer.setOutputProperty(OutputKeys.INDENT, "yes");
            transformer.setOutputProperty("{http://xml.apache.org/xslt}indent-amount", "4");
            transformer.setOutputProperty(OutputKeys.ENCODING, "UTF-8");
            transformer.transform(new DOMSource(doc), new StreamResult(outputFile));
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    
    // Creates a directed runway XML element with full parameters
     
    private static Element createDirectedRunwayElement(Document doc, DirectedRunway dr, String tagName) {
        Element elem = doc.createElement(tagName);

        createTextElement(doc, elem, "airportName", dr.getAirportName());
        createTextElement(doc, elem, "runwayNum", String.valueOf(dr.getRunwayNum()));
        createTextElement(doc, elem, "runwayLet", dr.getRunwayLet());
        createTextElement(doc, elem, "TORA", String.valueOf(dr.getTORA()));
        createTextElement(doc, elem, "TODA", String.valueOf(dr.getTODA()));
        createTextElement(doc, elem, "ASDA", String.valueOf(dr.getASDA()));
        createTextElement(doc, elem, "LDA", String.valueOf(dr.getLDA()));
        createTextElement(doc, elem, "displaceThresh", String.valueOf(dr.getDisplacedThreshold()));
        createTextElement(doc, elem, "stopway", String.valueOf(dr.getStopway()));
        createTextElement(doc, elem, "clearway", String.valueOf(dr.getClearway()));
        
        return elem;
    }

    
    //Creates a text node element
     
    private static void createTextElement(Document doc, Element parent, String name, String value) {
        Element elem = doc.createElement(name);
        elem.appendChild(doc.createTextNode(value));
        parent.appendChild(elem);
    }


    /**
     * Imports obstacles and runways from XML and appends to existing lists
     * @param xmlFile Source XML file
     * @param obstacles Target obstacle list (will be modified)
     * @param runways Target runway list (will be modified)
     */
    public static void importObstaclesAndRunways(File xmlFile, List<Obstacle> obstacles, List<Runway> runways) {
        try {
            Document doc = DocumentBuilderFactory.newInstance()
                    .newDocumentBuilder().parse(xmlFile);
            doc.getDocumentElement().normalize();

            // Clear the provided lists to avoid duplicate data
            obstacles.clear();
            runways.clear();

            // Parse Obstacles
            NodeList obsNodes = doc.getElementsByTagName("Obstacle");
            for (int i = 0; i < obsNodes.getLength(); i++) {
                Element obsElem = (Element) obsNodes.item(i);
                Obstacle obs = parseObstacle(obsElem);
                obstacles.add(obs);
            }

            // Parse Runways
            NodeList rwyNodes = doc.getElementsByTagName("Runway");
            for (int i = 0; i < rwyNodes.getLength(); i++) {
                Element rwyElem = (Element) rwyNodes.item(i);
                Runway rwy = parseRunway(rwyElem);
                runways.add(rwy);
            }
        } catch (Exception e) {
            throw new RuntimeException("XML parsing failed: " + e.getMessage(), e);
        }
    }

    
    //Parses an Obstacle from XML element
     
    private static Obstacle parseObstacle(Element elem) throws Exception {
        String name = getTextContent(elem, "name");
        int height = Integer.parseInt(getTextContent(elem, "height"));
        int leftDist = Integer.parseInt(getTextContent(elem, "leftThresholdDist"));
        int rightDist = Integer.parseInt(getTextContent(elem, "rightThresholdDist"));
        int centreline = Integer.parseInt(getTextContent(elem, "centrelineDist"));
        return new Obstacle(name, height, leftDist, rightDist,centreline);
    }

    
    //Parses a Runway from XML element
     
    private static Runway parseRunway(Element elem) throws Exception {
        String name = getTextContent(elem, "name");
        
        // Parse left runway
        Element leftElem = (Element) elem.getElementsByTagName("LeftRunway").item(0);
        DirectedRunway left = parseDirectedRunway(leftElem);
        
        // Parse right runway
        Element rightElem = (Element) elem.getElementsByTagName("RightRunway").item(0);
        DirectedRunway right = parseDirectedRunway(rightElem);
        
        return new Runway(name, left, right); //TODO: will need to change so that xml file can accept airportname and also export an airport name
    }

    
    //Parses a DirectedRunway from XML element
     
    private static DirectedRunway parseDirectedRunway(Element elem) throws Exception {
        String airportName = getTextContent(elem, "airportName");
        int num = Integer.parseInt(getTextContent(elem, "runwayNum"));
        String let = getTextContent(elem, "runwayLet");
        int tora = Integer.parseInt(getTextContent(elem, "TORA"));
        int toda = Integer.parseInt(getTextContent(elem, "TODA"));
        int asda = Integer.parseInt(getTextContent(elem, "ASDA"));
        int lda = Integer.parseInt(getTextContent(elem, "LDA"));
        int displace = Integer.parseInt(getTextContent(elem, "displaceThresh"));
        int stopway = Integer.parseInt(getTextContent(elem, "stopway"));
        int clearway = Integer.parseInt(getTextContent(elem, "clearway"));
        
        return new DirectedRunway(airportName,num+let,num, let, tora, toda, asda, lda, displace, stopway, clearway);
    }

    
    //Safely get text content from XML element
     
    private static String getTextContent(Element parent, String tagName) {
        NodeList nodes = parent.getElementsByTagName(tagName);
        if (nodes.getLength() == 0) return "";
        return nodes.item(0).getTextContent();
    }

    // Set export directory
    public static void setExportDirectory(String path) {
        exportDirectory = path;
    }

    public static void exportRunways(List<Runway> runways) {
        if (exportDirectory == null) {
            throw new IllegalStateException("Please set the export directory first!");
        }
        // Generate a timestamped filename to avoid overwriting
        String fileName = "runways_export_" + System.currentTimeMillis() + ".xml";
        File outputFile = new File(exportDirectory + File.separator + fileName);
        exportObstaclesAndRunways(outputFile, new ArrayList<>(), runways);
    }

    public static void exportObstacles(List<Obstacle> obstacles) {
        if (exportDirectory == null) {
            throw new IllegalStateException("Please set the export directory first!");
        }
        String fileName = "obstacles_export_" + System.currentTimeMillis() + ".xml";
        File outputFile = new File(exportDirectory + File.separator + fileName);
        exportObstaclesAndRunways(outputFile, obstacles, new ArrayList<>()); // Export obstacles only
    }
}