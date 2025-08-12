package com.myhospital.ui;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import java.util.Vector;

public class AdminDashboardFrame extends JFrame {

    public AdminDashboardFrame() {
        setTitle("Admin Dashboard");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        initUI();
    }

    private void initUI() {
        JTabbedPane tabbedPane = new JTabbedPane();

        JTable patientTable = new JTable(loadPatientData(), getPatientColumnNames());
        JScrollPane patientScrollPane = new JScrollPane(patientTable);
        tabbedPane.addTab("Patients", patientScrollPane);

        JTable doctorTable = new JTable(loadDoctorData(), getDoctorColumnNames());
        JScrollPane doctorScrollPane = new JScrollPane(doctorTable);
        tabbedPane.addTab("Doctors", doctorScrollPane);

        add(tabbedPane, BorderLayout.CENTER);
    }

    private Vector<Vector<Object>> loadPatientData() {
        Vector<Vector<Object>> data = new Vector<>();
        String query = "SELECT * FROM patients";
        try (Connection connection = getConnection();
             Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(query)) {
            while (resultSet.next()) {
                Vector<Object> row = new Vector<>();
                row.add(resultSet.getInt("patientID"));
                row.add(resultSet.getString("name"));
                row.add(resultSet.getDate("dob"));
                row.add(resultSet.getString("gender"));
                row.add(resultSet.getString("address"));
                row.add(resultSet.getString("phone"));
                row.add(resultSet.getString("email"));
                row.add(resultSet.getString("medicalHistory"));
                // Avoid displaying passwords for security reasons
                // row.add(resultSet.getString("password"));
                data.add(row);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return data;
    }

    private Vector<String> getPatientColumnNames() {
        Vector<String> columnNames = new Vector<>();
        columnNames.add("Patient ID");
        columnNames.add("Name");
        columnNames.add("DOB");
        columnNames.add("Gender");
        columnNames.add("Address");
        columnNames.add("Phone");
        columnNames.add("Email");
        columnNames.add("Medical History");
        // columnNames.add("Password"); // Avoid displaying passwords for security reasons
        return columnNames;
    }

    private Vector<Vector<Object>> loadDoctorData() {
        Vector<Vector<Object>> data = new Vector<>();
        String query = "SELECT * FROM doctors";
        try (Connection connection = getConnection();
             Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(query)) {
            while (resultSet.next()) {
                Vector<Object> row = new Vector<>();
                row.add(resultSet.getInt("doctorID"));
                row.add(resultSet.getString("name"));
                row.add(resultSet.getString("specialization"));
                row.add(resultSet.getString("phone"));
                row.add(resultSet.getString("email"));
                data.add(row);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return data;
    }

    private Vector<String> getDoctorColumnNames() {
        Vector<String> columnNames = new Vector<>();
        columnNames.add("Doctor ID");
        columnNames.add("Name");
        columnNames.add("Specialization");
        columnNames.add("Phone");
        columnNames.add("Email");
        return columnNames;
    }

    private Connection getConnection() throws SQLException {
        String url = "jdbc:mysql://localhost:3306/hospital1";
        String username = "root";
        String password = "your_password";
        return DriverManager.getConnection(url, username, password);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            AdminDashboardFrame frame = new AdminDashboardFrame();
            frame.setVisible(true);
        });
    }
}
