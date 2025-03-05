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
     * The XML file is expected to have a root element <Scenarios> with multiple <Scenario> elements.
     * Each <Scenario> contains an <Obstacle> element and a <Runways> element with one or more <Runway> elements.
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
                    NodeList obstaclesNodes = scenarioElement.getElementsByTagName("Obstacle");
                    for (int j = 0; j < obstaclesNodes.getLength(); j++) {
                        Node obstacleNode = obstaclesNodes.item(j);
                        if (obstacleNode.getNodeType() == Node.ELEMENT_NODE) {
                            Element obstacleElement = (Element) obstacleNode;
                            String name = obstacleElement.getElementsByTagName("name").item(0).getTextContent();
                            int height = Integer.parseInt(obstacleElement.getElementsByTagName("height").item(0).getTextContent());
                            int leftThresholdDist = Integer.parseInt(obstacleElement.getElementsByTagName("leftThresholdDist").item(0).getTextContent());
                            int rightThresholdDist = Integer.parseInt(obstacleElement.getElementsByTagName("rightThresholdDist").item(0).getTextContent());
                            
                            Obstacle newObstacle = new Obstacle(name, height, leftThresholdDist, rightThresholdDist);
                            obstacles.add(newObstacle);
                        }
                    }

                    // Process Runways for this scenario
                    NodeList runwaysNodes = scenarioElement.getElementsByTagName("Runway");
                    for (int j = 0; j < runwaysNodes.getLength(); j++) {
                        Node runwayNode = runwaysNodes.item(j);
                        if (runwayNode.getNodeType() == Node.ELEMENT_NODE) {
                            Element runwayElement = (Element) runwayNode;
                            String name = runwayElement.getElementsByTagName("name").item(0).getTextContent();
                            int tora = Integer.parseInt(runwayElement.getElementsByTagName("TORA").item(0).getTextContent());
                            int toda = Integer.parseInt(runwayElement.getElementsByTagName("TODA").item(0).getTextContent());
                            int asda = Integer.parseInt(runwayElement.getElementsByTagName("ASDA").item(0).getTextContent());
                            int lda = Integer.parseInt(runwayElement.getElementsByTagName("LDA").item(0).getTextContent());

                            int runwayNum = 0;
                            try {
                                runwayNum = Integer.parseInt(name);
                            } catch (NumberFormatException e) {
                                System.err.println("Unable to parse runway number from name: " + name + ". Defaulting to 0.");
                            }
                            int displaceThresh = 0, stopway = 0, clearway = 0;

                            // Create left and right DirectedRunway objects
                            DirectedRunway leftRunway = new DirectedRunway(runwayNum, "L", tora, toda, asda, lda, displaceThresh, stopway, clearway);
                            DirectedRunway rightRunway = new DirectedRunway(runwayNum, "R", tora, toda, asda, lda, displaceThresh, stopway, clearway);
                            
                            Runway newRunway = new Runway("SomeRunwayName", leftRunway, rightRunway);
                            runways.add(newRunway);
                        }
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
     * an <Obstacle> element, and a <Runways> section that holds both the left and right runway data.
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

                Runway runway = runways.get(i);
                Element runwaysElement = document.createElement("Runways");

                // Left runway
                DirectedRunway leftRunway = runway.getLeftRunway();
                Element runwayElementLeft = document.createElement("Runway");
                Element runwayNameLeft = document.createElement("name");
                runwayNameLeft.appendChild(document.createTextNode(String.valueOf(leftRunway.getRunwayNum()) + leftRunway.getRunwayLet()));
                runwayElementLeft.appendChild(runwayNameLeft);

                Element toraLeft = document.createElement("TORA");
                toraLeft.appendChild(document.createTextNode(String.valueOf(leftRunway.getTORA())));
                runwayElementLeft.appendChild(toraLeft);

                Element todaLeft = document.createElement("TODA");
                todaLeft.appendChild(document.createTextNode(String.valueOf(leftRunway.getTODA())));
                runwayElementLeft.appendChild(todaLeft);

                Element asdaLeft = document.createElement("ASDA");
                asdaLeft.appendChild(document.createTextNode(String.valueOf(leftRunway.getASDA())));
                runwayElementLeft.appendChild(asdaLeft);

                Element ldaLeft = document.createElement("LDA");
                ldaLeft.appendChild(document.createTextNode(String.valueOf(leftRunway.getLDA())));
                runwayElementLeft.appendChild(ldaLeft);

                runwaysElement.appendChild(runwayElementLeft);

                // Right runway
                DirectedRunway rightRunway = runway.getRightRunway();
                Element runwayElementRight = document.createElement("Runway");
                Element runwayNameRight = document.createElement("name");
                runwayNameRight.appendChild(document.createTextNode(String.valueOf(rightRunway.getRunwayNum()) + rightRunway.getRunwayLet()));
                runwayElementRight.appendChild(runwayNameRight);

                Element toraRight = document.createElement("TORA");
                toraRight.appendChild(document.createTextNode(String.valueOf(rightRunway.getTORA())));
                runwayElementRight.appendChild(toraRight);

                Element todaRight = document.createElement("TODA");
                todaRight.appendChild(document.createTextNode(String.valueOf(rightRunway.getTODA())));
                runwayElementRight.appendChild(todaRight);

                Element asdaRight = document.createElement("ASDA");
                asdaRight.appendChild(document.createTextNode(String.valueOf(rightRunway.getASDA())));
                runwayElementRight.appendChild(asdaRight);

                Element ldaRight = document.createElement("LDA");
                ldaRight.appendChild(document.createTextNode(String.valueOf(rightRunway.getLDA())));
                runwayElementRight.appendChild(ldaRight);

                runwaysElement.appendChild(runwayElementRight);

                scenarioElement.appendChild(runwaysElement);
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