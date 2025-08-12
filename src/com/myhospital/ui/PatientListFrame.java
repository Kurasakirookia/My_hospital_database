package com.myhospital.ui;

import com.myhospital.service.Patient;
import com.myhospital.service.PatientService;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class PatientListFrame extends JFrame {
    public PatientListFrame() {
        setTitle("Patient List");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        initUI();
    }

    private void initUI() {
        JPanel panel = new JPanel(new BorderLayout());

        // Create the table model with column names
        String[] columnNames = {"PatientID", "Name", "DOB", "Gender", "Address", "Phone", "Email", "Medical History"};
        PatientService service = new PatientService();
        List<Patient> patients = service.getAllPatients();
        Object[][] data = new Object[patients.size()][8]; // Adjusted for 8 columns

        for (int i = 0; i < patients.size(); i++) {
            Patient patient = patients.get(i);
            data[i] = new Object[]{
                    patient.getPatientID(),
                    patient.getName(),
                    patient.getDob().toString(), // Format DOB if needed
                    patient.getGender(),
                    patient.getAddress(),
                    patient.getPhone(),
                    patient.getEmail(),
                    patient.getMedicalHistory()
            };
        }

        // Create and set up the table
        JTable table = new JTable(new javax.swing.table.DefaultTableModel(data, columnNames));
        table.setAutoResizeMode(JTable.AUTO_RESIZE_OFF); // Prevent auto-resize
        JScrollPane scrollPane = new JScrollPane(table);

        // Adjust column widths
        table.getColumnModel().getColumn(0).setPreferredWidth(60); // PatientID
        table.getColumnModel().getColumn(1).setPreferredWidth(150); // Name
        table.getColumnModel().getColumn(2).setPreferredWidth(100); // DOB
        table.getColumnModel().getColumn(3).setPreferredWidth(80);  // Gender
        table.getColumnModel().getColumn(4).setPreferredWidth(200); // Address
        table.getColumnModel().getColumn(5).setPreferredWidth(100); // Phone
        table.getColumnModel().getColumn(6).setPreferredWidth(150); // Email
        table.getColumnModel().getColumn(7).setPreferredWidth(200); // Medical History

        panel.add(scrollPane, BorderLayout.CENTER);
        add(panel);
    }
}
