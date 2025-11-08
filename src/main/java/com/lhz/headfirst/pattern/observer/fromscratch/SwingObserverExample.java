package com.lhz.headfirst.pattern.observer.fromscratch;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class SwingObserverExample {
    JFrame frame;

    public static void main(String[] args) {
        SwingObserverExample example = new SwingObserverExample();
        example.go();
    }

    private void go() {
        frame = new JFrame();
        JButton jbutton = new JButton("Should I do it?");
        jbutton.addActionListener(new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.out.println("Don't do it, you might regret it!");
            }
        });
        jbutton.addActionListener(new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.out.println("Come on, do it!");
            }
        });
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.getContentPane().add(BorderLayout.CENTER, jbutton);
        frame.setSize(300,300);
        frame.setVisible(true);

    }

}
