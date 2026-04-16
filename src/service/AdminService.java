package src.service;
import java.sql.*;
import java.util.ArrayList;
import src.Database.DBConnection;
import src.model.book;
import src.model.user;
import src.model.admins;

public class AdminService {
    public static ArrayList<user> getAllUsers() {
        ArrayList<user> users = new ArrayList<>();
        try {
            Connection connection = DBConnection.getConnection();
            Statement stmt = connection.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM users");
            while (rs.next()) {
                user u = new user(null, null, null, null, null, 0);
                u.id = rs.getInt("id");
                u.name = rs.getString("name");
                u.email = rs.getString("email");
                u.contact = rs.getLong("contact");
                u.course = rs.getString("course");
                u.college = rs.getString("college");
                users.add(u);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return users;
    }

    public static ArrayList<book> getAllBooks() {
        ArrayList<book> books = new ArrayList<>();
        try {
            Connection connection = DBConnection.getConnection();
            Statement stmt = connection.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM books");
            while (rs.next()) {
                book b = new book(null, null);
                b.id = rs.getInt("id");
                b.title = rs.getString("title");
                b.author = rs.getString("author");
                books.add(b);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return books;
    }

    public static admins getAdminInfo() {
        try {
            Connection connection = DBConnection.getConnection();
            Statement stmt = connection.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM admins LIMIT 1");
            if (rs.next()) {
                return new admins(rs.getString("name"), rs.getString("email"), rs.getString("contact"), rs.getString("password"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
}
