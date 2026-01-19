package com.coder.homework;

import com.coder.homework.dao.EmpDao;
import com.coder.homework.dao.EmpDaoImpl;
import com.coder.homework.emtity.EmpQuery;
import com.coder.homework.service.Emp;
import com.coder.homework.service.UsersService;

import java.util.List;

public class test {
    public static void main(String[] args) {
        UsersService usersService = new UsersService();
        //usersService.reg();
        //usersService.login();
        EmpDao dao =new EmpDaoImpl();
        EmpQuery emp = new EmpQuery();
        emp.setName("李");
        List<Emp> emps =dao.selectByExample(emp);
        emps.forEach(System.out::println);
    }
}
