package com.hieu.librarymanager.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConfig {

    public static Connection getConnection() throws SQLException {
        String url = "jdbc:postgresql://localhost:5432/ss17_java_ex01";
        String user = "postgres";
        String pass = "0363635725tT@";
        return DriverManager.getConnection(url, user, pass);
    }

}
