package com.moviewebsite.utils;

import java.sql.Connection;
import java.sql.DriverManager;

public class dbconnection {
    private static final String URL = "jdbc:mariadb://localhost:3306/moviedb";
    private static final String USER = "admin";
    private static final String PASSWORD = "admin"; // change to yours

    public static Connection getConnection() {
        Connection conn = null;
        try {
            Class.forName("org.mariadb.jdbc.Driver");
            conn = DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return conn;
    }
}
