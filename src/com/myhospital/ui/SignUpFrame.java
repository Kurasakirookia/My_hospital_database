package com.myhospital.ui;

import com.toedter.calendar.JDateChooser;
import com.myhospital.service.Admin;
import com.myhospital.service.AdminService;
import com.myhospital.service.Patient;
import com.myhospital.service.PatientService;

import javax.swing.*;
import java.awt.*;
import java.sql.Date;

public class SignUpFrame extends JFrame {
    private JTextField nameField;
    private JTextField emailField;
    private JPasswordField passwordField;
    private JDateChooser dobChooser;
    private JTextField addressField;
    private JTextField phoneField;
    private JTextArea medicalHistoryArea;
    private JComboBox<String> genderComboBox;
    private boolean isAdmin;

    public SignUpFrame(boolean isAdmin) {
        this.isAdmin = isAdmin;
        setTitle(isAdmin ? "Admin Sign Up" : "Patient Sign Up");
        setSize(600, 700);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        initUI();
    }

    private void initUI() {
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(9, 2));

        JLabel nameLabel = new JLabel("Name:");
        nameField = new JTextField();

        JLabel emailLabel = new JLabel("Email:");
        emailField = new JTextField();

        JLabel passwordLabel = new JLabel("Password:");
        passwordField = new JPasswordField();

        JLabel dobLabel = new JLabel("DOB:");
        dobChooser = new JDateChooser();
        dobChooser.setDateFormatString("yyyy-MM-dd");

        JLabel addressLabel = new JLabel("Address:");
        addressField = new JTextField();

        JLabel phoneLabel = new JLabel("Phone:");
        phoneField = new JTextField();

        JLabel medicalHistoryLabel = new JLabel("Medical History:");
        medicalHistoryArea = new JTextArea();
        medicalHistoryArea.setLineWrap(true);
        medicalHistoryArea.setWrapStyleWord(true);

        JLabel genderLabel = new JLabel("Gender:");
        genderComboBox = new JComboBox<>(new String[]{"Male", "Female"});

        JButton signUpButton = new JButton("Sign Up");
        signUpButton.addActionListener(e -> signUp());

        panel.add(nameLabel);
        panel.add(nameField);
        panel.add(emailLabel);
        panel.add(emailField);
        panel.add(passwordLabel);
        panel.add(passwordField);
        panel.add(dobLabel);
        panel.add(dobChooser);
        panel.add(addressLabel);
        panel.add(addressField);
        panel.add(phoneLabel);
        panel.add(phoneField);
        panel.add(medicalHistoryLabel);
        panel.add(new JScrollPane(medicalHistoryArea));
        panel.add(genderLabel);
        panel.add(genderComboBox);
        panel.add(new JLabel()); // Empty cell
        panel.add(signUpButton);

        add(panel, BorderLayout.CENTER);
    }

    private void signUp() {
        String name = nameField.getText();
        String email = emailField.getText();
        String password = new String(passwordField.getPassword());
        java.util.Date dob = dobChooser.getDate();
        String address = addressField.getText();
        String phone = phoneField.getText();
        String medicalHistory = medicalHistoryArea.getText();
        String gender = (String) genderComboBox.getSelectedItem();

        if (dob == null || address.isEmpty() || phone.isEmpty() || medicalHistory.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill in all fields.", "Sign Up Failed", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Convert Date to SQL Date
        java.sql.Date sqlDate = new java.sql.Date(dob.getTime());

        if (isAdmin) {
            AdminService adminService = new AdminService();
            Admin admin = new Admin(0, name, sqlDate, email, password);
            if (adminService.addAdmin(admin)) {
                JOptionPane.showMessageDialog(this, "Admin sign up successful!", "Success", JOptionPane.INFORMATION_MESSAGE);
                LoginFrame loginFrame = new LoginFrame(true); // Pass true for admin
                loginFrame.setVisible(true);
                this.dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Sign Up failed!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } else {
            PatientService patientService = new PatientService();
            Patient patient = new Patient(0, name, sqlDate, gender, address, phone, email, medicalHistory, password);
            if (patientService.addPatient(patient)) {
                JOptionPane.showMessageDialog(this, "Patient sign up successful!", "Success", JOptionPane.INFORMATION_MESSAGE);
                LoginFrame loginFrame = new LoginFrame(false); // Pass false for patient
                loginFrame.setVisible(true);
                this.dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Sign Up failed!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}
