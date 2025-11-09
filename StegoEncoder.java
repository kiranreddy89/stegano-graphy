package com.ketan.stego;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import javax.swing.*;

public class StegoEncoder {

    public static void encode(File inputFile, String text) {
        if (inputFile == null || text == null || text.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Select image and enter tex>
            return;
        }

        try {
            BufferedImage img = ImageIO.read(inputFile);
            hideText(img, text);

            JFileChooser chooser = new JFileChooser();
            int option = chooser.showSaveDialog(null);
            if (option == JFileChooser.APPROVE_OPTION) {
                File outputFile = chooser.getSelectedFile();
                ImageIO.write(img, "png", outputFile);
                JOptionPane.showMessageDialog(null, "Text hidden successful>
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void hideText(BufferedImage img, String text) {
        text += "\0"; // End marker
        int width = img.getWidth();
        int height = img.getHeight();

        int textIndex = 0;
        int bitIndex = 0;

        outer:
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
 if (textIndex >= text.length()) break outer;
                int rgb = img.getRGB(x, y);
                int r = (rgb >> 16) & 0xFF;
                int g = (rgb >> 8) & 0xFF;
                int b = rgb & 0xFF;

                int[] colors = {r, g, b};
                for (int i = 0; i < 3; i++) {
                    if (textIndex >= text.length()) break outer;
                    char c = text.charAt(textIndex);
                    int bit = (c >> (7 - bitIndex)) & 1;
                    colors[i] = (colors[i] & 0xFE) | bit;
                    bitIndex++;
                    if (bitIndex == 8) {
                        bitIndex = 0;
                        textIndex++;
                    }
                }
                int newRgb = (colors[0] << 16) | (colors[1] << 8) | colors[>
                img.setRGB(x, y, newRgb);
            }
        }
    }
}