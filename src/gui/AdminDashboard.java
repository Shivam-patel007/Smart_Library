package src.gui;

import javax.swing.*;
import java.awt.*;  
import java.awt.event.*;
import java.util.List;
import src.service.AdminService;
import src.model.user;
import src.model.book;
import src.model.admins;
import javax.swing.table.DefaultTableModel;



public class AdminDashboard extends JFrame {

    // Custom Rounded Button
    class RoundedButton extends JButton {
        public RoundedButton(String text) {
            super(text);
            setContentAreaFilled(false);
            setFocusPainted(false);
            setForeground(Color.WHITE);
            setFont(new Font("Segoe UI", Font.BOLD, 16));
        }

        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(getBackground());
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), 30, 30);
            super.paintComponent(g);
        }
    }

    public AdminDashboard() {

        setTitle("Admin Dashboard");
        setExtendedState(JFrame.MAXIMIZED_BOTH); // Fullscreen
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // Background Panel with Image
        JPanel background = new JPanel() {
            private Image backgroundImage = new ImageIcon("src/gui/image/adminimage.jpg").getImage();
            
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                if (backgroundImage != null) {
                    g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
                }
                // Add semi-transparent overlay for better text readability
                Graphics2D g2 = (Graphics2D) g;
                g2.setColor(new Color(0, 0, 0, 100));
                g2.fillRect(0, 0, getWidth(), getHeight());
            }
        };

        background.setLayout(new GridBagLayout());
        setContentPane(background);

        // Glass Panel
        JPanel glassPanel = new JPanel() {
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setColor(new Color(255, 255, 255, 200)); // Semi-transparent white
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 30, 30);
                super.paintComponent(g);
            }
        };

        glassPanel.setOpaque(false);
        glassPanel.setPreferredSize(new Dimension(400, 400));
        glassPanel.setLayout(new GridLayout(6, 1, 10, 10));

        // Admin Info
        admins adminInfo = AdminService.getAdminInfo();
        String adminName = adminInfo != null ? adminInfo.getName() : "Admin";
        String adminEmail = adminInfo != null ? adminInfo.getEmail() : "admin@gmail.com";
        String adminContact = adminInfo != null ? adminInfo.getContact() : "9876543210";
        
        JLabel name = new JLabel("Admin: " + adminName, JLabel.CENTER);
        JLabel email = new JLabel("Email: " + adminEmail, JLabel.CENTER);
        JLabel contact = new JLabel("Contact: " + adminContact, JLabel.CENTER);

        JLabel[] labels = {name, email, contact};

        for (JLabel lbl : labels) {
            lbl.setForeground(Color.BLACK);
            lbl.setFont(new Font("Segoe UI", Font.BOLD, 16));
        }

        // Buttons
        RoundedButton userBtn = new RoundedButton("See User Data");
        RoundedButton bookBtn = new RoundedButton("See All Books");
        RoundedButton logoutBtn = new RoundedButton("Logout");

        // Button Colors
        userBtn.setBackground(new Color(0, 153, 255));
        bookBtn.setBackground(new Color(0, 204, 153));
        logoutBtn.setBackground(new Color(255, 77, 77));

        // Hover Effects
        addHover(userBtn, new Color(0, 102, 204), new Color(0, 153, 255));
        addHover(bookBtn, new Color(0, 153, 102), new Color(0, 204, 153));
        addHover(logoutBtn, new Color(204, 0, 0), new Color(255, 77, 77));

        // Add Components
        glassPanel.add(name);
        glassPanel.add(email);
        glassPanel.add(contact);
        glassPanel.add(userBtn);
        glassPanel.add(bookBtn);
        glassPanel.add(logoutBtn);

        background.add(glassPanel);

        // Button Actions
        userBtn.addActionListener(e -> {
            showUserData();
        });
        bookBtn.addActionListener(e -> {
            showBookData();
        });
        logoutBtn.addActionListener(e -> {
                new loginGUI().setVisible(true);
            dispose();
        });

        setVisible(true);
    }

    public void showUserData() {
        List<user> users = AdminService.getAllUsers();
        JDialog dialog = new JDialog(this, "All Users", true);
        dialog.setSize(800, 600);
        dialog.setLocationRelativeTo(this);
        
        String[] columnNames = {"Name", "Email", "contact", "Course", "College"};
        DefaultTableModel model = new DefaultTableModel(columnNames, 0);
        JTable table = new JTable(model);
        table.setFillsViewportHeight(true);
        
        for (user u : users) {
            model.addRow(new Object[]{u.getName(), u.getEmail(), u.getContact(), u.getCourse(), u.getCollege()});
        }
        
        JScrollPane scrollPane = new JScrollPane(table);
        dialog.add(scrollPane);
        dialog.setVisible(true);
    }
    
    public void showBookData() {
        List<book> books = AdminService.getAllBooks();
        JDialog dialog = new JDialog(this, "All Books", true);
        dialog.setSize(600, 400);
        dialog.setLocationRelativeTo(this);
        
        String[] columnNames = {"Title", "Author"};
        DefaultTableModel model = new DefaultTableModel(columnNames, 0);
        JTable table = new JTable(model);
        table.setFillsViewportHeight(true);
        
        for (book b : books) {
            model.addRow(new Object[]{b.getTitle(), b.getAuthor()});
        }
        
        JScrollPane scrollPane = new JScrollPane(table);
        dialog.add(scrollPane);
        dialog.setVisible(true);
    }

    // Hover Effect Method
    public void addHover(JButton btn, Color hoverColor, Color normalColor) {
        btn.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                btn.setBackground(hoverColor);
            }

            public void mouseExited(MouseEvent e) {
                btn.setBackground(normalColor);
            }
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new AdminDashboard());
    }
}