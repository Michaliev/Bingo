package org.example;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class GUI extends JFrame {
    Timer timer;
    Bingo bingo;

    public GUI(Timer timer, Bingo bingo) {
        this.timer = timer;
        this.bingo = bingo;
    }

    JPanel p = new JPanel();
    JButton button = new JButton();
    JButton button2 = new JButton("RESET");

    ActionListener actionListener = new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
            bingo.working = !bingo.working;
            if (bingo.working) {
                button.setBackground(Color.LIGHT_GRAY);
                timer.start();
            } else {
                button.setBackground(Color.RED);
                timer.stop();
                button.setText("CLICK TO START");
            }
        }
    };

    public void makePanel() {
        p.setLayout(new BorderLayout());
        setButtons();

        p.add(button, BorderLayout.NORTH);
        p.add(button2, BorderLayout.SOUTH);
        add(p);
        setSize(200, 100);
        setAlwaysOnTop(true);
        setLocation(new Point(3390, 1505));
        setVisible(true);
    }

    public void resetButtons() {
        button.setBackground(Color.LIGHT_GRAY);
        button.setText("CLICK TO START");

        button2.setForeground(Color.RED);
        button2.setText("RESET");
    }

    public void setButtons() {
        button.setSize(80, 80);
        button.setForeground(Color.LIGHT_GRAY);
        button.setText("CLICK TO START");
        button.setFocusable(false);
        button.setForeground(Color.BLACK);
        button.addActionListener(actionListener);

        button2.setSize(80, 80);
        button2.setForeground(Color.RED);
        button2.setFocusable(false);
        button2.setForeground(Color.BLACK);
        button2.addActionListener(e -> bingo.reset());
    }
}