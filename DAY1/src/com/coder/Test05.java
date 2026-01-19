package com.coder;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class Test05 {
    public static void main(String[] args) throws SQLException {
        Connection connection=DBUtils.getConnection();
        Statement statement=connection.createStatement();
        Scanner scanner=new Scanner(System.in);
        System.out.println("请输入要查询的姓氏");
        String firstName=scanner.next();
        String sql="select * from staff where name like '"+firstName+"%' order by age desc";
        ResultSet resultSet = statement.executeQuery(sql);
        while (resultSet.next()){
            System.out.print(resultSet.getInt(1)+"\t");
            System.out.print(resultSet.getString(2)+"\t");
            System.out.print(resultSet.getString(3)+"\t");
            System.out.print(resultSet.getInt(4)+"\t");
            System.out.println(resultSet.getString(5)+"\t");
        }
        resultSet.close();
        statement.close();
        connection.close();
    }
}
