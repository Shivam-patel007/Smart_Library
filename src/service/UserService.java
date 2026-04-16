package src.service;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import src.Database.DBConnection;
import src.model.user;

public class UserService {
    
    // Register a new user in the database
    public static boolean registerUser(user u) {
        try {
            Connection connection = DBConnection.getConnection();
            
            // Check if email already exists
            String checkEmailQuery = "SELECT * FROM users WHERE email = ?";
            PreparedStatement checkStmt = connection.prepareStatement(checkEmailQuery);
            checkStmt.setString(1, u.getEmail());
            ResultSet rs = checkStmt.executeQuery();
            
            if (rs.next()) {
                return false; // Email already exists
            }
            
            // Insert new user
            String insertQuery = "INSERT INTO users (name, email, password, course, college, contact) VALUES (?, ?, ?, ?, ?, ?)";
            PreparedStatement stmt = connection.prepareStatement(insertQuery);
            
            stmt.setString(1, u.getName());
            stmt.setString(2, u.getEmail());
            stmt.setString(3, u.getPassword());
            stmt.setString(4, u.getCourse());
            stmt.setString(5, u.getCollege());
            stmt.setLong(6, u.getContact());
            
            int result = stmt.executeUpdate();
            stmt.close();
            checkStmt.close();
            
            return result > 0;
            
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    
    // Get user by email
    public static user getUserByEmail(String email) {
        try {
            Connection connection = DBConnection.getConnection();
            String query = "SELECT * FROM users WHERE email = ?";
            PreparedStatement stmt = connection.prepareStatement(query);
            stmt.setString(1, email);
            
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                user u = new user(
                    rs.getString("name"),
                    rs.getString("email"),
                    rs.getString("password"),
                    rs.getString("course"),
                    rs.getString("college"),
                    rs.getLong("contact")
                );
                return u;
            }
            
            stmt.close();
            
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        return null;
    }
    
    // Get all available books for issuing
    public static List<Map<String, Object>> getAllAvailableBooks() {
        List<Map<String, Object>> books = new ArrayList<>();
        try {
            Connection connection = DBConnection.getConnection();
            String query = "SELECT id, title, author FROM books WHERE available = 1";
            PreparedStatement stmt = connection.prepareStatement(query);
            
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                Map<String, Object> book = new HashMap<>();
                book.put("id", rs.getInt("id"));
                book.put("title", rs.getString("title"));
                book.put("author", rs.getString("author"));
                books.add(book);
            }
            
            stmt.close();
            
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        return books;
    }
    
    // Get issued books for a user
    public static List<Map<String, Object>> getIssuedBooks(String userEmail) {
        List<Map<String, Object>> issuedBooks = new ArrayList<>();
        try {
            Connection connection = DBConnection.getConnection();
            String query = "SELECT ib.id, b.id as book_id, b.title, b.author, ib.issued_date, ib.due_date, ib.status " +
                          "FROM issued_books ib " +
                          "JOIN books b ON ib.book_id = b.id " +
                          "WHERE ib.user_email = ? AND ib.status = 'Active' " +
                          "ORDER BY ib.issued_date DESC";
            
            PreparedStatement stmt = connection.prepareStatement(query);
            stmt.setString(1, userEmail == null ? "" : userEmail.trim());
            
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                Map<String, Object> book = new HashMap<>();
                book.put("id", rs.getInt("id"));
                book.put("book_id", rs.getInt("book_id"));
                book.put("title", rs.getString("title"));
                book.put("author", rs.getString("author"));
                book.put("issued_date", rs.getString("issued_date"));
                book.put("due_date", rs.getString("due_date"));
                book.put("status", rs.getString("status"));
                issuedBooks.add(book);
            }
            
            stmt.close();
            
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        return issuedBooks;
    }
    
    // Get book history for a user
    public static List<Map<String, Object>> getBookHistory(String userEmail) {
        List<Map<String, Object>> history = new ArrayList<>();
        try {
            Connection connection = DBConnection.getConnection();
            String query = "SELECT bh.id, b.id as book_id, b.title, b.author, bh.issued_date, bh.returned_date, " +
                          "DATEDIFF(bh.returned_date, bh.issued_date) as days, bh.fine " +
                          "FROM book_history bh " +
                          "JOIN books b ON bh.book_id = b.id " +
                          "WHERE bh.user_email = ? " +
                          "ORDER BY bh.returned_date DESC";
            
            PreparedStatement stmt = connection.prepareStatement(query);
            stmt.setString(1, userEmail == null ? "" : userEmail.trim());
            
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                Map<String, Object> record = new HashMap<>();
                record.put("id", rs.getInt("id"));
                record.put("book_id", rs.getInt("book_id"));
                record.put("title", rs.getString("title"));
                record.put("author", rs.getString("author"));
                record.put("issued_date", rs.getString("issued_date"));
                record.put("returned_date", rs.getString("returned_date"));
                record.put("days", rs.getInt("days"));
                record.put("fine", rs.getDouble("fine"));
                history.add(record);
            }
            
            stmt.close();
            
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        return history;
    }
    
    // Issue a book to user
    public static boolean issueBook(String userEmail, int bookId, int durationDays) {
        try {
            Connection connection = DBConnection.getConnection();
            
            String query = "INSERT INTO issued_books (user_email, book_id, issued_date, due_date, status) " +
                          "VALUES (?, ?, CURDATE(), DATE_ADD(CURDATE(), INTERVAL ? DAY), 'Active')";
            
            PreparedStatement stmt = connection.prepareStatement(query);
            stmt.setString(1, userEmail == null ? "" : userEmail.trim());
            stmt.setInt(2, bookId);
            stmt.setInt(3, durationDays);
            
            int result = stmt.executeUpdate();
            
            // Update book availability
            if (result > 0) {
                String updateQuery = "UPDATE books SET available = 0 WHERE id = ?";
                PreparedStatement updateStmt = connection.prepareStatement(updateQuery);
                updateStmt.setInt(1, bookId);
                updateStmt.executeUpdate();
                updateStmt.close();
            }
            
            stmt.close();
            return result > 0;
            
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    
    // Return a book
    public static boolean returnBook(String userEmail, int issuedBookId, String condition, String remarks) {
        if (userEmail == null) {
            return false;
        }
        userEmail = userEmail.trim();
        if (userEmail.isEmpty()) {
            return false;
        }
        try {
            Connection connection = DBConnection.getConnection();
            if (connection == null) {
                return false;
            }

            int bookId;
            String dueDate;

            String getQuery = "SELECT book_id, due_date FROM issued_books WHERE id = ? AND user_email = ?";
            try (PreparedStatement getStmt = connection.prepareStatement(getQuery)) {
                getStmt.setInt(1, issuedBookId);
                getStmt.setString(2, userEmail);
                try (ResultSet rs = getStmt.executeQuery()) {
                    if (!rs.next()) {
                        return false;
                    }
                    bookId = rs.getInt("book_id");
                    dueDate = rs.getString("due_date");
                }
            }

            double fine = 0;
            String fineQuery = "SELECT IF(CURDATE() > ?, DATEDIFF(CURDATE(), ?) * 10, 0) AS fine";
            try (PreparedStatement fineStmt = connection.prepareStatement(fineQuery)) {
                fineStmt.setString(1, dueDate);
                fineStmt.setString(2, dueDate);
                try (ResultSet fineRs = fineStmt.executeQuery()) {
                    if (fineRs.next()) {
                        fine = fineRs.getDouble("fine");
                    }
                }
            }

            String notes = (remarks == null || remarks.isEmpty()) ? (condition == null ? "" : condition)
                    : (condition == null ? remarks : condition + " — " + remarks);

            String historyQuery = "INSERT INTO book_history (user_email, book_id, issued_date, returned_date, fine, condition_notes) "
                    + "SELECT user_email, book_id, issued_date, CURDATE(), ?, ? FROM issued_books WHERE id = ?";

            int historyResult;
            try (PreparedStatement historyStmt = connection.prepareStatement(historyQuery)) {
                historyStmt.setDouble(1, fine);
                historyStmt.setString(2, notes);
                historyStmt.setInt(3, issuedBookId);
                historyResult = historyStmt.executeUpdate();
            }

            if (historyResult > 0) {
                try (PreparedStatement deleteStmt = connection.prepareStatement("DELETE FROM issued_books WHERE id = ?")) {
                    deleteStmt.setInt(1, issuedBookId);
                    deleteStmt.executeUpdate();
                }
                try (PreparedStatement updateStmt = connection.prepareStatement("UPDATE books SET available = 1 WHERE id = ?")) {
                    updateStmt.setInt(1, bookId);
                    updateStmt.executeUpdate();
                }
            }

            return historyResult > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}