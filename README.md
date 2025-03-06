# Software Engineering Group Project

Cuurent project: Runway Project

To run program:
    Use java -jar <file> and not through maven as there is no GUI present

To use:
    there is 4 possible commands and actions
        - Calculate <obstacleName> <runwayName>
            - Will calculate the new TORA,TODA,LDA and ASDA and display the breakdown to the user
        - Comparison <obstacleName> <runwayName>
            - Similar to Calculate but will show a comparison between the original values and new values
        - Obstacle <obstacleName> <height> <leftThresholdDist> <rightThresholdDist> 
            - Will add an obstacle to the Obstacle list to be used in Calculate and Comparison
        - Runway <runwayName> <runwayNum> <runwayLetter> <TORA> <TODA> <ASDA> <LDA> <displaceThreshold> <Stopway> <Clearway> ; <runwayNum2> <runwayLetter2> <TORA2> <TODA2> <ASDA2> <LDA2> <displaceThreshold2> <Stopway2> <Clearway2>
            - Will add a runway to the Runway list to be used in Calculate and Comparison

Note: There is a predefined list of obstacles
        Obstacle("o1", 12, -50, 3646)
        Obstacle("o2", 25, 500, 2853)
        Obstacle("o3", 15, 3203, 150)
        Obstacle("o4", 20, 3546, 50)
    - Seen in the Heathrow examples