package src.Database;
import java.sql.Connection;
import java.sql.DriverManager;  
import java.sql.Statement;



public class DBConnection {
    public static Connection connection;
    public static Statement statement;
    public DBConnection() {
        try{
            if (connection == null) {
                Class.forName("com.mysql.cj.jdbc.Driver");
                connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/library", "root", "Shiv@1234");
                statement = connection.createStatement();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
       
    }

    public static Connection getConnection() {
        if (connection == null) {
            new DBConnection();
        }
        return connection;
    }
} 