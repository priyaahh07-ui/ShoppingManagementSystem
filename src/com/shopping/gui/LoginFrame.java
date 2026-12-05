
package com.shopping.gui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class LoginFrame extends JFrame {

    Color sage = new Color(126, 145, 119);
    Color darkSage = new Color(76, 91, 70);
    Color cream = new Color(249, 247, 241);
    Color champagne = new Color(237, 229, 215);
    Color charcoal = new Color(67, 65, 58);
    Color white = Color.WHITE;

    JTextField usernameField;
    JPasswordField passwordField;

    public LoginFrame() {

        setTitle("Shopping Management System - Login");
        setSize(950, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        JPanel main = new JPanel(new GridLayout(1, 2));
        main.setBackground(cream);

        // LEFT PANEL
        JPanel leftPanel = new JPanel(new GridBagLayout());
        leftPanel.setBackground(darkSage);

        JPanel welcomePanel = new JPanel(new GridLayout(4, 1, 10, 15));
        welcomePanel.setBackground(darkSage);

        JLabel icon = new JLabel("🛍", SwingConstants.CENTER);
        icon.setFont(new Font("Arial", Font.PLAIN, 75));
        icon.setForeground(white);

        JLabel welcome = new JLabel(
            "WELCOME", SwingConstants.CENTER
        );
        welcome.setFont(new Font("Arial", Font.BOLD, 32));
        welcome.setForeground(white);

        JLabel system = new JLabel(
            "SHOPPING MANAGEMENT", SwingConstants.CENTER
        );
        system.setFont(new Font("Arial", Font.BOLD, 18));
        system.setForeground(cream);

        JLabel tagline = new JLabel(
            "Simple Shopping. Smart Management.",
            SwingConstants.CENTER
        );
        tagline.setFont(new Font("Arial", Font.ITALIC, 14));
        tagline.setForeground(champagne);

        welcomePanel.add(icon);
        welcomePanel.add(welcome);
        welcomePanel.add(system);
        welcomePanel.add(tagline);

        leftPanel.add(welcomePanel);

        // RIGHT PANEL
        JPanel rightPanel = new JPanel(new GridBagLayout());
        rightPanel.setBackground(cream);

        JPanel formPanel = new JPanel();
        formPanel.setLayout(new BoxLayout(formPanel, BoxLayout.Y_AXIS));
        formPanel.setBackground(cream);
        formPanel.setBorder(new EmptyBorder(35, 35, 35, 35));

        JLabel loginTitle = new JLabel("LOGIN");
        loginTitle.setFont(new Font("Arial", Font.BOLD, 30));
        loginTitle.setForeground(darkSage);
        loginTitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel subtitle = new JLabel("Enter your account details");
        subtitle.setFont(new Font("Arial", Font.PLAIN, 14));
        subtitle.setForeground(charcoal);
        subtitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel userLabel = new JLabel("👤 Username");
        styleLabel(userLabel);

        usernameField = new JTextField();
        styleField(usernameField);

        JLabel passLabel = new JLabel("🔒 Password");
        styleLabel(passLabel);

        passwordField = new JPasswordField();
        styleField(passwordField);

        JButton loginButton = new JButton("LOGIN  →");
        loginButton.setFont(new Font("Arial", Font.BOLD, 16));
        loginButton.setBackground(sage);
        loginButton.setForeground(white);
        loginButton.setFocusPainted(false);
        loginButton.setAlignmentX(Component.LEFT_ALIGNMENT);
        loginButton.setMaximumSize(new Dimension(350, 45));
        loginButton.setCursor(new Cursor(Cursor.HAND_CURSOR));

        JLabel footer = new JLabel(
            "Shopping Management System"
        );
        footer.setFont(new Font("Arial", Font.PLAIN, 12));
        footer.setForeground(charcoal);
        footer.setAlignmentX(Component.CENTER_ALIGNMENT);

        formPanel.add(loginTitle);
        formPanel.add(Box.createVerticalStrut(8));
        formPanel.add(subtitle);
        formPanel.add(Box.createVerticalStrut(35));

        formPanel.add(userLabel);
        formPanel.add(Box.createVerticalStrut(8));
        formPanel.add(usernameField);
        formPanel.add(Box.createVerticalStrut(20));

        formPanel.add(passLabel);
        formPanel.add(Box.createVerticalStrut(8));
        formPanel.add(passwordField);
        formPanel.add(Box.createVerticalStrut(30));

        formPanel.add(loginButton);
        formPanel.add(Box.createVerticalStrut(30));
        formPanel.add(footer);

        rightPanel.add(formPanel);

        main.add(leftPanel);
        main.add(rightPanel);

        add(main);

        loginButton.addActionListener(e -> login());

        setVisible(true);
    }

    private void styleLabel(JLabel label) {

        label.setFont(new Font("Arial", Font.BOLD, 14));
        label.setForeground(darkSage);
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
    }

    private void styleField(JTextField field) {

        field.setFont(new Font("Arial", Font.PLAIN, 15));
        field.setMaximumSize(new Dimension(350, 42));
        field.setPreferredSize(new Dimension(350, 42));
        field.setBackground(white);
        field.setForeground(charcoal);
        field.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(sage),
            new EmptyBorder(8, 10, 8, 10)
        ));
        field.setAlignmentX(Component.LEFT_ALIGNMENT);
    }

    private void login() {

        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword());

        if (username.isEmpty() || password.isEmpty()) {

            JOptionPane.showMessageDialog(
                this,
                "Please enter username and password!"
            );

            return;
        }

        // Demo login credentials
        if (username.equals("admin") &&
            password.equals("admin123")) {

            JOptionPane.showMessageDialog(
                this,
                "Login Successful!"
            );

            dispose();
            new DashboardFrame();

        } else {

            JOptionPane.showMessageDialog(
                this,
                "Invalid Username or Password!"
            );
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new LoginFrame());
    }
}
