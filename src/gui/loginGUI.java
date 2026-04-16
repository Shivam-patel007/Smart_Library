package src.gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

import src.model.user;
import src.service.Authservice;

public class loginGUI extends JFrame {
    JTextField usernameField;
    JPasswordField passwordField;
    JComboBox<String> usertype;
    JButton registerButton;

    public loginGUI() {
        setTitle("Smart Library Management System - Login");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setExtendedState(JFrame.MAXIMIZED_BOTH); // open maximized
        setUndecorated(false); // keep title bar in full screen mode
        setLayout(new GridLayout(1, 2));

        // Left panel styling
        JPanel leftpanel = new JPanel();
        leftpanel.setBackground(new Color(38, 73, 122)); // deep sea blue
        leftpanel.setLayout(new BoxLayout(leftpanel, BoxLayout.Y_AXIS));
        leftpanel.setBorder(BorderFactory.createEmptyBorder(40, 30, 40, 30));

        ImageIcon logoIcon = new ImageIcon("src/gui/image/frontimage.png");
        Image scaledLogo = logoIcon.getImage().getScaledInstance(600, 500, Image.SCALE_SMOOTH);
        logoIcon = new ImageIcon(scaledLogo);

        JLabel logoLabel = new JLabel(logoIcon);
        logoLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel welcomeLabel = new JLabel("Smart Library");
        welcomeLabel.setFont(new Font("Segoe UI", Font.BOLD, 50));
        welcomeLabel.setForeground(Color.WHITE);
        welcomeLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitleLabel = new JLabel("Manage books and users easily");
        subtitleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 36));
        subtitleLabel.setForeground(new Color(200, 220, 255));
        subtitleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        leftpanel.add(Box.createVerticalGlue());
        leftpanel.add(logoLabel);
        leftpanel.add(Box.createRigidArea(new Dimension(0, 20)));
        leftpanel.add(welcomeLabel);
        leftpanel.add(Box.createRigidArea(new Dimension(0, 10)));
        leftpanel.add(subtitleLabel);
        leftpanel.add(Box.createVerticalGlue());

        // Right panel styling with flat color

        JPanel rightpanel = new JPanel();
        rightpanel.setBackground(new Color(224, 236, 255)); // light pastel blue
        rightpanel.setLayout(new BoxLayout(rightpanel, BoxLayout.Y_AXIS));
        rightpanel.setBorder(BorderFactory.createEmptyBorder(40, 40, 40, 40));

        JPanel formPanel = new JPanel();
        formPanel.setLayout(new BoxLayout(formPanel, BoxLayout.Y_AXIS));
        formPanel.setBackground(new Color(255, 255, 255));
        formPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(42, 120, 210), 2),
                BorderFactory.createEmptyBorder(25, 25, 25, 25)));
        formPanel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel loginLabel = new JLabel("Login to Your Account");
        loginLabel.setFont(new Font("Segoe UI", Font.BOLD, 50));
        loginLabel.setForeground(new Color(33, 37, 41));
        loginLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel usernameLabel = new JLabel("Email-ID");
        usernameLabel.setFont(new Font("Segoe UI", Font.BOLD, 25));
        usernameLabel.setForeground(new Color(33, 37, 41));
        usernameLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        usernameField = new JTextField();
        usernameField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        usernameField.setFont(new Font("Segoe UI", Font.PLAIN, 24));
        usernameField.setBackground(Color.WHITE);
        usernameField.setForeground(new Color(33, 37, 41));
        usernameField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(180, 185, 190), 1),
                BorderFactory.createEmptyBorder(4, 6, 4, 6)));

        JLabel passwordLabel = new JLabel("Password");
        passwordLabel.setFont(new Font("Segoe UI", Font.BOLD, 25));
        passwordLabel.setForeground(new Color(33, 37, 41));
        passwordLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        passwordField = new JPasswordField();
        passwordField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        passwordField.setFont(new Font("Segoe UI", Font.PLAIN, 24));
        passwordField.setBackground(Color.WHITE);
        passwordField.setForeground(new Color(33, 37, 41));
        passwordField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(180, 185, 190), 1),
                BorderFactory.createEmptyBorder(4, 6, 4, 6)));

        JLabel typeLabel = new JLabel("User Type");
        typeLabel.setFont(new Font("Segoe UI", Font.BOLD, 25));
        typeLabel.setForeground(new Color(33, 37, 41));
        typeLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        String[] userTypes = { "Admin", "User" };
        usertype = new JComboBox<>(userTypes);
        usertype.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        usertype.setFont(new Font("Segoe UI", Font.PLAIN, 24));
        usertype.setBackground(Color.WHITE);

        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 20, 0));
        buttonPanel.setOpaque(false);

        JButton loginButton = new JButton("Login");
        loginButton.setPreferredSize(new Dimension(150, 50));
        loginButton.setBackground(new Color(0, 128, 255));
        loginButton.setFont(new Font("Segoe UI", Font.BOLD, 25));
        loginButton.setForeground(Color.WHITE);
        loginButton.setFocusPainted(false);
        loginButton.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(0, 90, 190), 1),
                BorderFactory.createEmptyBorder(5, 5, 5, 5)));

        registerButton = new JButton("Register");
        registerButton.setPreferredSize(new Dimension(150, 50));
        registerButton.setBackground(new Color(23, 162, 184));
        registerButton.setFont(new Font("Segoe UI", Font.BOLD, 25));
        registerButton.setForeground(Color.WHITE);
        registerButton.setFocusPainted(false);
        registerButton.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(7, 120, 145), 1),
                BorderFactory.createEmptyBorder(5, 5, 5, 5)));

        buttonPanel.add(loginButton);
        buttonPanel.add(registerButton);

        formPanel.add(loginLabel);
        formPanel.add(Box.createRigidArea(new Dimension(0, 25)));
        formPanel.add(usernameLabel);
        formPanel.add(Box.createRigidArea(new Dimension(0, 8)));
        formPanel.add(usernameField);
        formPanel.add(Box.createRigidArea(new Dimension(0, 16)));
        formPanel.add(passwordLabel);
        formPanel.add(Box.createRigidArea(new Dimension(0, 8)));
        formPanel.add(passwordField);
        formPanel.add(Box.createRigidArea(new Dimension(0, 16)));
        formPanel.add(typeLabel);
        formPanel.add(Box.createRigidArea(new Dimension(0, 8)));
        formPanel.add(usertype);
        formPanel.add(Box.createRigidArea(new Dimension(0, 24)));
        formPanel.add(buttonPanel);

        rightpanel.add(formPanel);
        rightpanel.add(Box.createVerticalGlue());

        loginButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String user = usernameField.getText();
                String password = new String(passwordField.getPassword());
                String type = usertype.getSelectedItem().toString();

                if (type.equals("Admin")) {
                    String result = Authservice.adminLogin(user, password);
                    if (result.equals("Admin")) {
                        new AdminDashboard();
                        dispose();
                    } else {
                        JOptionPane.showMessageDialog(null, "Invalid admin credentials.");
                    }
                } else if (type.equals("User")) {
                    // Use the new method that returns user object with all details
                    user loggedInUser = Authservice.loginAndGetUser(user, password);

                    if (loggedInUser != null) {
                        // User authenticated successfully - open dashboard with real user data
                        new UserDashboard(loggedInUser);
                        dispose();
                    } else {
                        JOptionPane.showMessageDialog(null, "Invalid user credentials.", "Login Failed",
                                JOptionPane.ERROR_MESSAGE);
                    }
                } else {
                    JOptionPane.showMessageDialog(null, "Please select user type.", "Selection Error",
                            JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        registerButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new RegisterGUI();
                dispose();
            }
        });

        add(leftpanel);
        add(rightpanel);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new loginGUI().setVisible(true);
            }
        });
    }

}
