package com.exp3.filecopy;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;

public class FileCopyApp extends JFrame implements ActionListener {
    private JTextField sourceField;
    private JTextField targetField;
    private JButton chooseSourceButton;
    private JButton chooseTargetButton;
    private JButton copyButton;
    private JTextArea logArea;

    public FileCopyApp() {
        setTitle("File Copy");
        setSize(650, 380);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        initView();
    }

    private void initView() {
        JLabel sourceLabel = new JLabel("Source File:");
        JLabel targetLabel = new JLabel("Target Folder:");

        sourceField = new JTextField(35);
        targetField = new JTextField(35);

        chooseSourceButton = new JButton("Choose File");
        chooseTargetButton = new JButton("Choose Folder");
        copyButton = new JButton("Copy");

        chooseSourceButton.addActionListener(this);
        chooseTargetButton.addActionListener(this);
        copyButton.addActionListener(this);

        JPanel topPanel = new JPanel(new GridLayout(2, 1));

        JPanel sourcePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        sourcePanel.add(sourceLabel);
        sourcePanel.add(sourceField);
        sourcePanel.add(chooseSourceButton);

        JPanel targetPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        targetPanel.add(targetLabel);
        targetPanel.add(targetField);
        targetPanel.add(chooseTargetButton);

        topPanel.add(sourcePanel);
        topPanel.add(targetPanel);

        logArea = new JTextArea();
        logArea.setEditable(false);

        JPanel bottomPanel = new JPanel();
        bottomPanel.add(copyButton);

        add(topPanel, BorderLayout.NORTH);
        add(new JScrollPane(logArea), BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == chooseSourceButton) {
            chooseSourceFile();
        } else if (e.getSource() == chooseTargetButton) {
            chooseTargetFolder();
        } else if (e.getSource() == copyButton) {
            copyFile();
        }
    }

    private void chooseSourceFile() {
        JFileChooser chooser = new JFileChooser();
        chooser.setFileSelectionMode(JFileChooser.FILES_ONLY);

        int result = chooser.showOpenDialog(this);
        if (result == JFileChooser.APPROVE_OPTION) {
            sourceField.setText(chooser.getSelectedFile().getAbsolutePath());
        }
    }

    private void chooseTargetFolder() {
        JFileChooser chooser = new JFileChooser();
        chooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);

        int result = chooser.showOpenDialog(this);
        if (result == JFileChooser.APPROVE_OPTION) {
            targetField.setText(chooser.getSelectedFile().getAbsolutePath());
        }
    }

    private void copyFile() {
        File sourceFile = new File(sourceField.getText().trim());
        File targetFolder = new File(targetField.getText().trim());

        if (!sourceFile.exists() || !sourceFile.isFile()) {
            JOptionPane.showMessageDialog(this, "Please choose a valid source file.");
            return;
        }

        if (!targetFolder.exists() || !targetFolder.isDirectory()) {
            JOptionPane.showMessageDialog(this, "Please choose a valid target folder.");
            return;
        }

        File targetFile = new File(targetFolder, sourceFile.getName());

        try (
                InputStream in = new BufferedInputStream(new FileInputStream(sourceFile));
                OutputStream out = new BufferedOutputStream(new FileOutputStream(targetFile))
        ) {
            byte[] buffer = new byte[1024 * 64];
            int len;
            long total = 0;

            while ((len = in.read(buffer)) != -1) {
                out.write(buffer, 0, len);
                total += len;
            }

            logArea.append("Copy success.\n");
            logArea.append("Source: " + sourceFile.getAbsolutePath() + "\n");
            logArea.append("Target: " + targetFile.getAbsolutePath() + "\n");
            logArea.append("Bytes: " + total + "\n\n");

            JOptionPane.showMessageDialog(this, "Copy success.");

        } catch (IOException ex) {
            logArea.append("Copy failed: " + ex.getMessage() + "\n");
            JOptionPane.showMessageDialog(this, "Copy failed: " + ex.getMessage());
        }
    }

    public static void main(String[] args) {
        new FileCopyApp().setVisible(true);
    }
}
