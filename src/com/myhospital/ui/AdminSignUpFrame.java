package com.myhospital.ui;

import com.toedter.calendar.JDateChooser;
import com.myhospital.service.AdminService;
import com.myhospital.service.Admin;

import javax.swing.*;
import java.awt.*;
import java.util.Date;

public class AdminSignUpFrame extends JFrame {
    private JTextField nameField;
    private JTextField emailField;
    private JPasswordField passwordField;
    private JDateChooser dobChooser;

    public AdminSignUpFrame() {
        setTitle("Admin Sign Up");
        setSize(400, 400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        initUI();
    }

    private void initUI() {
        JPanel panel = new JPanel(new GridLayout(5, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Create and add form components
        JLabel nameLabel = new JLabel("Name:");
        nameField = new JTextField();

        JLabel emailLabel = new JLabel("Email:");
        emailField = new JTextField();

        JLabel passwordLabel = new JLabel("Password:");
        passwordField = new JPasswordField();

        JLabel dobLabel = new JLabel("DOB:");
        dobChooser = new JDateChooser();
        dobChooser.setDateFormatString("yyyy-MM-dd");

        JButton signUpButton = new JButton("Sign Up");
        signUpButton.addActionListener(e -> signUp());

        // Add components to the panel
        panel.add(nameLabel);
        panel.add(nameField);
        panel.add(emailLabel);
        panel.add(emailField);
        panel.add(passwordLabel);
        panel.add(passwordField);
        panel.add(dobLabel);
        panel.add(dobChooser);
        panel.add(new JLabel()); // Empty cell
        panel.add(signUpButton);

        add(panel, BorderLayout.CENTER);
    }

    private void signUp() {
        // Retrieve user input from the form
        String name = nameField.getText();
        String email = emailField.getText();
        String password = new String(passwordField.getPassword());
        Date dob = dobChooser.getDate();

        // Validate date of birth selection
        if (dob == null) {
            JOptionPane.showMessageDialog(this, "Please select a date of birth.", "Sign Up Failed", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Convert java.util.Date to java.sql.Date for database storage
        java.sql.Date sqlDate = new java.sql.Date(dob.getTime());

        // Create an Admin object and attempt to add it to the database
        AdminService service = new AdminService();
        Admin admin = new Admin(0, name, sqlDate, email, password);
        if (service.addAdmin(admin)) {
            JOptionPane.showMessageDialog(this, "Sign Up successful!", "Success", JOptionPane.INFORMATION_MESSAGE);
            this.dispose(); // Close the sign-up frame
        } else {
            JOptionPane.showMessageDialog(this, "Sign Up failed!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            AdminSignUpFrame frame = new AdminSignUpFrame();
            frame.setVisible(true);
        });
    }
}
