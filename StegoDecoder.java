package com.ketan.stego;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import javax.swing.*;
public class StegoDecoder {

    public static String decode(File inputFile) {
        if (inputFile == null) {
            JOptionPane.showMessageDialog(null, "Select an image first!");
            return null;
        }

        try {
            BufferedImage img = ImageIO.read(inputFile);
            return extractText(img);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    private static String extractText(BufferedImage img) {
        int width = img.getWidth();
        int height = img.getHeight();

        StringBuilder sb = new StringBuilder();
        int bitIndex = 0;
        int currentByte = 0;

        outer:
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                int rgb = img.getRGB(x, y);
                int r = (rgb >> 16) & 0xFF;
                int g = (rgb >> 8) & 0xFF;
                int b = rgb & 0xFF;

                int[] colors = {r, g, b};
                for (int i = 0; i < 3; i++) {
                    currentByte = (currentByte << 1) | (colors[i] & 1);
   bitIndex++;
                    if (bitIndex % 8 == 0) {
                        if (currentByte == 0) break outer; // stop at null >
                        sb.append((char) currentByte);
                        currentByte = 0;
                    }
                }
            }
        }
        return sb.toString();
    }
}