package com.myhospital.ui;

import javax.swing.*;
import java.awt.*;

public class HospitalApp extends JFrame {

    public HospitalApp() {
        setTitle("My Hospital Management System");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        initUI();
    }

    private void initUI() {
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(3, 1));

        JLabel label = new JLabel("My Hospital", SwingConstants.CENTER);
        label.setFont(new Font("Arial", Font.BOLD, 24));

        JPanel rolePanel = new JPanel(new FlowLayout());
        JCheckBox patientCheckBox = new JCheckBox("Patient");
        JCheckBox adminCheckBox = new JCheckBox("Admin");
        ButtonGroup roleGroup = new ButtonGroup();
        roleGroup.add(patientCheckBox);
        roleGroup.add(adminCheckBox);
        rolePanel.add(patientCheckBox);
        rolePanel.add(adminCheckBox);

        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton loginButton = new JButton("Login");
        JButton signUpButton = new JButton("Sign Up");

        loginButton.addActionListener(e -> {
            if (adminCheckBox.isSelected()) {
                LoginFrame loginFrame = new LoginFrame(true);
                loginFrame.setVisible(true);
                dispose(); // Close the main frame
            } else if (patientCheckBox.isSelected()) {
                LoginFrame loginFrame = new LoginFrame(false);
                loginFrame.setVisible(true);
                dispose(); // Close the main frame
            } else {
                JOptionPane.showMessageDialog(this, "Please select a role.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        signUpButton.addActionListener(e -> {
            if (adminCheckBox.isSelected()) {
                SignUpFrame signUpFrame = new SignUpFrame(true);
                signUpFrame.setVisible(true);
                dispose(); // Close the main frame
            } else if (patientCheckBox.isSelected()) {
                SignUpFrame signUpFrame = new SignUpFrame(false);
                signUpFrame.setVisible(true);
                dispose(); // Close the main frame
            } else {
                JOptionPane.showMessageDialog(this, "Please select a role.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        buttonPanel.add(loginButton);
        buttonPanel.add(signUpButton);

        panel.add(label);
        panel.add(rolePanel);
        panel.add(buttonPanel);

        add(panel);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            HospitalApp app = new HospitalApp();
            app.setVisible(true);
        });
    }
}
