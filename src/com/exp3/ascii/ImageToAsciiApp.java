package com.exp3.ascii;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.image.BufferedImage;
import java.io.*;

public class ImageToAsciiApp extends JFrame implements ActionListener {
    private JTextField imageField;
    private JTextField outputField;
    private JTextArea previewArea;
    private JButton chooseImageButton;
    private JButton chooseOutputButton;
    private JButton convertButton;

    private final char[] chars = {'@', '#', '8', '&', 'o', ':', '*', '.', ' '};

    public ImageToAsciiApp() {
        setTitle("Image To ASCII");
        setSize(850, 620);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        initView();
    }

    private void initView() {
        JLabel imageLabel = new JLabel("Image File:");
        JLabel outputLabel = new JLabel("Output TXT:");

        imageField = new JTextField(40);
        outputField = new JTextField(40);

        chooseImageButton = new JButton("Choose Image");
        chooseOutputButton = new JButton("Choose Output");
        convertButton = new JButton("Convert");

        chooseImageButton.addActionListener(this);
        chooseOutputButton.addActionListener(this);
        convertButton.addActionListener(this);

        JPanel row1 = new JPanel(new FlowLayout(FlowLayout.LEFT));
        row1.add(imageLabel);
        row1.add(imageField);
        row1.add(chooseImageButton);

        JPanel row2 = new JPanel(new FlowLayout(FlowLayout.LEFT));
        row2.add(outputLabel);
        row2.add(outputField);
        row2.add(chooseOutputButton);

        JPanel row3 = new JPanel();
        row3.add(convertButton);

        JPanel topPanel = new JPanel(new GridLayout(3, 1));
        topPanel.add(row1);
        topPanel.add(row2);
        topPanel.add(row3);

        previewArea = new JTextArea();
        previewArea.setFont(new Font("Monospaced", Font.PLAIN, 8));
        previewArea.setEditable(false);

        add(topPanel, BorderLayout.NORTH);
        add(new JScrollPane(previewArea), BorderLayout.CENTER);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == chooseImageButton) {
            chooseImage();
        } else if (e.getSource() == chooseOutputButton) {
            chooseOutputFile();
        } else if (e.getSource() == convertButton) {
            convert();
        }
    }

    private void chooseImage() {
        JFileChooser chooser = new JFileChooser();
        int result = chooser.showOpenDialog(this);

        if (result == JFileChooser.APPROVE_OPTION) {
            File imageFile = chooser.getSelectedFile();
            imageField.setText(imageFile.getAbsolutePath());

            String name = imageFile.getName();
            int index = name.lastIndexOf(".");
            if (index > 0) {
                name = name.substring(0, index);
            }

            File outputFile = new File(imageFile.getParentFile(), name + "_ascii.txt");
            outputField.setText(outputFile.getAbsolutePath());
        }
    }

    private void chooseOutputFile() {
        JFileChooser chooser = new JFileChooser();
        chooser.setSelectedFile(new File("ascii_output.txt"));

        int result = chooser.showSaveDialog(this);
        if (result == JFileChooser.APPROVE_OPTION) {
            outputField.setText(chooser.getSelectedFile().getAbsolutePath());
        }
    }

    private void convert() {
        File imageFile = new File(imageField.getText().trim());
        File outputFile = new File(outputField.getText().trim());

        if (!imageFile.exists()) {
            JOptionPane.showMessageDialog(this, "Please choose a valid image file.");
            return;
        }

        try {
            String text = imageToAscii(imageFile, 100);

            try (Writer writer = new OutputStreamWriter(new FileOutputStream(outputFile), "UTF-8")) {
                writer.write(text);
            }

            previewArea.setText(text);
            JOptionPane.showMessageDialog(this, "Convert success.");

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Convert failed: " + ex.getMessage());
        }
    }

    private String imageToAscii(File file, int asciiWidth) throws IOException {
        BufferedImage image = ImageIO.read(file);

        if (image == null) {
            throw new IOException("Image cannot be read.");
        }

        int width = image.getWidth();
        int height = image.getHeight();

        int asciiHeight = (int) (height * (asciiWidth * 1.0 / width) * 0.5);
        if (asciiHeight <= 0) {
            asciiHeight = 1;
        }

        StringBuilder result = new StringBuilder();

        for (int y = 0; y < asciiHeight; y++) {
            for (int x = 0; x < asciiWidth; x++) {
                int srcX = x * width / asciiWidth;
                int srcY = y * height / asciiHeight;

                int rgb = image.getRGB(srcX, srcY);

                int r = (rgb >> 16) & 0xff;
                int g = (rgb >> 8) & 0xff;
                int b = rgb & 0xff;

                int gray = (int) (0.299 * r + 0.587 * g + 0.114 * b);

                int charIndex = gray * (chars.length - 1) / 255;
                result.append(chars[charIndex]);
            }
            result.append(System.lineSeparator());
        }

        return result.toString();
    }

    public static void main(String[] args) {
        new ImageToAsciiApp().setVisible(true);
    }
}
