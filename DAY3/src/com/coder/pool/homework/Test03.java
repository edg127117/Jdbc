package com.coder.pool.homework;

import util.DBUtil;

import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.net.URLConnection;

public class Test03 {
    public static void main(String[] args) throws IOException {
        URL url = new URL("https://img.ixintu.com/upload/jpg/20210523/2ebf24b1bf1afcdafa993d0878031489_99417_800_533.jpg!con");
        URLConnection urlConnection = url.openConnection();
        InputStream inputStream = urlConnection.getInputStream();
        String sql = "update team set logo=? where name=?";
        DBUtil.executeUpdatePrepared(sql, inputStream, "湖人队");
    }
}
