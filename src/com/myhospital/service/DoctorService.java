package com.myhospital.service;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DoctorService {

    private Connection getConnection() throws SQLException {
        String url = "jdbc:mysql://localhost:3306/hospital1"; // Your database URL
        String username = "root"; // Your database username
        String password = "Tej2005@sql"; // Your database password
        return DriverManager.getConnection(url, username, password);
    }

    // Add a new doctor to the database
    public boolean addDoctor(Doctor doctor) {
        String query = "INSERT INTO doctors (name, specialization, phone, email) VALUES (?, ?, ?, ?)";
        try (Connection connection = getConnection();
             PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setString(1, doctor.getName());
            statement.setString(2, doctor.getSpecialization());
            statement.setString(3, doctor.getPhone());
            statement.setString(4, doctor.getEmail());
            int result = statement.executeUpdate();
            return result > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Get all doctors from the database
    public List<Doctor> getAllDoctors() {
        List<Doctor> doctors = new ArrayList<>();
        String query = "SELECT * FROM doctors";
        try (Connection connection = getConnection();
             Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(query)) {
            while (resultSet.next()) {
                Doctor doctor = new Doctor(
                        resultSet.getInt("doctorID"),
                        resultSet.getString("name"),
                        resultSet.getString("specialization"),
                        resultSet.getString("phone"),
                        resultSet.getString("email")
                );
                doctors.add(doctor);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return doctors;
    }
}
