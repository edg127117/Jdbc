package com.coder;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class Test03 {
    public static void main(String[] args) throws SQLException {
        Connection connection=DBUtils.getConnection();
        Statement statement=connection.createStatement();
        String sql="update staff set age=age+1 where city='南京'";
        statement.executeUpdate(sql);
        statement.close();
        connection.close();
    }
}
