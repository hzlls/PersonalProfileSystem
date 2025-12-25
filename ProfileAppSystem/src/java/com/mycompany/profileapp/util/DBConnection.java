package com.mycompany.profileapp.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class DBConnection {
    // Derby database connection details
    private static final String URL = "jdbc:derby://localhost:1527/profiledb;create=true";
    private static final String USER = "app";
    private static final String PASSWORD = "app";
    
    // Load Derby driver
    static {
        try {
            Class.forName("org.apache.derby.jdbc.ClientDriver");
            System.out.println("Derby JDBC Driver loaded successfully");
        } catch (ClassNotFoundException e) {
            System.err.println("Error loading Derby driver: " + e.getMessage());
            throw new RuntimeException("Derby JDBC Driver not found", e);
        }
    }
    
    // Get database connection
    public static Connection getConnection() throws SQLException {
        Connection conn = null;
        try {
            conn = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Database connection established successfully");
        } catch (SQLException e) {
            System.err.println("Error connecting to database: " + e.getMessage());
            throw e;
        }
        return conn;
    }
    
    // Close resources
    public static void close(Connection conn) {
        if (conn != null) {
            try {
                conn.close();
            } catch (SQLException e) {
                System.err.println("Error closing connection: " + e.getMessage());
            }
        }
    }
    
    public static void close(PreparedStatement pstmt) {
        if (pstmt != null) {
            try {
                pstmt.close();
            } catch (SQLException e) {
                System.err.println("Error closing statement: " + e.getMessage());
            }
        }
    }
    
    public static void close(ResultSet rs) {
        if (rs != null) {
            try {
                rs.close();
            } catch (SQLException e) {
                System.err.println("Error closing result set: " + e.getMessage());
            }
        }
    }
    
    // Create profiles table if it doesn't exist
    public static void createTableIfNotExists() {
        String createTableSQL = 
            "CREATE TABLE profiles (" +
            "    id INT PRIMARY KEY GENERATED ALWAYS AS IDENTITY," +
            "    student_id VARCHAR(20) NOT NULL UNIQUE," +
            "    name VARCHAR(100) NOT NULL," +
            "    program VARCHAR(100) NOT NULL," +
            "    email VARCHAR(100) NOT NULL," +
            "    hobbies VARCHAR(200) NOT NULL," +
            "    introduction CLOB NOT NULL," +
            "    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP" +
            ")";
        
        Connection conn = null;
        PreparedStatement pstmt = null;
        
        try {
            conn = getConnection();
            
            // Check if table exists
            ResultSet rs = conn.getMetaData().getTables(null, null, "PROFILES", null);
            if (!rs.next()) {
                // Table doesn't exist, create it
                pstmt = conn.prepareStatement(createTableSQL);
                pstmt.execute();
                System.out.println("Profiles table created successfully");
            } else {
                System.out.println("Profiles table already exists");
            }
            
        } catch (SQLException e) {
            System.err.println("Error creating table: " + e.getMessage());
        } finally {
            close(pstmt);
            close(conn);
        }
    }
    
    // Initialize database (call this once at application startup)
    public static void initializeDatabase() {
        createTableIfNotExists();
    }
}