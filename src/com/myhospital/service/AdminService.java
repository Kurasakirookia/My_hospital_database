package com.myhospital.service;

import com.myhospital.service.Admin;
import java.sql.*;
import com.myhospital.database.DatabaseConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class AdminService {

    // Method to get a database connection
    private Connection getConnection() throws SQLException {
        String url = "jdbc:mysql://localhost:3306/hospital1"; // URL of your database
        String username = "root"; // Your database username
        String password = "Tej2005@sql"; // Your database password
        return DriverManager.getConnection(url, username, password);
    }

    // Method to authenticate an admin
    public boolean authenticateAdmin(String email, String password) {
        try (Connection connection = DatabaseConnection.getConnection()) {
            String query = "SELECT * FROM Admin WHERE Email = ? AND Password = ?";
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setString(1, email);
            statement.setString(2, password);
            ResultSet resultSet = statement.executeQuery();
            return resultSet.next();
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Method to add a new admin
    public boolean addAdmin(Admin admin) {
        String query = "INSERT INTO admins (name, dob, email, password) VALUES (?, ?, ?, ?)";
        try (Connection connection = getConnection();
             PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setString(1, admin.getName());
            statement.setDate(2, admin.getDob());
            statement.setString(3, admin.getEmail());
            statement.setString(4, admin.getPassword());
            int result = statement.executeUpdate();
            return result > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
