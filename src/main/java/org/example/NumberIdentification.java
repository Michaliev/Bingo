package org.example;

import net.sourceforge.tess4j.ITesseract;
import net.sourceforge.tess4j.Tesseract;
import net.sourceforge.tess4j.TesseractException;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.*;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;

import static org.example.Helpers.saveFile;

public class NumberIdentification {
    Bingo bingo;

    public NumberIdentification(Bingo bingo) {
        this.bingo = bingo;
    }

    public int getNumberOfImage(BufferedImage image) {
        final ITesseract instance = new Tesseract();
        instance.setDatapath("C:\\Program Files\\Tesseract-OCR\\tessdata");
        instance.setVariable("tessedit_char_whitelist", "0123456789");
        String result;
        try {
            result = instance.doOCR(image);
        } catch (TesseractException e) {
            throw new RuntimeException(e);
        }
        result = result.replaceAll("\\s+", "");
        try {
            Integer.parseInt(result);
            return Integer.parseInt(result);
        } catch (NumberFormatException e) {
            System.err.println("ERROR NUMBER IS NON-NUMERIC  RESULT IS --- " + result);
            return -1;
        }
    }

    int testBingo = 1;
    int count = 0;
    public void fillNumberArraysFromImage(BufferedImage bingoImage, Point firstPoint) {
        Rectangle numberSize = bingo.activeBingoGame.numberSize;
        Point currentPoint = new Point(0, 0);
        int rowSize = 5;
        for (int i = 0; i < rowSize; i++) {
            for (int j = 0; j < rowSize; j++) {
                BufferedImage numberImage = bingoImage.getSubimage(currentPoint.x, currentPoint.y, numberSize.width, numberSize.height);
                int numberFromImage = getNumberOfImage(numberImage);

                BingoNumber bingoNumber = new BingoNumber(numberFromImage, new Point(firstPoint.x + currentPoint.x, firstPoint.y + currentPoint.y));
                ArrayList<BingoNumber> bingoNumberArrayList = bingo.bingoNumbersHashMap.getOrDefault(numberFromImage, new ArrayList<>());
                bingoNumberArrayList.add(bingoNumber);
                bingo.bingoNumbersHashMap.put(numberFromImage, bingoNumberArrayList);
                bingoNumber.image = numberImage;
                saveFile(numberImage, count++ + " number " + numberFromImage, "count");
                currentPoint.x += numberSize.width+bingo.activeBingoGame.bingoNumberOffset;
            }
            currentPoint.x = 0;
            currentPoint.y += numberSize.height;
        }
    }

    public static void blackenNonWhitePixels(BufferedImage elementImage, Color elementColor, Color replacement) {
        for (int j = 0; j < elementImage.getWidth(); j++) {
            for (int k = 0; k < elementImage.getHeight(); k++) {
                if (elementImage.getRGB(j, k) != elementColor.getRGB()) {
                    elementImage.setRGB(j, k, replacement.getRGB());
                }
            }
        }
    }

    public int getCurrentNumber() {
        Point startPoint = bingo.activeBingoGame.currentNumberStartPoint;

        Rectangle circleSize = bingo.activeBingoGame.circleSize;
        BufferedImage currentImage = bingo.screenImage.getSubimage(startPoint.x, startPoint.y, circleSize.width, circleSize.height);
        blackenNonWhitePixels(currentImage, Color.WHITE, Color.BLACK);

        int currentNumber = getNumberOfImage(currentImage);
        bingo.currentNumber = currentNumber;
        System.out.println("Current number is " + currentNumber);
        saveFile(currentImage, "current" + currentNumber, "current");
        return currentNumber;
    }
}
