package org.example;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.event.InputEvent;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public class Helpers {
    Robot robot = new Robot();
    Bingo bingo;

    public Helpers(Bingo bingo) throws AWTException {
        this.bingo = bingo;
    }

    public static void deleteFolder(File folder) {
        File[] files = folder.listFiles();
        if (files != null) {
            for (File f : files)
                if (f.isDirectory())
                    for (File subFile : f.listFiles())
                        subFile.delete();
        }
    }

    public void moveMouseAndClick(Point position, int localOffset) {
        int wait = 10;
        if (position == null) {
            System.err.println("NULL POSITION");
            return;
        }
        int inputEvent = InputEvent.BUTTON1_DOWN_MASK;
        robot.mouseMove(position.x + bingo.activeBingoGame.offset.x + localOffset, position.y + bingo.activeBingoGame.offset.y + localOffset);
        waiter(wait);
        robot.mousePress(inputEvent);
        waiter(wait);
        robot.mouseRelease(inputEvent);
    }

    public static void waiter(int time) {
        try {
            Thread.sleep(time);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public static void saveFile(BufferedImage image, String name, String path) {
        File outputfile = new File("src/main/resources/images/" + path + "/" + name + ".png");
        try {
            ImageIO.write(image, "png", outputfile);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
