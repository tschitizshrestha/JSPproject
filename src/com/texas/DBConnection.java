package com.texas;

import java.sql.DriverManager;

public class DBConnection {
    private static final String DB_URL = "jdbc:postgresql://localhost:5434/java_practice";
    private static final String DB_USERNAME = "postgres";
    private static final String DB_PASSWORD = "postgres";

    public static Connection getConnection() throws SQLException, ClassNotFoundException {
        Class.forName("org.postgresql.Driver");
        return DriverManager.getConnection(DB_URL, DB_USERNAME, DB_PASSWORD);
    }
}
