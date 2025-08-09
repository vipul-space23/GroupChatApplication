package Groupchatapplication;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
    static Connection connection;

    public static Connection getConnection() {
        try {
            String url = "jdbc:mysql://localhost:3306/groupchat";
            String user = "root";
            String pass = "root"; // 🔁 Replace with actual

            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = DriverManager.getConnection(url, user, pass);
            System.out.println("✅ DB Connected Successfully!");
        } catch (Exception e) {
            e.printStackTrace();
        }
        return connection;
    }

    // Just for testing
    public static void main(String[] args) {
        getConnection(); // Run this file to test DB
    }
}
