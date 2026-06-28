package com.mycompany.cottagepawgame;

import com.viaoa.web.swing.JButton;

public class SelectScene extends JFrame {
    String selectedBackground = "/assets/img/scene1.png"; // default

    public SelectScene() {
        setTitle("Choose a Scene");
        setSize(1152, 768);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        setLayout(null);
        setContentPane(new BackgroundPanel("/assets/img/scene_selector.png"));

        JButton scene1Btn = new JButton(new ImageIcon(getClass().getResource("/assets/img/scene1_thumb.png")));
        scene1Btn.setBounds(100, 100, 200, 150);
        add(scene1Btn);

        JButton studyBtn = new JButton(new ImageIcon(getClass().getResource("/assets/img/study_btn.png")));
        studyBtn.setBounds(800, 600, 100, 50);
        add(studyBtn);

        JButton backBtn = new JButton(new ImageIcon(getClass().getResource("/assets/img/back_btn.png")));
        backBtn.setBounds(680, 600, 100, 50);
        add(backBtn);

        scene1Btn.addActionListener(e -> selectedBackground = "/assets/img/scene1.png");
        studyBtn.addActionListener(e -> {
            new NotePage(selectedBackground).setVisible(true);
            dispose();
        });

        backBtn.addActionListener(e -> {
            new HomePage().setVisible(true);
            dispose();
        });

        setVisible(true);
    }
}
