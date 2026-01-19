package com.coder.pool.homework;

import util.DBUtil;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.*;

public class Test02 {
    public static void main(String[] args) throws IOException {
        String sql = "insert into team values(?,?,?,?)";
        List<Map<Integer, Object>>list = readData();
        DBUtil.executeBatch(sql,list);
    }
    public static void executeInsert(){
        Connection connection= null;
        PreparedStatement statement=null;
        try {
            connection = DBUtil.getConnectionPool();
            String sql = "insert into team values(?,?,?,?)";
            statement = connection.prepareStatement(sql);
            List<Map<Integer, Object>> list = readData();
            for (Map<Integer, Object> map : list) {
                for (Map.Entry<Integer, Object> entry : map.entrySet()) {
                    statement.setObject(entry.getKey(), entry.getValue());
                }
                statement.addBatch();
            }
            statement.executeBatch();
        }catch (SQLException | IOException e){
            e.printStackTrace();
        }finally {
            DBUtil.close(statement,connection);
        }
    }
    public static List<Map<Integer,Object>> readData() throws IOException {
        BufferedReader br=new BufferedReader(new FileReader("C://Users//yang//Desktop/team_data.txt"));
        String str;
        List<Map<Integer,Object>> list=new ArrayList <>();
        while ((str=br.readLine())!=null){
            String[] strs=str.split(",");
            Map<Integer,Object> map=new TreeMap <>();
            map.put(1,getId());
            map.put(2,strs[0]);
            map.put(3,strs[1]);
            map.put(4, Date.valueOf(strs[2]));
            list.add(map);
        }
        br.close();
        return list;
    }
    public static String getId(){
        return UUID.randomUUID().toString().replace("-","");
    }
}
