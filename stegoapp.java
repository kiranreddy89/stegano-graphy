package com.ketan.stego;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.File;

public class StegoApp extends JFrame {

    private JTextField textField;
    private JButton selectButton, hideButton, extractButton;
    private File selectedFile;

public StegoApp() {
    setTitle("Steganography Tool");
    setSize(500, 200);
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    setLocationRelativeTo(null);
    setLayout(new FlowLayout());

    // Text input
    textField = new JTextField(30);
    add(textField);

    // Select Image button
    selectButton = new JButton("Select Image");
     add(selectButton);
    selectButton.addActionListener(e -> {
        JFileChooser chooser = new JFileChooser();
        int option = chooser.showOpenDialog(this);
        if (option == JFileChooser.APPROVE_OPTION) {
            selectedFile = chooser.getSelectedFile();
            JOptionPane.showMessageDialog(this, "Selected: " + selectedFile>
        }
    });


// Hide Text button
   hideButton = new JButton("Hide Text");   // initialize
    add(hideButton);
hideButton.addActionListener(e -> {
    if (selectedFile != null && !textField.getText().isEmpty()) {
       StegoEncoder.encode(selectedFile, textField.getText());

        // Save to database
        try {
            DatabaseHandler db = new DatabaseHandler();
            db.connect();
            db.insertData(selectedFile.getName(), textField.getText());
            db.close();
            JOptionPane.showMessageDialog(this, "Text hidden and saved to d>
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Failed to save to database>
        }

    } else {
        JOptionPane.showMessageDialog(this, "Select image and enter text fi>
    }
});

    add(hideButton);

    // Extract Text button
    extractButton = new JButton("Extract Text");
    add(extractButton);  // add to JFrame
    extractButton.addActionListener(e -> {
        JFileChooser chooser = new JFileChooser();
        int option = chooser.showOpenDialog(this);
        if (option == JFileChooser.APPROVE_OPTION) {
            File encodedFile = chooser.getSelectedFile();
            String message = StegoDecoder.decode(encodedFile);
            JOptionPane.showMessageDialog(this, "Hidden text: " + message);
        } else {
            JOptionPane.showMessageDialog(this, "No file selected!");
        }
    });
 add(extractButton);
    }
}