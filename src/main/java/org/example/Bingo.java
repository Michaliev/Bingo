package org.example;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.image.BufferedImage;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

import static org.example.Helpers.deleteFolder;
import static org.example.Helpers.saveFile;

public class Bingo {
    BingoGame activeBingoGame;
    HashMap<String, BingoGame> bingoGames = new HashMap<>();

    int currentNumber;
    Helpers helpers = new Helpers(this);
    NumberIdentification numberIdentification = new NumberIdentification(this);

    Timer timer = new Timer(1000, new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
            screenImage = robot.createScreenCapture(activeBingoGame.screenSize);

            if (count++ == 0)
                populateBingoArray(screenImage);

            analyzeImage();
            if (save)
                saveFile(screenImage, "image" + count, "turns");
        }
    });
    GUI gui = new GUI(timer, this);

    public Bingo() throws AWTException {
        deleteFolder(new File("src/main/resources/images"));

        setupBingoVoyage();
        setupBingoFrenzy();
        bingoGames.get("Bingo Voyage").setAsActiveBingoGame();
//        bingoGames.get("Bingo Frenzy").setAsActiveBingoGame();
        gui.makePanel();
    }

    int count = 0;
    HashMap<Integer, ArrayList<BingoNumber>> bingoNumbersHashMap = new HashMap<>();
    BufferedImage screenImage;
    Robot robot = new Robot();
    boolean working = false,
            save = true;

    public void reset() {
        working = false;
        timer.stop();
        bingoNumbersHashMap = new HashMap<>();
        count = 0;
        gui.resetButtons();
    }

    public void populateBingoArray(BufferedImage image) {
        System.out.println("Populating bingo....");
        Rectangle bingoSize = activeBingoGame.bingoSize;
        Rectangle distance = activeBingoGame.distance;

        Point firstBingoPoint = activeBingoGame.firstBingoPoint;
        Point secondBingoPoint = new Point(distance.width + firstBingoPoint.x + bingoSize.width, firstBingoPoint.y);
        Point thirdBingoPoint = new Point(firstBingoPoint.x, distance.height + firstBingoPoint.y + bingoSize.height);
        Point fourthBingoPoint = new Point(distance.width + firstBingoPoint.x + bingoSize.width, distance.height + firstBingoPoint.y + bingoSize.height);

        BufferedImage firstBingoImage = image.getSubimage(firstBingoPoint.x, firstBingoPoint.y, bingoSize.width, bingoSize.height);
        BufferedImage secondBingoImage = image.getSubimage(secondBingoPoint.x, secondBingoPoint.y, bingoSize.width, bingoSize.height);
        BufferedImage thirdBingoImage = image.getSubimage(thirdBingoPoint.x, thirdBingoPoint.y, bingoSize.width, bingoSize.height);
        BufferedImage fourthBingoImage = image.getSubimage(fourthBingoPoint.x, fourthBingoPoint.y, bingoSize.width, bingoSize.height);

        saveFile(firstBingoImage, "1Bingo", "bingo");
        saveFile(secondBingoImage, "2Bingo", "bingo");
        saveFile(thirdBingoImage, "3Bingo", "bingo");
        saveFile(fourthBingoImage, "4Bingo", "bingo");

        numberIdentification.fillNumberArraysFromImage(firstBingoImage, firstBingoPoint);
        numberIdentification.fillNumberArraysFromImage(secondBingoImage, secondBingoPoint);
        numberIdentification.fillNumberArraysFromImage(thirdBingoImage, thirdBingoPoint);
        numberIdentification.fillNumberArraysFromImage(fourthBingoImage, fourthBingoPoint);

    }

    int previousNumber = -1;

    public void analyzeImage() {
        int currentNumber = numberIdentification.getCurrentNumber();
        if (currentNumber == previousNumber)
            return;
        previousNumber = currentNumber;
        if (!bingoNumbersHashMap.containsKey(currentNumber))
            return;

        ArrayList<BingoNumber> bingoNumberArrayList = bingoNumbersHashMap.get(currentNumber);
        for (BingoNumber bingoNumber : bingoNumberArrayList) {
            System.out.println("Found " + bingoNumber.number);

            helpers.moveMouseAndClick(bingoNumber.coordinate, activeBingoGame.localOffset);
        }
    }

    private void setupBingoFrenzy() {

        Point offset = new Point(870, 0);
        Rectangle screenSize = new Rectangle(offset.x, offset.y, 1960, 1080);
        BingoGame bingoGame = new BingoGame(this, "Bingo Frenzy", screenSize, offset, 35);

        Rectangle bingoSize = new Rectangle(410, 410);
        Rectangle distance = new Rectangle(230, 110);
        Point firstBingoPoint = new Point(340, 120);
        Rectangle numberSize = new Rectangle(80, 80);
        bingoGame.setIdentificationParameters(bingoSize, distance, firstBingoPoint, numberSize);

        Point currentNumberStartPoint = new Point(795, 115);
        Rectangle circleSize = new Rectangle(130, 100);
        bingoGame.setCurrentNumberParameters(currentNumberStartPoint, circleSize);
        bingoGames.put(bingoGame.name, bingoGame);
    }

    private void setupBingoVoyage() {
        Point offset = new Point(2830, 0);
        Rectangle screenSize = new Rectangle(offset.x, offset.y, 900, 1600);
        BingoGame bingoGame = new BingoGame(this, "Bingo Voyage", screenSize, offset, 35);

        Rectangle bingoSize = new Rectangle(380, 380);
        Rectangle distance = new Rectangle(30, 80);
        Point firstBingoPoint = new Point(50, 500);
        Rectangle numberSize = new Rectangle(75, 75);
        bingoGame.setIdentificationParameters(bingoSize, distance, firstBingoPoint, numberSize);
        Point currentNumberStartPoint = new Point(120, 275);
        Rectangle circleSize = new Rectangle(140, 110);
        bingoGame.setCurrentNumberParameters(currentNumberStartPoint, circleSize);
        bingoGame.bingoNumberOffset = 0;
        bingoGames.put(bingoGame.name, bingoGame);
    }

}