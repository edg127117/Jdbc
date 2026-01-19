package homework;

import com.coder.homework.service.Emp;

import java.util.List;

public interface EmpDao {
    List<Emp> selectList();
    int deleteByExample(Emp emp);
}
