package com.coder;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.ResourceBundle;

public class DBUtils {
    public static Connection getConnection() {
        try {
            ResourceBundle bundle = ResourceBundle.getBundle("db");
            String user = bundle.getString("jdbc.user");
            String password = bundle.getString("jdbc.password");
            String url = bundle.getString("jdbc.url");
            String driver = bundle.getString("jdbc.driver");
            Class.forName(driver);
            return DriverManager.getConnection(url, user, password);
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        }
        return null;
    }
}

