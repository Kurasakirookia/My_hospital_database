package com.myhospital.ui;

import com.myhospital.service.Patient;
import com.myhospital.service.PatientService;
import com.myhospital.service.AdminService;


import javax.swing.*;
import java.awt.*;

public class LoginFrame extends JFrame {
    private JTextField emailField;
    private JPasswordField passwordField;
    private boolean isAdmin;

    public LoginFrame(boolean isAdmin) {
        this.isAdmin = isAdmin;
        setTitle(isAdmin ? "Admin Login" : "Patient Login");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        initUI();
    }

    private void initUI() {
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(3, 2));

        JLabel emailLabel = new JLabel("Email:");
        emailField = new JTextField();

        JLabel passwordLabel = new JLabel("Password:");
        passwordField = new JPasswordField();

        JButton loginButton = new JButton("Login");
        loginButton.addActionListener(e -> login());

        panel.add(emailLabel);
        panel.add(emailField);
        panel.add(passwordLabel);
        panel.add(passwordField);
        panel.add(new JLabel()); // Empty cell
        panel.add(loginButton);

        add(panel, BorderLayout.CENTER);
    }

    private void login() {
        String email = emailField.getText();
        String password = new String(passwordField.getPassword());

        if (isAdmin) {
            AdminService adminService = new AdminService();
            if (adminService.authenticateAdmin(email, password)) {
                JOptionPane.showMessageDialog(this, "Admin login successful!", "Success", JOptionPane.INFORMATION_MESSAGE);
                AdminDashboardFrame adminDashboard = new AdminDashboardFrame();
                adminDashboard.setVisible(true);
                this.dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Invalid email or password!", "Login Failed", JOptionPane.ERROR_MESSAGE);
            }
        } else {
            PatientService patientService = new PatientService();
            Patient patient = patientService.authenticatePatient(email, password);
            if (patient != null) {
                JOptionPane.showMessageDialog(this, "Patient login successful!", "Success", JOptionPane.INFORMATION_MESSAGE);
                PatientDetailsFrame patientDetailsFrame = new PatientDetailsFrame(patient);
                patientDetailsFrame.setVisible(true);
                this.dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Invalid email or password!", "Login Failed", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}
