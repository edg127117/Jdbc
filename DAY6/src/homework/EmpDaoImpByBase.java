package homework;

import com.coder.homework.dao.BaseDao;
import com.coder.homework.service.Emp;

import java.util.List;

public class EmpDaoImpByBase extends BaseDao <Emp> implements EmpDao{
    @Override
    public int deleteByExample(Emp emp) {
        return 0;
    }
}
