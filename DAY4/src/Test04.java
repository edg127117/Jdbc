import util.DBUtil;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Types;

public class Test04 {
    public static void main(String[] args) throws SQLException {
        Connection connection = DBUtil.getConnection();
        CallableStatement callableStatement = connection.prepareCall("{?=call getBalance(?)}");
        callableStatement.registerOutParameter(1, Types.INTEGER);
        callableStatement.setString(2,"20230101");
        callableStatement.execute();
        System.out.println(callableStatement.getInt(1));
        DBUtil.close(callableStatement,connection);
    }
}
