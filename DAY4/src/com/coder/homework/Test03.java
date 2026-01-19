package com.coder.homework;

import util.DBUtil;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;

public class Test03 {
    public static void main(String[] args) throws SQLException {
        Connection connection = DBUtil.getConnection();
        CallableStatement callableStatement = connection.prepareCall("{call transfer(?,?,?,?,?)}");
        callableStatement.setObject(1,"20230101");
        callableStatement.setObject(2,"20230102");
        callableStatement.setObject(3,"李白");
        callableStatement.setObject(4,"杜甫");
        callableStatement.setObject(5,5000);
        callableStatement.execute();
        DBUtil.close(callableStatement,connection);
    }
}
