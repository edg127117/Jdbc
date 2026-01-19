package com.coder.homework.dao;

import com.coder.homework.emtity.Users;

public interface UsersDao {
    int save (Users user);
    boolean exists(String name);
    Users login(String name, String pass);
    int update(Users users);
}
