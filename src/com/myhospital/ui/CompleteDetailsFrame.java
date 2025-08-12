package com.myhospital.ui;

import com.myhospital.service.PatientService;
import com.myhospital.service.Patient;

import javax.swing.*;
import java.awt.*;
import java.sql.Date;

public class CompleteDetailsFrame extends JFrame {
    private JTextField nameField;
    private JTextField dobField;
    private JTextField genderField;
    private JTextField addressField;
    private JTextField phoneField;
    private JTextArea medicalHistoryArea;
    private String email;
    private PatientService patientService;

    public CompleteDetailsFrame(String email) {
        this.email = email;
        this.patientService = new PatientService(); // Initialize PatientService
        setTitle("Complete Your Details");
        setSize(400, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        initUI();
    }

    private void initUI() {
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(7, 2));

        JLabel nameLabel = new JLabel("Name:");
        nameField = new JTextField();

        JLabel dobLabel = new JLabel("DOB (YYYY-MM-DD):");
        dobField = new JTextField();

        JLabel genderLabel = new JLabel("Gender:");
        genderField = new JTextField();

        JLabel addressLabel = new JLabel("Address:");
        addressField = new JTextField();

        JLabel phoneLabel = new JLabel("Phone:");
        phoneField = new JTextField();

        JLabel medicalHistoryLabel = new JLabel("Medical History:");
        medicalHistoryArea = new JTextArea();

        JButton submitButton = new JButton("Submit");
        submitButton.addActionListener(e -> completeDetails());

        panel.add(nameLabel);
        panel.add(nameField);
        panel.add(dobLabel);
        panel.add(dobField);
        panel.add(genderLabel);
        panel.add(genderField);
        panel.add(addressLabel);
        panel.add(addressField);
        panel.add(phoneLabel);
        panel.add(phoneField);
        panel.add(medicalHistoryLabel);
        panel.add(new JScrollPane(medicalHistoryArea)); // Add JScrollPane for medical history area
        panel.add(new JLabel()); // Empty cell for layout balance
        panel.add(submitButton);

        add(panel, BorderLayout.CENTER);
    }

    private void completeDetails() {
        String name = nameField.getText();
        String dob = dobField.getText();
        String gender = genderField.getText();
        String address = addressField.getText();
        String phone = phoneField.getText();
        String medicalHistory = medicalHistoryArea.getText();

        // Validate input fields
        if (name.isEmpty() || dob.isEmpty() || gender.isEmpty() || address.isEmpty() || phone.isEmpty() || medicalHistory.isEmpty()) {
            JOptionPane.showMessageDialog(this, "All fields are required.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Convert String date to java.sql.Date
        Date sqlDob;
        try {
            sqlDob = Date.valueOf(dob);
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(this, "Invalid date format. Please use YYYY-MM-DD.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Create a new Patient object with the provided details
        Patient patient = new Patient(0, name, sqlDob, gender, address, phone, email, medicalHistory, "");

        // Use PatientService to update the patient details
        boolean isUpdated = patientService.updatePatientDetails(patient);

        if (isUpdated) {
            JOptionPane.showMessageDialog(this, "Details updated successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            this.dispose(); // Close the frame after successful update
        } else {
            JOptionPane.showMessageDialog(this, "Failed to update details. Please try again.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            CompleteDetailsFrame frame = new CompleteDetailsFrame("example@example.com");
            frame.setVisible(true);
        });
    }
}
