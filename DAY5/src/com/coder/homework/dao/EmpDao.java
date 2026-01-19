package com.coder.homework.dao;

import com.coder.homework.emtity.EmpQuery;
import com.coder.homework.service.Emp;

import java.util.List;

public interface EmpDao {
    List<Emp> selectByExample(EmpQuery emp);
}
