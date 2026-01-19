package com.coder;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class Test01 {
    public static void main(String[] args) throws SQLException {
        Connection connection=DBUtils.getConnection();
        Statement statement=connection.createStatement();
        String sql="create table staff(id int primary key auto_increment,name varchar(50),city varchar(50),age int,address varchar(100))";
        statement.execute(sql);
        System.out.println("创建表成功");
        statement.close();
        connection.close();
    }
}
