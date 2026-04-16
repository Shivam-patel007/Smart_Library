package src.gui;

import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

import src.model.user;
import src.service.UserService;

public class RegisterGUI extends JFrame {
    private JTextField usernameField;
    private JTextField collegeField;
    private JComboBox<String> courseCombo;
    private JTextField emailField;
    private JTextField contactField;
    private JPasswordField passwordField;
    private JPasswordField confirmPasswordField;

    public RegisterGUI() {
        setTitle("Smart Library Management System - Register");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setUndecorated(false);
        setLayout(new GridLayout(1, 2));

        // Left panel with logo and welcome message
        JPanel leftPanel = new JPanel();
        leftPanel.setBackground(new Color(38, 73, 122)); // Deep sea blue
        leftPanel.setLayout(new BoxLayout(leftPanel, BoxLayout.Y_AXIS));
        leftPanel.setBorder(BorderFactory.createEmptyBorder(40, 30, 40, 30));

        ImageIcon logoIcon = new ImageIcon("src/gui/image/frontimage.png");
        Image scaledLogo = logoIcon.getImage().getScaledInstance(500, 400, Image.SCALE_SMOOTH);
        logoIcon = new ImageIcon(scaledLogo);

        JLabel logoLabel = new JLabel(logoIcon);
        logoLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel welcomeLabel = new JLabel("Smart Library");
        welcomeLabel.setFont(new Font("Segoe UI", Font.BOLD, 48));
        welcomeLabel.setForeground(Color.WHITE);
        welcomeLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitleLabel = new JLabel("Join our community");
        subtitleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 32));
        subtitleLabel.setForeground(new Color(200, 220, 255));
        subtitleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel descLabel = new JLabel("Create an account to get started");
        descLabel.setFont(new Font("Segoe UI", Font.PLAIN, 20));
        descLabel.setForeground(new Color(180, 200, 230));
        descLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        leftPanel.add(Box.createVerticalGlue());
        leftPanel.add(logoLabel);
        leftPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        leftPanel.add(welcomeLabel);
        leftPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        leftPanel.add(subtitleLabel);
        leftPanel.add(Box.createRigidArea(new Dimension(0, 5)));
        leftPanel.add(descLabel);
        leftPanel.add(Box.createVerticalGlue());

        // Right panel with registration form
        JPanel rightPanel = new JPanel();
        rightPanel.setBackground(new Color(224, 236, 255)); // Light pastel blue
        rightPanel.setLayout(new BoxLayout(rightPanel, BoxLayout.Y_AXIS));
        rightPanel.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));

        JPanel formPanel = new JPanel();
        formPanel.setLayout(new BoxLayout(formPanel, BoxLayout.Y_AXIS));
        formPanel.setBackground(new Color(255, 255, 255));
        formPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(42, 120, 210), 2),
                BorderFactory.createEmptyBorder(30, 30, 30, 30)));
        formPanel.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Title
        JLabel registerLabel = new JLabel("Create New Account");
        registerLabel.setFont(new Font("Segoe UI", Font.BOLD, 42));
        registerLabel.setForeground(new Color(33, 37, 41));
        registerLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        formPanel.add(registerLabel);
        formPanel.add(Box.createRigidArea(new Dimension(0, 25)));

        // Username Field
        JLabel usernameLabel = new JLabel("Username");
        usernameLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
        usernameLabel.setForeground(new Color(60, 120, 180));
        formPanel.add(usernameLabel);

        usernameField = new JTextField();
        usernameField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        usernameField.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        usernameField.setBackground(Color.WHITE);
        usernameField.setForeground(new Color(33, 37, 41));
        usernameField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(180, 185, 190), 1),
                BorderFactory.createEmptyBorder(5, 10, 5, 10)));
        formPanel.add(usernameField);
        formPanel.add(Box.createRigidArea(new Dimension(0, 12)));

        // College Field
        JLabel collegeLabel = new JLabel("College");
        collegeLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
        collegeLabel.setForeground(new Color(60, 120, 180));
        formPanel.add(collegeLabel);

        collegeField = new JTextField();
        collegeField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        collegeField.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        collegeField.setBackground(Color.WHITE);
        collegeField.setForeground(new Color(33, 37, 41));
        collegeField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(180, 185, 190), 1),
                BorderFactory.createEmptyBorder(5, 10, 5, 10)));
        formPanel.add(collegeField);
        formPanel.add(Box.createRigidArea(new Dimension(0, 12)));

        // Course ComboBox
        JLabel courseLabel = new JLabel("Course");
        courseLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
        courseLabel.setForeground(new Color(60, 120, 180));
        formPanel.add(courseLabel);

        String[] courses = { "B.Tech","BCA" ,"B.Sc", "B.A", "B.Com", "M.Tech", "M.Sc", "M.A", "Other" };
        courseCombo = new JComboBox<>(courses);
        courseCombo.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        courseCombo.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        courseCombo.setBackground(Color.WHITE);
        courseCombo.setForeground(new Color(33, 37, 41));
        formPanel.add(courseCombo);
        formPanel.add(Box.createRigidArea(new Dimension(0, 12)));

        // Email Field
        JLabel emailLabel = new JLabel("Email Address");
        emailLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
        emailLabel.setForeground(new Color(60, 120, 180));
        formPanel.add(emailLabel);

        emailField = new JTextField();
        emailField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        emailField.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        emailField.setBackground(Color.WHITE);
        emailField.setForeground(new Color(33, 37, 41));
        emailField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(180, 185, 190), 1),
                BorderFactory.createEmptyBorder(5, 10, 5, 10)));
        formPanel.add(emailField);
        formPanel.add(Box.createRigidArea(new Dimension(0, 12)));

        // Contact Field
        JLabel contactLabel = new JLabel("Contact Number");
        contactLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
        contactLabel.setForeground(new Color(60, 120, 180));
        formPanel.add(contactLabel);

        contactField = new JTextField();
        contactField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        contactField.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        contactField.setBackground(Color.WHITE);
        contactField.setForeground(new Color(33, 37, 41));
        contactField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(180, 185, 190), 1),
                BorderFactory.createEmptyBorder(5, 10, 5, 10)));
        formPanel.add(contactField);
        formPanel.add(Box.createRigidArea(new Dimension(0, 12)));

        // Password Field
        JLabel passwordLabel = new JLabel("Password");
        passwordLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
        passwordLabel.setForeground(new Color(60, 120, 180));
        formPanel.add(passwordLabel);

        passwordField = new JPasswordField();
        passwordField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        passwordField.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        passwordField.setBackground(Color.WHITE);
        passwordField.setForeground(new Color(33, 37, 41));
        passwordField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(180, 185, 190), 1),
                BorderFactory.createEmptyBorder(5, 10, 5, 10)));
        formPanel.add(passwordField);
        formPanel.add(Box.createRigidArea(new Dimension(0, 12)));

        // Confirm Password Field
        JLabel confirmPassLabel = new JLabel("Confirm Password");
        confirmPassLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
        confirmPassLabel.setForeground(new Color(60, 120, 180));
        formPanel.add(confirmPassLabel);

        confirmPasswordField = new JPasswordField();
        confirmPasswordField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        confirmPasswordField.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        confirmPasswordField.setBackground(Color.WHITE);
        confirmPasswordField.setForeground(new Color(33, 37, 41));
        confirmPasswordField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(180, 185, 190), 1),
                BorderFactory.createEmptyBorder(5, 10, 5, 10)));
        formPanel.add(confirmPasswordField);
        formPanel.add(Box.createRigidArea(new Dimension(0, 25)));

        // Button Panel
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 20, 0));
        buttonPanel.setOpaque(false);

        JButton registerButton = new JButton("Register");
        registerButton.setPreferredSize(new Dimension(180, 50));
        registerButton.setBackground(new Color(40, 167, 69)); // Green color
        registerButton.setFont(new Font("Segoe UI", Font.BOLD, 18));
        registerButton.setForeground(Color.WHITE);
        registerButton.setFocusPainted(false);
        registerButton.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        registerButton.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(30, 130, 50), 1),
                BorderFactory.createEmptyBorder(8, 8, 8, 8)));

        JButton logoutButton = new JButton("Logout");
        logoutButton.setPreferredSize(new Dimension(180, 50));
        logoutButton.setBackground(new Color(220, 53, 69)); // Red color
        logoutButton.setFont(new Font("Segoe UI", Font.BOLD, 18));
        logoutButton.setForeground(Color.WHITE);
        logoutButton.setFocusPainted(false);
        logoutButton.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        logoutButton.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(180, 35, 50), 1),
                BorderFactory.createEmptyBorder(8, 8, 8, 8)));

        buttonPanel.add(registerButton);
        buttonPanel.add(logoutButton);

        formPanel.add(buttonPanel);

        rightPanel.add(Box.createVerticalStrut(20));
        rightPanel.add(formPanel);
        rightPanel.add(Box.createVerticalGlue());

        add(leftPanel);
        add(rightPanel);

        // Button Actions
        registerButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                handleRegistration();
            }
        });

        logoutButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                handleLogout();
            }
        });

        setVisible(true);
    }

    private void handleRegistration() {
        // Get all field values
        String username = usernameField.getText().trim();
        String college = collegeField.getText().trim();
        String course = (String) courseCombo.getSelectedItem();
        String email = emailField.getText().trim();
        String contactStr = contactField.getText().trim();
        String password = new String(passwordField.getPassword());
        String confirmPassword = new String(confirmPasswordField.getPassword());

        // Validation
        if (username.isEmpty() || college.isEmpty() || email.isEmpty() 
                || contactStr.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "All fields are required!", 
                    "Input Error", JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (!password.equals(confirmPassword)) {
            JOptionPane.showMessageDialog(this, "Passwords do not match!", 
                    "Password Error", JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (password.length() < 6) {
            JOptionPane.showMessageDialog(this, "Password must be at least 6 characters long!", 
                    "Password Error", JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (!email.contains("@") || !email.contains(".")) {
            JOptionPane.showMessageDialog(this, "Please enter a valid email address!", 
                    "Email Error", JOptionPane.WARNING_MESSAGE);
            return;
        }

        long contact;
        try {
            contact = Long.parseLong(contactStr);
            if (contactStr.length() < 10) {
                throw new NumberFormatException();
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Please enter a valid contact number (at least 10 digits)!", 
                    "Contact Error", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // Create user object and register
        user newUser = new user(username, email, password, course, college, contact);
        
        if (UserService.registerUser(newUser)) {
            JOptionPane.showMessageDialog(this, 
                    "Registration successful! Welcome to Smart Library Management System.", 
                    "Success", JOptionPane.INFORMATION_MESSAGE);
            
            // Navigate back to login
            new loginGUI();
            this.dispose();
        } else {
            JOptionPane.showMessageDialog(this, 
                    "Registration failed! Email might already be registered. Please try with a different email.", 
                    "Registration Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void handleLogout() {
        int option = JOptionPane.showConfirmDialog(this, 
                "Do you want to go back to login?", 
                "Confirm", 
                JOptionPane.YES_NO_OPTION, 
                JOptionPane.QUESTION_MESSAGE);
        
        if (option == JOptionPane.YES_OPTION) {
            new loginGUI().setVisible(true);
            this.dispose();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new RegisterGUI();
            }
        });
    }
}