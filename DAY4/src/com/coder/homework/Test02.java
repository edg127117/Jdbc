package com.coder.homework;

import util.DBUtil;

import java.util.*;

public class Test02 {
    public static void main(String[] args) {
        String sql="insert into acc_info values(default,?,?,?)";
        List<Map<Integer,Object>> list=new ArrayList<>();
        Scanner scanner=new Scanner(System.in);
        for (int i=1;i<=2;i++) {
            Map<Integer, Object> map = new TreeMap<>();
            System.out.println("请录入帐号、姓名、余额");
            map.put(1,scanner.next());
            map.put(2,scanner.next());
            map.put(3,scanner.nextInt());
            list.add(map);
        }
        DBUtil.executeBatch(sql,list);
    }
}
