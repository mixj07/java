package com.joysistvi.util.dbconnection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DbConnection {
    private static final String URL = "jdbc:mysql://localhost:3306/pet_adoption_system?useSSL=false&serverTimezone=UTC";
    private static final String USER = "root";       // change if needed
    private static final String PASSWORD = "new_password";       // change if needed

    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver"); // ensure connector jar present
        } catch (ClassNotFoundException e) {
            System.err.println("MySQL JDBC Driver not found. Add the connector JAR to classpath.");
        }
    }

    public static Connection getConnection() {
        try {
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (SQLException e) {
            System.err.println("Database connection failed: " + e.getMessage());
            return null;
        }
    }
}

