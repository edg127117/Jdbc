package com.coder.homework;

import util.DBUtil;

import java.util.Scanner;

public class Test01 {
    public static void main(String[] args) {
      String sql="create table acc_info(id int primary key auto_increment,acc varchar(30),name varchar(30),balance int)";
        DBUtil.executeUpdate(sql);
        sql="create table acc_records(id int primary key auto_increment,acc varchar(30),name varchar(30),amount int,type int,t_time datetime)";
        DBUtil.executeUpdate(sql);
    }
}
