package homework;

import com.coder.homework.service.Emp;

import java.sql.Date;
import java.util.List;

public class Test {
    public static void main(String[] args) {
        EmpDao dao=new EmpDaoImpl();
        /*List<Emp> emps = dao.selectList();
        emps.forEach(System.out::println);*/
        Emp emp=new Emp();
        emp.setSal(4000);
        emp.setHiredate(Date.valueOf("2023-01-20"));
        int i = dao.deleteByExample(emp);
        System.out.println("i = " + i);
    }
}
