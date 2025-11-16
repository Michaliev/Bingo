package org.example;

import java.awt.*;

public class BingoGame {
    Bingo bingo;
    String name;
    Point offset, firstBingoPoint, currentNumberStartPoint;
    int bingoNumberOffset = 0;
    int localOffset;
    Rectangle bingoSize, distance, screenSize, circleSize, numberSize;

    public void setAsActiveBingoGame() {
        bingo.activeBingoGame = this;
    }

    public BingoGame(Bingo bingo, String name, Rectangle screenSize, Point offset, int localOffset) {
        this.bingo = bingo;
        this.name = name;
        this.screenSize = screenSize;
        this.offset = offset;
        this.localOffset = localOffset;
    }

    public void setIdentificationParameters(Rectangle bingoSize, Rectangle distance, Point firstBingoPoint, Rectangle numberSize) {
        this.bingoSize = bingoSize;
        this.distance = distance;
        this.firstBingoPoint = firstBingoPoint;
        this.numberSize = numberSize;
    }

    public void setCurrentNumberParameters(Point currentNumberStartPoint, Rectangle circleSize) {
        this.currentNumberStartPoint = currentNumberStartPoint;
        this.circleSize = circleSize;
    }
}
