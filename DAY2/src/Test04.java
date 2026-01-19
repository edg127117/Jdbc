import java.sql.ResultSet;
import java.sql.SQLException;

public class Test04 {
    public static void main(String[] args) throws SQLException {
        String sql = "select sum(sal) from emp where depart=?";
        DBObject dbObject = DBUtil.executeQueryPrepared(sql, 0);
        ResultSet resultSet = dbObject.getResultSet();
        if (resultSet.next()) {
            float aFloat = resultSet.getFloat(1);
            System.out.println("总工资数:" + aFloat);
        }
        DBUtil.close(dbObject);
    }
}

