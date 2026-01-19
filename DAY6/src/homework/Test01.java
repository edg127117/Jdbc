package homework;

import com.coder.homework.service.Emp;

import java.util.List;

public class Test01 {
    public static void main(String[] args) {
        EmpDao dao=new EmpDaoImpByBase();
        List<Emp> emps =dao.selectList();
        emps.forEach(System.out::println);
    }
}
