package com.myhospital.service;

import com.myhospital.database.DatabaseConnection;
import com.myhospital.service.Patient;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PatientService {

    // Check if email already exists
    public boolean emailExists(String email) {
        try (Connection connection = DatabaseConnection.getConnection()) {
            String query = "SELECT COUNT(*) FROM Patient WHERE Email = ?";
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setString(1, email);
            ResultSet resultSet = statement.executeQuery();
            resultSet.next();
            return resultSet.getInt(1) > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Add a new patient
    public boolean addPatient(Patient patient) {
        try (Connection connection = DatabaseConnection.getConnection()) {
            String query = "INSERT INTO Patient (Name, DOB, Gender, Address, Phone, Email, MedicalHistory, Password) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setString(1, patient.getName());
            statement.setDate(2, patient.getDob());
            statement.setString(3, patient.getGender());
            statement.setString(4, patient.getAddress());
            statement.setString(5, patient.getPhone());
            statement.setString(6, patient.getEmail());
            statement.setString(7, patient.getMedicalHistory());
            statement.setString(8, patient.getPassword());
            int rowsInserted = statement.executeUpdate();
            return rowsInserted > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Authenticate a patient
    public Patient authenticatePatient(String email, String password) {
        Patient patient = null;
        try (Connection connection = DatabaseConnection.getConnection()) {
            String query = "SELECT * FROM Patient WHERE Email = ? AND Password = ?";
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setString(1, email);
            statement.setString(2, password);
            ResultSet resultSet = statement.executeQuery();

            if (resultSet.next()) {
                patient = new Patient(
                        resultSet.getInt("PatientID"),
                        resultSet.getString("Name"),
                        resultSet.getDate("DOB"),
                        resultSet.getString("Gender"),
                        resultSet.getString("Address"),
                        resultSet.getString("Phone"),
                        resultSet.getString("Email"),
                        resultSet.getString("MedicalHistory"),
                        resultSet.getString("Password")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return patient;
    }

    // Get all patients
    public List<Patient> getAllPatients() {
        List<Patient> patients = new ArrayList<>();
        try (Connection connection = DatabaseConnection.getConnection()) {
            String query = "SELECT * FROM Patient";
            PreparedStatement statement = connection.prepareStatement(query);
            ResultSet resultSet = statement.executeQuery();

            while (resultSet.next()) {
                Patient patient = new Patient(
                        resultSet.getInt("PatientID"),
                        resultSet.getString("Name"),
                        resultSet.getDate("DOB"),
                        resultSet.getString("Gender"),
                        resultSet.getString("Address"),
                        resultSet.getString("Phone"),
                        resultSet.getString("Email"),
                        resultSet.getString("MedicalHistory"),
                        resultSet.getString("Password")
                );
                patients.add(patient);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return patients;
    }

    // Update patient details
    public boolean updatePatientDetails(Patient patient) {
        try (Connection connection = DatabaseConnection.getConnection()) {
            String query = "UPDATE Patient SET Name = ?, DOB = ?, Gender = ?, Address = ?, Phone = ?, MedicalHistory = ? WHERE Email = ?";
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setString(1, patient.getName());
            statement.setDate(2, patient.getDob());
            statement.setString(3, patient.getGender());
            statement.setString(4, patient.getAddress());
            statement.setString(5, patient.getPhone());
            statement.setString(6, patient.getMedicalHistory());
            statement.setString(7, patient.getEmail());
            int rowsUpdated = statement.executeUpdate();
            return rowsUpdated > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
