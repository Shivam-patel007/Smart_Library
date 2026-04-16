package src.gui;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.LineBorder;
import javax.swing.table.DefaultTableModel;
import src.model.user;
import src.service.UserService;
import java.util.List;
import java.util.Map;

public class UserDashboard extends JFrame {

    private user currentUser;
    private JPanel mainPanel;
    private DefaultTableModel issuedBooksModel;

    // Custom Rounded Button
    class RoundedButton extends JButton {
        public RoundedButton(String text) {
            super(text);
            setContentAreaFilled(false);
            setFocusPainted(false);
            setForeground(Color.WHITE);
            setFont(new Font("Segoe UI", Font.BOLD, 14));
            setBackground(new Color(41, 128, 185));
            setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        }

        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(getBackground());
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), 25, 25);
            super.paintComponent(g);
        }

        protected void paintBorder(Graphics g) {
            // Custom border
        }
    }

    // Custom Logout Button (Red)
    class LogoutButton extends JButton {
        public LogoutButton(String text) {
            super(text);
            setContentAreaFilled(false);
            setFocusPainted(false);
            setForeground(Color.WHITE);
            setFont(new Font("Segoe UI", Font.BOLD, 14));
            setBackground(new Color(192, 57, 43));
            setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        }

        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(getBackground());
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), 25, 25);
            super.paintComponent(g);
        }

        protected void paintBorder(Graphics g) {
            // Custom border
        }
    }

    public UserDashboard(user user) {
        this.currentUser = user;
        initializeUI();
    }

    private void initializeUI() {
        setTitle("User Dashboard - Library Management System");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // Background Panel with Image
        JPanel background = new JPanel() {
            private Image backgroundImage;

            {
                try {
                    backgroundImage = new ImageIcon("src/gui/image/userimage.jpg").getImage();
                } catch (Exception e) {
                    // If image not found, use solid color
                }
            }

            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.setColor(new Color(230, 240, 250));
                g.fillRect(0, 0, getWidth(), getHeight());

                if (backgroundImage != null) {
                    g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
                }

                // Add semi-transparent overlay
                Graphics2D g2 = (Graphics2D) g;
                g2.setColor(new Color(0, 0, 0, 80));
                g2.fillRect(0, 0, getWidth(), getHeight());
            }
        };

        background.setLayout(new BorderLayout(20, 20));
        setContentPane(background);

        // ===== TOP HEADER PANEL =====
        JPanel headerPanel = new JPanel() {
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setColor(new Color(41, 128, 185));
                g2.fillRect(0, 0, getWidth(), getHeight());
                g2.setColor(new Color(52, 152, 219));
                g2.setStroke(new java.awt.BasicStroke(2));
                g2.drawLine(0, getHeight() - 1, getWidth(), getHeight() - 1);
                super.paintComponent(g);
            }
        };
        headerPanel.setOpaque(false);
        headerPanel.setPreferredSize(new Dimension(0, 80));
        headerPanel.setLayout(new BorderLayout(20, 20));
        headerPanel.setBorder(BorderFactory.createEmptyBorder(10, 30, 10, 30));

        JLabel titleLabel = new JLabel("📚 Welcome to Library Management System");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));
        titleLabel.setForeground(Color.WHITE);

        JLabel logoutLabel = new JLabel();
        logoutLabel.setPreferredSize(new Dimension(150, 40));

        LogoutButton logoutBtn = new LogoutButton("Logout");
        logoutBtn.setPreferredSize(new Dimension(120, 40));
        logoutBtn.addActionListener(e -> handleLogout());

        headerPanel.add(titleLabel, BorderLayout.WEST);
        headerPanel.add(logoutBtn, BorderLayout.EAST);

        background.add(headerPanel, BorderLayout.NORTH);

        // ===== MAIN CONTENT PANEL =====
        mainPanel = new JPanel();
        mainPanel.setOpaque(false);
        mainPanel.setLayout(new BorderLayout(20, 20));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

        // ===== LEFT PANEL - USER INFO CARD =====
        JPanel userInfoPanel = createUserInfoCard();

        // ===== CENTER PANEL - ACTION BUTTONS & HISTORY =====
        JPanel centerPanel = new JPanel();
        centerPanel.setOpaque(false);
        centerPanel.setLayout(new BorderLayout(20, 20));

        // Action Buttons Panel
        JPanel actionPanel = createActionButtonsPanel();

        // History/Data Panel
        JPanel historyPanel = createHistoryPanel();

        centerPanel.add(actionPanel, BorderLayout.NORTH);
        centerPanel.add(historyPanel, BorderLayout.CENTER);

        mainPanel.add(userInfoPanel, BorderLayout.WEST);
        mainPanel.add(centerPanel, BorderLayout.CENTER);

        background.add(mainPanel, BorderLayout.CENTER);

        setVisible(true);
    }

    // Create User Information Card
    private JPanel createUserInfoCard() {
        JPanel cardPanel = new JPanel() {
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setColor(Color.WHITE);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
                g2.setColor(new Color(41, 128, 185));
                g2.setStroke(new java.awt.BasicStroke(3));
                g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 20, 20);
                super.paintComponent(g);
            }
        };
        cardPanel.setOpaque(false);
        cardPanel.setPreferredSize(new Dimension(300, 450));
        cardPanel.setLayout(new GridBagLayout());
        cardPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridwidth = GridBagConstraints.REMAINDER;
        gbc.insets = new Insets(10, 0, 10, 0);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Profile Icon
        JLabel profileIcon = new JLabel("👤");
        profileIcon.setFont(new Font("Segoe UI", Font.PLAIN, 60));
        profileIcon.setHorizontalAlignment(JLabel.CENTER);
        gbc.insets = new Insets(0, 0, 20, 0);
        cardPanel.add(profileIcon, gbc);

        // User Info Title
        JLabel infoTitle = new JLabel("User Profile");
        infoTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        infoTitle.setForeground(new Color(41, 128, 185));
        infoTitle.setHorizontalAlignment(JLabel.CENTER);
        gbc.insets = new Insets(10, 0, 15, 0);
        cardPanel.add(infoTitle, gbc);

        // Name
        JLabel nameLabel = new JLabel("Name:");
        nameLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        nameLabel.setForeground(new Color(100, 100, 100));
        gbc.insets = new Insets(5, 0, 2, 0);
        gbc.anchor = GridBagConstraints.WEST;
        cardPanel.add(nameLabel, gbc);

        JLabel nameValue = new JLabel(currentUser.getName());
        nameValue.setFont(new Font("Segoe UI", Font.BOLD, 14));
        nameValue.setForeground(new Color(41, 128, 185));
        gbc.insets = new Insets(0, 0, 10, 0);
        cardPanel.add(nameValue, gbc);

        // Course
        JLabel courseLabel = new JLabel("Course:");
        courseLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        courseLabel.setForeground(new Color(100, 100, 100));
        gbc.insets = new Insets(5, 0, 2, 0);
        cardPanel.add(courseLabel, gbc);

        JLabel courseValue = new JLabel(currentUser.getCourse());
        courseValue.setFont(new Font("Segoe UI", Font.BOLD, 14));
        courseValue.setForeground(new Color(41, 128, 185));
        gbc.insets = new Insets(0, 0, 10, 0);
        cardPanel.add(courseValue, gbc);

        // College
        JLabel collegeLabel = new JLabel("College:");
        collegeLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        collegeLabel.setForeground(new Color(100, 100, 100));
        gbc.insets = new Insets(5, 0, 2, 0);
        cardPanel.add(collegeLabel, gbc);

        JLabel collegeValue = new JLabel(currentUser.getCollege());
        collegeValue.setFont(new Font("Segoe UI", Font.BOLD, 14));
        collegeValue.setForeground(new Color(41, 128, 185));
        gbc.insets = new Insets(0, 0, 10, 0);
        cardPanel.add(collegeValue, gbc);

        // Email
        JLabel emailLabel = new JLabel("Email:");
        emailLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        emailLabel.setForeground(new Color(100, 100, 100));
        gbc.insets = new Insets(5, 0, 2, 0);
        cardPanel.add(emailLabel, gbc);

        JLabel emailValue = new JLabel(currentUser.getEmail());
        emailValue.setFont(new Font("Segoe UI", Font.BOLD, 14));
        emailValue.setForeground(new Color(41, 128, 185));
        gbc.insets = new Insets(0, 0, 10, 0);
        cardPanel.add(emailValue, gbc);

        // Contact
        JLabel contactLabel = new JLabel("Contact:");
        contactLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        contactLabel.setForeground(new Color(100, 100, 100));
        gbc.insets = new Insets(5, 0, 2, 0);
        cardPanel.add(contactLabel, gbc);

        JLabel contactValue = new JLabel(String.valueOf(currentUser.getContact()));
        contactValue.setFont(new Font("Segoe UI", Font.BOLD, 14));
        contactValue.setForeground(new Color(41, 128, 185));
        gbc.insets = new Insets(0, 0, 0, 0);
        gbc.weighty = 1.0;
        cardPanel.add(contactValue, gbc);

        return cardPanel;
    }

    // Create Action Buttons Panel
    private JPanel createActionButtonsPanel() {
        JPanel actionPanel = new JPanel() {
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setColor(Color.WHITE);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
                g2.setColor(new Color(41, 128, 185));
                g2.setStroke(new java.awt.BasicStroke(2));
                g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 20, 20);
                super.paintComponent(g);
            }
        };
        actionPanel.setOpaque(false);
        actionPanel.setLayout(new GridLayout(1, 3, 20, 20));
        actionPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        actionPanel.setPreferredSize(new Dimension(0, 120));

        // Issue Book Button
        RoundedButton issueBtn = new RoundedButton("📖 Issue Book");
        issueBtn.setBackground(new Color(46, 125, 50));
        issueBtn.addActionListener(e -> showIssueBookDialog());
        actionPanel.add(issueBtn);

        // Return Book Button
        RoundedButton returnBtn = new RoundedButton("↩️ Return Book");
        returnBtn.setBackground(new Color(230, 124, 115));
        returnBtn.addActionListener(e -> showReturnBookDialog());
        actionPanel.add(returnBtn);

        // View History Button
        RoundedButton historyBtn = new RoundedButton("📋 My Books History");
        historyBtn.setBackground(new Color(156, 39, 176));
        historyBtn.addActionListener(e -> showFullHistory());
        actionPanel.add(historyBtn);

        return actionPanel;
    }

    // Create History/Data Panel
    private JPanel createHistoryPanel() {
        JPanel historyPanel = new JPanel() {
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setColor(Color.WHITE);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
                g2.setColor(new Color(41, 128, 185));
                g2.setStroke(new java.awt.BasicStroke(2));
                g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 20, 20);
                super.paintComponent(g);
            }
        };
        historyPanel.setOpaque(false);
        historyPanel.setLayout(new BorderLayout());
        historyPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // Title
        JLabel titleLabel = new JLabel("📚 Currently Issued Books");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
        titleLabel.setForeground(new Color(41, 128, 185));
        titleLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));

        // Table
        String[] columns = { "Book ID", "Title", "Author", "Issued Date", "Due Date", "Status" };
        DefaultTableModel tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        JTable table = new JTable(tableModel);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        table.setRowHeight(25);
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
        table.getTableHeader().setBackground(new Color(41, 128, 185));
        table.getTableHeader().setForeground(Color.WHITE);
        table.setSelectionBackground(new Color(52, 152, 219));

        // Add sample data (In real implementation, fetch from database)
        loadIssuedBooks(tableModel);

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setOpaque(false);
        scrollPane.getViewport().setOpaque(true);
        scrollPane.setBorder(new LineBorder(new Color(200, 200, 200), 1));

        historyPanel.add(titleLabel, BorderLayout.NORTH);
        historyPanel.add(scrollPane, BorderLayout.CENTER);

        return historyPanel;
    }

    // Load issued books from database
    private void loadIssuedBooks(DefaultTableModel tableModel) {
        this.issuedBooksModel = tableModel;
        refreshIssuedBooks();
    }

    // Refresh issued books from database
    private void refreshIssuedBooks() {
        if (issuedBooksModel == null)
            return;

        issuedBooksModel.setRowCount(0); // Clear existing rows

        List<Map<String, Object>> books = UserService.getIssuedBooks(currentUser.getEmail());

        for (Map<String, Object> book : books) {
            issuedBooksModel.addRow(new Object[] {
                    book.get("book_id"),
                    book.get("title"),
                    book.get("author"),
                    book.get("issued_date"),
                    book.get("due_date"),
                    book.get("status")
            });
        }
    }

    /** Bottom row: primary action + Cancel — always visible outside scroll area. */
    private JPanel createDialogButtonRow(JDialog dialog, RoundedButton primaryBtn, RoundedButton cancelBtn) {
        JPanel row = new JPanel(new FlowLayout(FlowLayout.CENTER, 16, 0));
        row.setOpaque(true);
        row.setBackground(Color.WHITE);
        row.setBorder(BorderFactory.createEmptyBorder(12, 16, 16, 16));
        Dimension btnSize = new Dimension(160, 42);
        primaryBtn.setPreferredSize(btnSize);
        primaryBtn.setMinimumSize(btnSize);
        cancelBtn.setPreferredSize(btnSize);
        cancelBtn.setMinimumSize(btnSize);
        row.add(primaryBtn);
        row.add(cancelBtn);
        if (primaryBtn.isEnabled()) {
            dialog.getRootPane().setDefaultButton(primaryBtn);
        } else {
            dialog.getRootPane().setDefaultButton(cancelBtn);
        }
        return row;
    }

    // Issue Book Dialog
    private void showIssueBookDialog() {
        JDialog dialog = new JDialog(this, "Issue a Book", true);
        dialog.setSize(550, 450);
        dialog.setLocationRelativeTo(this);
        dialog.setResizable(true);
        dialog.setLayout(new BorderLayout());

        JPanel panel = new JPanel();
        panel.setLayout(new GridBagLayout());
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 10, 20));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridwidth = GridBagConstraints.REMAINDER;

        // Title
        JLabel titleLabel = new JLabel("Issue a Book");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        titleLabel.setForeground(new Color(41, 128, 185));
        panel.add(titleLabel, gbc);

        // Book Selection
        JLabel bookLabel = new JLabel("Select Book:");
        bookLabel.setFont(new Font("Segoe UI", Font.BOLD, 13));
        bookLabel.setForeground(new Color(60, 120, 180));
        panel.add(bookLabel, gbc);

        // Load available books from database
        List<Map<String, Object>> availableBooks = UserService.getAllAvailableBooks();

        if (availableBooks.isEmpty()) {
            JLabel noBooks = new JLabel("No books available for issuing!");
            noBooks.setFont(new Font("Segoe UI", Font.PLAIN, 12));
            noBooks.setForeground(new Color(192, 57, 43));
            panel.add(noBooks, gbc);

            gbc.weighty = 1.0;
            panel.add(Box.createVerticalGlue(), gbc);

            RoundedButton issueDisabled = new RoundedButton("Issue Book");
            issueDisabled.setBackground(new Color(150, 150, 150));
            issueDisabled.setEnabled(false);
            RoundedButton cancelOnly = new RoundedButton("Cancel");
            cancelOnly.setBackground(new Color(192, 57, 43));
            cancelOnly.addActionListener(e -> dialog.dispose());
            JPanel south = createDialogButtonRow(dialog, issueDisabled, cancelOnly);

            JScrollPane scroll = new JScrollPane(panel);
            scroll.setBorder(null);
            scroll.getViewport().setBackground(Color.WHITE);
            dialog.add(scroll, BorderLayout.CENTER);
            dialog.add(south, BorderLayout.SOUTH);
            dialog.setVisible(true);
            return;
        }

        String[] bookTitles = availableBooks.stream()
                .map(b -> b.get("title").toString())
                .toArray(String[]::new);

        final int[] selectedBookIds = { -1 };
        final JLabel authorValue = new JLabel("Author: ");
        authorValue.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        authorValue.setForeground(new Color(100, 100, 100));

        JComboBox<String> bookCombo = new JComboBox<>(bookTitles);
        bookCombo.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        bookCombo.setMaximumSize(new Dimension(Integer.MAX_VALUE, 35));

        bookCombo.addActionListener(e -> {
            int selectedIndex = bookCombo.getSelectedIndex();
            if (selectedIndex >= 0 && selectedIndex < availableBooks.size()) {
                Map<String, Object> selectedBook = availableBooks.get(selectedIndex);
                selectedBookIds[0] = (int) selectedBook.get("id");
                authorValue.setText("Author: " + selectedBook.get("author"));
            }
        });

        if (availableBooks.size() > 0) {
            selectedBookIds[0] = (int) availableBooks.get(0).get("id");
            authorValue.setText("Author: " + availableBooks.get(0).get("author"));
        }

        gbc.ipady = 8;
        panel.add(bookCombo, gbc);
        gbc.ipady = 0;

        // Author Info
        authorValue.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        panel.add(authorValue, gbc);

        // Duration
        JLabel durationLabel = new JLabel("Issue Duration (Days):");
        durationLabel.setFont(new Font("Segoe UI", Font.BOLD, 13));
        durationLabel.setForeground(new Color(60, 120, 180));
        panel.add(durationLabel, gbc);

        JTextField durationField = new JTextField("14", 20);
        durationField.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        durationField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 35));
        gbc.ipady = 8;
        panel.add(durationField, gbc);
        gbc.ipady = 0;

        // Info message
        JLabel infoLabel = new JLabel("ℹ️ Default duration is 14 days. Adjust as needed.");
        infoLabel.setFont(new Font("Segoe UI", Font.ITALIC, 11));
        infoLabel.setForeground(new Color(100, 100, 100));
        panel.add(infoLabel, gbc);

        RoundedButton submitBtn = new RoundedButton("Issue Book");
        submitBtn.setBackground(new Color(46, 125, 50));
        submitBtn.addActionListener(e -> {
            try {
                if (selectedBookIds[0] == -1) {
                    JOptionPane.showMessageDialog(dialog, "Please select a book!", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                String durationText = durationField.getText().trim();
                if (durationText.isEmpty()) {
                    JOptionPane.showMessageDialog(dialog, "Please enter duration!", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                int days = Integer.parseInt(durationText);

                if (days <= 0) {
                    JOptionPane.showMessageDialog(dialog, "Duration must be greater than 0!", "Error",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                }

                if (days > 365) {
                    JOptionPane.showMessageDialog(dialog, "Duration cannot exceed 365 days!", "Error",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                }

                boolean success = UserService.issueBook(currentUser.getEmail(), selectedBookIds[0], days);

                if (success) {
                    JOptionPane.showMessageDialog(dialog,
                            "✓ Book issued successfully!\nDue Date: " + days + " days from today", "Success",
                            JOptionPane.INFORMATION_MESSAGE);
                    refreshIssuedBooks();
                    dialog.dispose();
                } else {
                    JOptionPane.showMessageDialog(dialog, "Failed to issue book! Please try again.", "Error",
                            JOptionPane.ERROR_MESSAGE);
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(dialog, "Please enter a valid number for duration!", "Error",
                        JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(dialog, "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        RoundedButton cancelBtn = new RoundedButton("Cancel");
        cancelBtn.setBackground(new Color(192, 57, 43));
        cancelBtn.addActionListener(e -> dialog.dispose());

        gbc.weighty = 1.0;
        panel.add(Box.createVerticalGlue(), gbc);

        JPanel south = createDialogButtonRow(dialog, submitBtn, cancelBtn);

        JScrollPane scroll = new JScrollPane(panel);
        scroll.setBorder(null);
        scroll.getViewport().setBackground(Color.WHITE);
        dialog.add(scroll, BorderLayout.CENTER);
        dialog.add(south, BorderLayout.SOUTH);
        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);
    }

    // Return Book Dialog
    private void showReturnBookDialog() {
        JDialog dialog = new JDialog(this, "Return a Book", true);
        dialog.setSize(550, 450);
        dialog.setLocationRelativeTo(this);
        dialog.setResizable(true);
        dialog.setLayout(new BorderLayout());

        JPanel panel = new JPanel();
        panel.setLayout(new GridBagLayout());
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 10, 20));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridwidth = GridBagConstraints.REMAINDER;

        // Title
        JLabel titleLabel = new JLabel("Return a Book");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        titleLabel.setForeground(new Color(41, 128, 185));
        panel.add(titleLabel, gbc);

        // Book Selection
        JLabel bookLabel = new JLabel("Select Book to Return:");
        bookLabel.setFont(new Font("Segoe UI", Font.BOLD, 13));
        bookLabel.setForeground(new Color(60, 120, 180));
        panel.add(bookLabel, gbc);

        // Load user's issued books from database (same flow as Issue: handle empty before combo)
        List<Map<String, Object>> userBooks = UserService.getIssuedBooks(currentUser.getEmail());

        if (userBooks.isEmpty()) {
            JLabel noBookLabel = new JLabel("No books issued yet. Use Issue Book to borrow one first.");
            noBookLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
            noBookLabel.setForeground(new Color(192, 57, 43));
            panel.add(noBookLabel, gbc);

            gbc.weighty = 1.0;
            panel.add(Box.createVerticalGlue(), gbc);

            RoundedButton returnDisabled = new RoundedButton("Return Book");
            returnDisabled.setBackground(new Color(150, 150, 150));
            returnDisabled.setEnabled(false);
            RoundedButton cancelEmpty = new RoundedButton("Cancel");
            cancelEmpty.setBackground(new Color(192, 57, 43));
            cancelEmpty.addActionListener(e -> dialog.dispose());
            JPanel southEmpty = createDialogButtonRow(dialog, returnDisabled, cancelEmpty);

            JScrollPane scrollEmpty = new JScrollPane(panel);
            scrollEmpty.setBorder(null);
            scrollEmpty.getViewport().setBackground(Color.WHITE);
            dialog.add(scrollEmpty, BorderLayout.CENTER);
            dialog.add(southEmpty, BorderLayout.SOUTH);
            dialog.setLocationRelativeTo(this);
            dialog.setVisible(true);
            return;
        }

        String[] bookTitles = userBooks.stream()
                .map(b -> b.get("title").toString())
                .toArray(String[]::new);

        final JLabel metaLabel = new JLabel(" ");
        metaLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        metaLabel.setForeground(new Color(100, 100, 100));

        JComboBox<String> bookCombo = new JComboBox<>(bookTitles);
        bookCombo.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        bookCombo.setMaximumSize(new Dimension(Integer.MAX_VALUE, 35));

        // Do not rely on getSelectedIndex() before the combo is shown (can be -1); always sync row 0 first.
        java.util.function.Consumer<Integer> updateMetaForRow = idx -> {
            if (idx >= 0 && idx < userBooks.size()) {
                Map<String, Object> row = userBooks.get(idx);
                Object due = row.get("due_date");
                metaLabel.setText("Author: " + row.get("author") + "  |  Due: " + (due != null ? due : "—"));
            }
        };

        bookCombo.addActionListener(e -> updateMetaForRow.accept(bookCombo.getSelectedIndex()));

        gbc.ipady = 8;
        panel.add(bookCombo, gbc);
        gbc.ipady = 0;

        bookCombo.setSelectedIndex(0);
        updateMetaForRow.accept(0);

        panel.add(metaLabel, gbc);

        // Book Condition
        JLabel conditionLabel = new JLabel("Book Condition:");
        conditionLabel.setFont(new Font("Segoe UI", Font.BOLD, 13));
        conditionLabel.setForeground(new Color(60, 120, 180));
        panel.add(conditionLabel, gbc);

        JComboBox<String> conditionCombo = new JComboBox<>(new String[] { "Excellent", "Good", "Fair", "Poor" });
        conditionCombo.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        conditionCombo.setMaximumSize(new Dimension(Integer.MAX_VALUE, 35));
        gbc.ipady = 8;
        panel.add(conditionCombo, gbc);
        gbc.ipady = 0;

        // Remarks
        JLabel remarksLabel = new JLabel("Remarks (Optional):");
        remarksLabel.setFont(new Font("Segoe UI", Font.BOLD, 13));
        remarksLabel.setForeground(new Color(60, 120, 180));
        panel.add(remarksLabel, gbc);

        JTextField remarksField = new JTextField("No issues", 20);
        remarksField.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        remarksField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 35));
        gbc.ipady = 8;
        panel.add(remarksField, gbc);
        gbc.ipady = 0;

        // Info message
        JLabel infoLabel = new JLabel("ℹ️ Fine will be calculated if book is returned late.");
        infoLabel.setFont(new Font("Segoe UI", Font.ITALIC, 11));
        infoLabel.setForeground(new Color(100, 100, 100));
        panel.add(infoLabel, gbc);

        RoundedButton submitBtn = new RoundedButton("Return Book");
        submitBtn.setBackground(new Color(46, 125, 50));
        submitBtn.addActionListener(e -> {
            try {
                int row = bookCombo.getSelectedIndex();
                if (row < 0 || row >= userBooks.size()) {
                    JOptionPane.showMessageDialog(dialog, "Please select a book!", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                int issuedRowId = ((Number) userBooks.get(row).get("id")).intValue();

                String condition = (String) conditionCombo.getSelectedItem();
                String remarks = remarksField.getText().trim();

                boolean success = UserService.returnBook(currentUser.getEmail(), issuedRowId, condition, remarks);

                if (success) {
                    JOptionPane.showMessageDialog(dialog,
                            "✓ Book returned successfully!\nCheck History for fine details.", "Success",
                            JOptionPane.INFORMATION_MESSAGE);
                    refreshIssuedBooks();
                    dialog.dispose();
                } else {
                    JOptionPane.showMessageDialog(dialog, "Failed to return book! Please try again.", "Error",
                            JOptionPane.ERROR_MESSAGE);
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(dialog, "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        RoundedButton cancelBtn = new RoundedButton("Cancel");
        cancelBtn.setBackground(new Color(192, 57, 43));
        cancelBtn.addActionListener(e -> dialog.dispose());

        gbc.weighty = 1.0;
        panel.add(Box.createVerticalGlue(), gbc);

        JPanel south = createDialogButtonRow(dialog, submitBtn, cancelBtn);

        JScrollPane scroll = new JScrollPane(panel);
        scroll.setBorder(null);
        scroll.getViewport().setBackground(Color.WHITE);
        dialog.add(scroll, BorderLayout.CENTER);
        dialog.add(south, BorderLayout.SOUTH);
        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);
    }

    // Show Full History
    private void showFullHistory() {
        JDialog dialog = new JDialog(this, "Book History", true);
        dialog.setSize(800, 500);
        dialog.setLocationRelativeTo(this);

        String[] columns = { "Book ID", "Title", "Author", "Issued Date", "Returned Date", "Days", "Fine (₹)" };
        DefaultTableModel tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        // Fetch history from database
        List<Map<String, Object>> history = UserService.getBookHistory(currentUser.getEmail());

        for (Map<String, Object> record : history) {
            tableModel.addRow(new Object[] {
                    record.get("book_id"),
                    record.get("title"),
                    record.get("author"),
                    record.get("issued_date"),
                    record.get("returned_date"),
                    record.get("days"),
                    "₹" + record.get("fine")
            });
        }

        JTable table = new JTable(tableModel);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        table.setRowHeight(25);
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
        table.getTableHeader().setBackground(new Color(41, 128, 185));
        table.getTableHeader().setForeground(Color.WHITE);
        table.setSelectionBackground(new Color(52, 152, 219));

        JScrollPane scrollPane = new JScrollPane(table);
        dialog.setContentPane(scrollPane);
        dialog.setVisible(true);
    }

    // Handle Logout
    private void handleLogout() {
        int response = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to logout?",
                "Confirm Logout",
                JOptionPane.YES_NO_OPTION);

        if (response == JOptionPane.YES_OPTION) {

            // Navigate back to login
            new loginGUI().setVisible(true);
            this.dispose();
        }
    }

    public static void main(String[] args) {
        // For testing purposes
        SwingUtilities.invokeLater(() -> {
            user testUser = new user("John Doe", "john@example.com", "password", "B.Tech CSE", "ABC University",
                    9876543210L);
            new UserDashboard(testUser);
        });
    }
}