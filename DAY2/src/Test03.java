import java.sql.ResultSet;
import java.sql.SQLException;

public class Test03 {
    public static void main(String[] args) throws SQLException {
        String sql="select * from emp where depart=?";
        DBObject dbObject= DBUtil.executeQueryPrepared(sql,false);
        ResultSet resultSet=dbObject.getResultSet();
        while (resultSet.next()){
            for(int i=1;i<=6;i++){
                System.out.print(resultSet.getString(i)+"\t");
            }
            System.out.println();
        }
        DBUtil.close(dbObject);
    }
}
