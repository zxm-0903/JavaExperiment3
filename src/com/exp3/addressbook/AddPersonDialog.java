package com.exp3.addressbook;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class AddPersonDialog extends JDialog implements ActionListener {
    private JTextField nameField;
    private JTextField phoneField;
    private JTextField emailField;
    private JButton okButton;
    private JButton cancelButton;
    private boolean ok = false;

    public AddPersonDialog(JFrame owner) {
        super(owner, "Add Person", true);
        setSize(350, 220);
        setLocationRelativeTo(owner);
        initView();
    }

    private void initView() {
        nameField = new JTextField(18);
        phoneField = new JTextField(18);
        emailField = new JTextField(18);

        okButton = new JButton("OK");
        cancelButton = new JButton("Cancel");

        okButton.addActionListener(this);
        cancelButton.addActionListener(this);

        JPanel formPanel = new JPanel(new GridLayout(3, 2, 8, 8));
        formPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 10, 20));

        formPanel.add(new JLabel("Name:"));
        formPanel.add(nameField);
        formPanel.add(new JLabel("Phone:"));
        formPanel.add(phoneField);
        formPanel.add(new JLabel("Email:"));
        formPanel.add(emailField);

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(okButton);
        buttonPanel.add(cancelButton);

        add(formPanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == okButton) {
            ok = true;
            setVisible(false);
        } else if (e.getSource() == cancelButton) {
            ok = false;
            setVisible(false);
        }
    }

    public boolean isOk() {
        return ok;
    }

    public Person getPerson() {
        return new Person(
                nameField.getText().trim(),
                phoneField.getText().trim(),
                emailField.getText().trim()
        );
    }
}
