// import java.sql.Connection;
// import java.sql.DriverManager;
// import java.sql.Statement;

// public class Conn {
//     public Connection conn; // Database connection
//     public Statement stmt;  // Statement for executing queries

//     public Conn() {
//         String url = "jdbc:mysql://localhost:3308/universitymanagement"; // Update with your database name
//         String userName = "root";                           // Update with your username
//         String password = "";                 // Update with your password

//         try {
//             // Establish the database connection
//             Class.forName("com.mysql.cj.jdbc.Driver");
//             conn = DriverManager.getConnection(url, userName, password);

//             // Create a statement object
//             stmt = conn.createStatement();

//             System.out.println("connection successful");
//         } catch (Exception e) {
//             e.printStackTrace();
//         }

//     }

//     // Close the connection and statement to avoid resource leaks
//     public static void main(String[] args) {
        
//     }
// }

import java.sql.*;

public class Conn {
    Connection conn;
    Statement stmt;

    public Conn() {
        try {
            // Load the MySQL driver
            Class.forName("com.mysql.cj.jdbc.Driver");
            // Establish the connection
            conn = DriverManager.getConnection("jdbc:mysql://localhost:3308/universitymanagement", "root", "");
            stmt = conn.createStatement();
            System.out.println("connection successful");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public static void main(String[] args) {
        
    }
}
