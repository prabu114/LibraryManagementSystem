package com.library.database;
import java.sql.*;

public class DatabaseConnection {

    private static final String URL =
            "jdbc:mysql://localhost:3306/librarydb";

    private static final String USER = "root";
    private static final String PASSWORD = "Prabu@2005";

    public static Connection getConnection() {

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                    URL,
                    USER,
                    PASSWORD);

            System.out.println("Database Connected Successfully");

            return con;

        } catch(Exception e) {

            e.printStackTrace();
        }

        return null;
    }
}
    
