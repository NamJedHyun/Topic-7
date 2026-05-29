package com.example.studentmanagementsystem.database;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    private static final String URL =
            "jdbc:postgresql://localhost:5433/studentdb";

    private static final String USER = "postgres";

    private static final String PASSWORD = "abcd1234";

    public static Connection connect() {

        try {

            return DriverManager.getConnection(
                    URL,
                    USER,
                    PASSWORD
            );

        } catch (Exception e) {

            e.printStackTrace();
            return null;
        }
    }
}