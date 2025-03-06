package com.softwarecoursework.Utils;

import com.softwarecoursework.Model.DirectedRunway;
import com.softwarecoursework.Model.Obstacle;
import com.softwarecoursework.Model.Runway;
import org.w3c.dom.*;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import java.io.File;
import java.util.List;

/**
 * Utility class for importing and exporting obstacles and runways from/to XML.
 */
public class ImportExportUtils {

    /**
     * Imports obstacles and runways from an XML file.
     * Supports both the new unified structure and the old structure.
     *
     * @param xmlFile   the XML file to import from.
     * @param obstacles the list to populate with imported obstacles.
     * @param runways   the list to populate with imported runways.
     */
    public static void importObstaclesAndRunways(File xmlFile, List<Obstacle> obstacles, List<Runway> runways) {
        try {
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document document = builder.parse(xmlFile);
            document.getDocumentElement().normalize();

            // Get all Scenario nodes from the XML document
            NodeList scenarioList = document.getElementsByTagName("Scenario");
            for (int i = 0; i < scenarioList.getLength(); i++) {
                Node scenarioNode = scenarioList.item(i);
                if (scenarioNode.getNodeType() == Node.ELEMENT_NODE) {
                    Element scenarioElement = (Element) scenarioNode;

                    // Process Obstacle for this scenario
                    NodeList obstacleNodes = scenarioElement.getElementsByTagName("Obstacle");
                    if (obstacleNodes.getLength() > 0) {
                        Element obstacleElement = (Element) obstacleNodes.item(0);
                        String obsName = obstacleElement.getElementsByTagName("name").item(0).getTextContent();
                        int height = Integer.parseInt(obstacleElement.getElementsByTagName("height").item(0).getTextContent());
                        int leftThresholdDist = Integer.parseInt(obstacleElement.getElementsByTagName("leftThresholdDist").item(0).getTextContent());
                        int rightThresholdDist = Integer.parseInt(obstacleElement.getElementsByTagName("rightThresholdDist").item(0).getTextContent());
                        Obstacle newObstacle = new Obstacle(obsName, height, leftThresholdDist, rightThresholdDist);
                        obstacles.add(newObstacle);
                    }

                    // Process Runway for this scenario
                    // First, try to get unified structure: one <Runway> node inside <Scenario>
                    NodeList runwayNodeList = scenarioElement.getElementsByTagName("Runway");
                    if (runwayNodeList.getLength() == 1) {
                        Element runwayElement = (Element) runwayNodeList.item(0);
                        // Expect unified structure: <Runway> contains <name>, <LeftRunway>, <RightRunway>
                        String runwayName = "";
                        NodeList nameNodes = runwayElement.getElementsByTagName("name");
                        if (nameNodes.getLength() > 0) {
                            runwayName = nameNodes.item(0).getTextContent();
                        } else {
                            runwayName = "Unknown";
                        }
                        // Process LeftRunway
                        Element leftRunwayElement = (Element) runwayElement.getElementsByTagName("LeftRunway").item(0);
                        int toraLeft = Integer.parseInt(leftRunwayElement.getElementsByTagName("TORA").item(0).getTextContent());
                        int todaLeft = Integer.parseInt(leftRunwayElement.getElementsByTagName("TODA").item(0).getTextContent());
                        int asdaLeft = Integer.parseInt(leftRunwayElement.getElementsByTagName("ASDA").item(0).getTextContent());
                        int ldaLeft = Integer.parseInt(leftRunwayElement.getElementsByTagName("LDA").item(0).getTextContent());

                        // Process RightRunway
                        Element rightRunwayElement = (Element) runwayElement.getElementsByTagName("RightRunway").item(0);
                        int toraRight = Integer.parseInt(rightRunwayElement.getElementsByTagName("TORA").item(0).getTextContent());
                        int todaRight = Integer.parseInt(rightRunwayElement.getElementsByTagName("TODA").item(0).getTextContent());
                        int asdaRight = Integer.parseInt(rightRunwayElement.getElementsByTagName("ASDA").item(0).getTextContent());
                        int ldaRight = Integer.parseInt(rightRunwayElement.getElementsByTagName("LDA").item(0).getTextContent());

                        // Extract runway number from runwayName (assuming it contains a number, e.g., "09/27")
                        String numericPart = runwayName.replaceAll("[^0-9]", "");
                        int runwayNum = 0;
                        try {
                            runwayNum = Integer.parseInt(numericPart);
                        } catch (NumberFormatException e) {
                            System.err.println("Unable to parse runway number from name: " + runwayName + ". Defaulting to 0.");
                        }
                        // Create DirectedRunway objects for left and right:
                        DirectedRunway leftRunway = new DirectedRunway(runwayNum, "L", toraLeft, todaLeft, asdaLeft, ldaLeft, 0, 0, 0);
                        DirectedRunway rightRunway = new DirectedRunway(runwayNum, "R", toraRight, todaRight, asdaRight, ldaRight, 0, 0, 0);
                        Runway newRunway = new Runway(runwayName, leftRunway, rightRunway);
                        runways.add(newRunway);
                    } else if (runwayNodeList.getLength() == 2) {
                        // Old structure: two separate <Runway> nodes. Merge them.
                        Element leftRunwayElement = (Element) runwayNodeList.item(0);
                        Element rightRunwayElement = (Element) runwayNodeList.item(1);
                        
                        String leftName = leftRunwayElement.getElementsByTagName("name").item(0).getTextContent();
                        String rightName = rightRunwayElement.getElementsByTagName("name").item(0).getTextContent();
                        
                        // Use leftName to extract runway number
                        String numericPart = leftName.replaceAll("[^0-9]", "");
                        int runwayNum = 0;
                        try {
                            runwayNum = Integer.parseInt(numericPart);
                        } catch (NumberFormatException e) {
                            System.err.println("Unable to parse runway number from name: " + leftName + ". Defaulting to 0.");
                        }
                        
                        int toraLeft = Integer.parseInt(leftRunwayElement.getElementsByTagName("TORA").item(0).getTextContent());
                        int todaLeft = Integer.parseInt(leftRunwayElement.getElementsByTagName("TODA").item(0).getTextContent());
                        int asdaLeft = Integer.parseInt(leftRunwayElement.getElementsByTagName("ASDA").item(0).getTextContent());
                        int ldaLeft = Integer.parseInt(leftRunwayElement.getElementsByTagName("LDA").item(0).getTextContent());
                        
                        int toraRight = Integer.parseInt(rightRunwayElement.getElementsByTagName("TORA").item(0).getTextContent());
                        int todaRight = Integer.parseInt(rightRunwayElement.getElementsByTagName("TODA").item(0).getTextContent());
                        int asdaRight = Integer.parseInt(rightRunwayElement.getElementsByTagName("ASDA").item(0).getTextContent());
                        int ldaRight = Integer.parseInt(rightRunwayElement.getElementsByTagName("LDA").item(0).getTextContent());
                        
                        DirectedRunway leftRunway = new DirectedRunway(runwayNum, "L", toraLeft, todaLeft, asdaLeft, ldaLeft, 0, 0, 0);
                        DirectedRunway rightRunway = new DirectedRunway(runwayNum, "R", toraRight, todaRight, asdaRight, ldaRight, 0, 0, 0);
                        // Combine the two names into one physical runway name
                        String combinedName = leftName + "/" + rightName;
                        Runway newRunway = new Runway(combinedName, leftRunway, rightRunway);
                        runways.add(newRunway);
                    }
                }
            }
            System.out.println("Import completed successfully!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Exports obstacles and runways to an XML file.
     * The exported XML structure has a root element "Scenarios", where each <Scenario> element contains a description,
     * an <Obstacle> element, and a single <Runway> element that holds both the left and right runway data.
     *
     * @param outputFile the XML file to export to.
     * @param obstacles  the list of obstacles to export.
     * @param runways    the list of runways to export.
     */
    public static void exportObstaclesAndRunways(File outputFile, List<Obstacle> obstacles, List<Runway> runways) {
        try {
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document document = builder.newDocument();

            Element root = document.createElement("Scenarios");
            document.appendChild(root);

            int numScenarios = Math.min(obstacles.size(), runways.size());
            for (int i = 0; i < numScenarios; i++) {
                Element scenarioElement = document.createElement("Scenario");
                scenarioElement.setAttribute("id", String.valueOf(i + 1));

                Element description = document.createElement("Description");
                description.setTextContent("Scenario " + (i + 1));
                scenarioElement.appendChild(description);

                Obstacle obstacle = obstacles.get(i);
                Element obstacleElement = document.createElement("Obstacle");

                Element name = document.createElement("name");
                name.appendChild(document.createTextNode(obstacle.getName()));
                obstacleElement.appendChild(name);

                Element height = document.createElement("height");
                height.appendChild(document.createTextNode(String.valueOf(obstacle.getHeight())));
                obstacleElement.appendChild(height);

                Element leftThresholdDist = document.createElement("leftThresholdDist");
                leftThresholdDist.appendChild(document.createTextNode(String.valueOf(obstacle.getLeftThresholdDistance())));
                obstacleElement.appendChild(leftThresholdDist);

                Element rightThresholdDist = document.createElement("rightThresholdDist");
                rightThresholdDist.appendChild(document.createTextNode(String.valueOf(obstacle.getRightThresholdDistance())));
                obstacleElement.appendChild(rightThresholdDist);

                scenarioElement.appendChild(obstacleElement);

                // Create a unified Runway element
                Runway runway = runways.get(i);
                Element runwayElement = document.createElement("Runway");

                // Write physical runway name
                Element runwayName = document.createElement("name");
                runwayName.appendChild(document.createTextNode(runway.getName()));
                runwayElement.appendChild(runwayName);

                // LeftRunway sub-element
                Element leftRunwayElement = document.createElement("LeftRunway");
                DirectedRunway leftRunway = runway.getLeftRunway();
                Element toraLeft = document.createElement("TORA");
                toraLeft.appendChild(document.createTextNode(String.valueOf(leftRunway.getTORA())));
                leftRunwayElement.appendChild(toraLeft);
                Element todaLeft = document.createElement("TODA");
                todaLeft.appendChild(document.createTextNode(String.valueOf(leftRunway.getTODA())));
                leftRunwayElement.appendChild(todaLeft);
                Element asdaLeft = document.createElement("ASDA");
                asdaLeft.appendChild(document.createTextNode(String.valueOf(leftRunway.getASDA())));
                leftRunwayElement.appendChild(asdaLeft);
                Element ldaLeft = document.createElement("LDA");
                ldaLeft.appendChild(document.createTextNode(String.valueOf(leftRunway.getLDA())));
                leftRunwayElement.appendChild(ldaLeft);
                runwayElement.appendChild(leftRunwayElement);

                // RightRunway sub-element
                Element rightRunwayElement = document.createElement("RightRunway");
                DirectedRunway rightRunway = runway.getRightRunway();
                Element toraRight = document.createElement("TORA");
                toraRight.appendChild(document.createTextNode(String.valueOf(rightRunway.getTORA())));
                rightRunwayElement.appendChild(toraRight);
                Element todaRight = document.createElement("TODA");
                todaRight.appendChild(document.createTextNode(String.valueOf(rightRunway.getTODA())));
                rightRunwayElement.appendChild(todaRight);
                Element asdaRight = document.createElement("ASDA");
                asdaRight.appendChild(document.createTextNode(String.valueOf(rightRunway.getASDA())));
                rightRunwayElement.appendChild(asdaRight);
                Element ldaRight = document.createElement("LDA");
                ldaRight.appendChild(document.createTextNode(String.valueOf(rightRunway.getLDA())));
                rightRunwayElement.appendChild(ldaRight);
                runwayElement.appendChild(rightRunwayElement);

                scenarioElement.appendChild(runwayElement);
                root.appendChild(scenarioElement);
            }

            TransformerFactory transformerFactory = TransformerFactory.newInstance();
            Transformer transformer = transformerFactory.newTransformer();
            DOMSource source = new DOMSource(document);
            StreamResult result = new StreamResult(outputFile);
            transformer.transform(source, result);

            System.out.println("Export completed successfully!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}