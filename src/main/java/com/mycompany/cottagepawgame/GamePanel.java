/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.cottagepawgame;

/**
 *
 * @author Pearly Jaleco
 */
package com.paysonotes;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class GamePanel extends JFrame {
    public HomePage() {
        setTitle("Paysos Notes");
        setSize(1000, 700);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);

        // Background
        JLabel background = new JLabel(new ImageIcon("assets/2.png"));
        background.setBounds(0, 0, 1000, 700);

        // Music Player
        MusicPlayer player = new MusicPlayer();
        JPanel musicPanel = player.getMusicPanel();
        musicPanel.setBounds(100, 150, 200, 120);
        add(musicPanel);

        // Study Buddy Selector (simplified)
        JButton leftBtn = new JButton("<");
        JButton rightBtn = new JButton(">");
        JLabel buddy = new JLabel(new ImageIcon("assets/character1.png"));
        buddy.setBounds(0, 0, 100, 120);
        JPanel buddyPanel = new JPanel();
        buddyPanel.setLayout(new BorderLayout());
        buddyPanel.add(leftBtn, BorderLayout.WEST);
        buddyPanel.add(buddy, BorderLayout.CENTER);
        buddyPanel.add(rightBtn, BorderLayout.EAST);
        buddyPanel.setBounds(100, 400, 200, 150);
        add(buddyPanel);

        // Files Button
        JButton filesBtn = new JButton("Files");
        filesBtn.setBounds(750, 250, 150, 80);
        add(filesBtn);

        // Create Notes Button
        JButton createBtn = new JButton("Create Notes");
        createBtn.setBounds(750, 400, 150, 80);
        createBtn.addActionListener(e -> {
            dispose();
            new SceneSelector();
        });
        add(createBtn);

        add(background);
        setVisible(true);
    }
}
