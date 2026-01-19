package com.coder;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class Test02 {
    public static void main(String[] args) throws SQLException {
        Connection connection=DBUtils.getConnection();
        Statement statement=connection.createStatement();
        Scanner scanner=new Scanner(System.in);
        for (int i = 0; i < 4; i++) {
            System.out.println("请录入第"+(i+1)+"个人的信息");
            System.out.println("请录入姓名:");
            String name=scanner.next();
            System.out.println("请录入城市:");
            String city=scanner.next();
            System.out.println("请录入年龄:");
            int age=scanner.nextInt();
            System.out.println("请录入地址:");
            String address=scanner.next();
            String sql="insert into staff values(default,'"+name+
                    "','"+city+"',"+age+",'"+address+"')";
            statement.executeUpdate(sql);
        }
        statement.close();
        connection.close();
    }
}
