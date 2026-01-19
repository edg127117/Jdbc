package com.coder.pool;

import util.DBUtil;

public class TestDButilPool {
    public static void main(String[] args) {
        String sql="insert into team values(?)";
        int x=DBUtil.executeUpdatePreparedPool(sql,"球队A");
        System.out.println(x>0?"插入成功":"插入失败");
    }
}
