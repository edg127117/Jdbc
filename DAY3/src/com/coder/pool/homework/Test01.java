package com.coder.pool.homework;

import util.DBUtil;

public class Test01 {
    public static void main(String[] args) {
        String sql="create table team (id varchar(32) primary key," +
                "name varchar(30),locale varchar(255),founded date)";
        DBUtil.executeUpdate(sql);
    }

}
