package org.example;

import java.awt.*;
import java.awt.image.BufferedImage;

public class BingoNumber {
    int number;
    Point coordinate;
    BufferedImage image;

    public BingoNumber(int number, Point coordinate) {
        this.number = number;
        this.coordinate = coordinate;
    }
}