import java.sql.ResultSet;
import java.sql.SQLException;

public class Test06 {
    public static void main(String[] args) throws SQLException {
    String sql="select round(avg(TIMESTAMPDIFF(day ,hiredate,now()))) from emp " +
            "where depart=? and gender=?";
    DBObject dbObject = DBUtil.executeQueryPrepared(sql, 0, "男");
    ResultSet resultSet= dbObject.getResultSet();
        if (resultSet.next()){
        System.out.println(resultSet.getInt(1));
    }
        DBUtil.close(dbObject);
   }
}
