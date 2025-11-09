package com.ketan.stego;

import javax.swing.*;
import java.awt.*;
import java.io.File;

public class StegoFrame extends JFrame {
    private JTextArea textArea;
    private JLabel imageLabel;
    private File selectedImage;

    public StegoFrame() {
        setTitle("Ketan's Steganography Tool");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        initUI();
    }

    private void initUI() {
        JPanel panel = new JPanel(new BorderLayout());

        JButton selectButton = new JButton("Select Image");
        JButton encodeButton = new JButton("Hide Text");
        JButton decodeButton = new JButton("Extract Text");

        textArea = new JTextArea("Enter text to hide...");
        imageLabel = new JLabel("No Image Selected", SwingConstants.CENTER);

        panel.add(selectButton, BorderLayout.NORTH);
        panel.add(new JScrollPane(textArea), BorderLayout.CENTER);
        panel.add(imageLabel, BorderLayout.SOUTH);

        add(panel);
    }
}