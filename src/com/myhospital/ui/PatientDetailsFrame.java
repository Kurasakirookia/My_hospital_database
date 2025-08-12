package com.myhospital.ui;

import com.myhospital.service.Patient;

import javax.swing.*;
import java.awt.*;

public class PatientDetailsFrame extends JFrame {
    public PatientDetailsFrame(Patient patient) {
        setTitle("Patient Details");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        initUI(patient);
    }

    private void initUI(Patient patient) {
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(5, 2, 10, 10)); // Added gaps for better spacing

        JLabel nameLabel = new JLabel("Name:");
        JLabel nameValue = new JLabel(patient.getName());

        JLabel dobLabel = new JLabel("DOB:");
        JLabel dobValue = new JLabel(patient.getDob().toString());

        JLabel genderLabel = new JLabel("Gender:");
        JLabel genderValue = new JLabel(patient.getGender());

        JLabel addressLabel = new JLabel("Address:");
        JLabel addressValue = new JLabel(patient.getAddress());

        JLabel medicalHistoryLabel = new JLabel("Medical History:");
        JTextArea medicalHistoryArea = new JTextArea(patient.getMedicalHistory());
        medicalHistoryArea.setEditable(false);
        medicalHistoryArea.setLineWrap(true);
        medicalHistoryArea.setWrapStyleWord(true);
        JScrollPane scrollPane = new JScrollPane(medicalHistoryArea);
        scrollPane.setPreferredSize(new Dimension(200, 80)); // Set preferred size for scroll pane

        panel.add(nameLabel);
        panel.add(nameValue);
        panel.add(dobLabel);
        panel.add(dobValue);
        panel.add(genderLabel);
        panel.add(genderValue);
        panel.add(addressLabel);
        panel.add(addressValue);
        panel.add(medicalHistoryLabel);
        panel.add(scrollPane);

        add(panel, BorderLayout.CENTER);
    }
}
