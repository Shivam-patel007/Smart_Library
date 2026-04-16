package src.service;
import java.sql.*;
import src.Database.DBConnection;
import src.model.user;


public class Authservice {
    public static String login(String email, String password) {
        try {
            Connection connection = DBConnection.getConnection();
            PreparedStatement ps = connection.prepareStatement("SELECT * FROM users WHERE email = ? AND password = ?");
            ps.setString(1, email);
            ps.setString(2, password);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return "User";
            } else {
                return "Invalid";
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return "Error";
        }
    }

    // New method - returns user object with all details
    public static user loginAndGetUser(String email, String password) {
        try {
            Connection connection = DBConnection.getConnection();
            PreparedStatement ps = connection.prepareStatement("SELECT * FROM users WHERE email = ? AND password = ?");
            ps.setString(1, email);
            ps.setString(2, password);
            ResultSet rs = ps.executeQuery();
            
            if (rs.next()) {
                user loggedInUser = new user(
                    rs.getString("name"),
                    rs.getString("email"),
                    rs.getString("password"),
                    rs.getString("course"),
                    rs.getString("college"),
                    rs.getLong("contact")
                );
                return loggedInUser;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null; // Return null if login fails
    }

    public static String adminLogin(String email, String password) {
        try {
            Connection connection = DBConnection.getConnection();
            PreparedStatement ps = connection.prepareStatement("SELECT * FROM admins WHERE email = ? AND password = ?");
            ps.setString(1, email);
            ps.setString(2, password);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return "Admin";
            } else {
                return "Invalid";
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return "Error";
        }
    }

    public  static boolean register(user newUser) {
        try{
        Connection connection = DBConnection.getConnection();

            PreparedStatement ps = connection.prepareStatement("INSERT INTO users (name, email, phone, course, college, password) VALUES (?, ?, ?, ?, ?, ?)");
            ps.setString(1, newUser.name);
            ps.setString(2, newUser.email);
            ps.setLong(3, newUser.contact);
            ps.setString(4, newUser.course);
            ps.setString(5, newUser.college);
            ps.setString(6, newUser.password);
            int rowsAffected = ps.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
