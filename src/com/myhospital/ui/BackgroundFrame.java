package com.myhospital.ui;

import javax.swing.*;
import java.awt.*;

public class BackgroundFrame extends JFrame {

    public BackgroundFrame() {
        setTitle("My Hospital Management System");
        setSize(1920, 1080);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setUndecorated(true); // Optional: to remove window decorations (title bar, borders)

        // Set up the background
        setBackground(new Color(0, 0, 0, 0)); // Transparent background (can be modified)
        setLayout(new BorderLayout());

        // Add a JPanel to act as the background
        JPanel backgroundPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                // Draw a background color or image
                g.setColor(Color.LIGHT_GRAY); // Example background color
                g.fillRect(0, 0, getWidth(), getHeight());
                // Optional: draw a background image
                // ImageIcon backgroundImage = new ImageIcon("path/to/your/image.png");
                // g.drawImage(backgroundImage.getImage(), 0, 0, getWidth(), getHeight(), this);
            }
        };
        backgroundPanel.setOpaque(false);
        add(backgroundPanel, BorderLayout.CENTER);

        setVisible(true);
    }

    public void setBackgroundContent(JComponent component) {
        getContentPane().removeAll();
        add(component, BorderLayout.CENTER);
        revalidate();
        repaint();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            BackgroundFrame frame = new BackgroundFrame();
            frame.setVisible(true);

            // Example usage of setBackgroundContent
            JPanel panel = new JPanel();
            panel.add(new JLabel("Welcome to My Hospital Management System"));
            frame.setBackgroundContent(panel);
        });
    }
}
