package com.ketan.stego;

import java.sql.*;

public class DatabaseHandler {

    private static final String URL = "jdbc:mariadb://localhost:3306/stego_>
    private static final String USER = "stegouser";
    private static final String PASSWORD = "MySecretPass123";
    private Connection connection;

    // Connect to MariaDB
    public void connect() throws SQLException {
        try {
            // Explicitly load the MariaDB driver
            Class.forName("org.mariadb.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
            return;
        }

        connection = DriverManager.getConnection(URL, USER, PASSWORD);
        System.out.println("Connected to database successfully!");

        // Create table if not exists
        String createTableSQL = "CREATE TABLE IF NOT EXISTS stego_data (" +
                "id INT AUTO_INCREMENT PRIMARY KEY," +
                "file_name VARCHAR(255) NOT NULL," +
                "hidden_text TEXT NOT NULL," +
                "created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP" +
                ")";
        Statement stmt = connection.createStatement();
        stmt.execute(createTableSQL);
        System.out.println("Table 'stego_data' is ready!");
    }

    // Insert hidden text into database
    public void insertData(String fileName, String hiddenText) throws SQLEx>
        String sql = "INSERT INTO stego_data (file_name, hidden_text) VALUE>
        PreparedStatement stmt = connection.prepareStatement(sql);
        stmt.setString(1, fileName);
        stmt.setString(2, hiddenText);
         stmt.executeUpdate();
        System.out.println("Data inserted successfully!");
    }

    // Close the connection
    public void close() throws SQLException {
        if (connection != null) connection.close();
    }

    // Main method for testing
    public static void main(String[] args) {
        DatabaseHandler db = new DatabaseHandler();
        try {
            db.connect();
            db.insertData("example.png", "This is hidden text!");
            db.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}