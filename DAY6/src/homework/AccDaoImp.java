package homework;

import util.DBUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class AccDaoImp  implements AccDao {
    public void transfer (AccInfo from, AccInfo to){
        Connection connection= DBUtil.getConnection();
        PreparedStatement statement=null;
        try{
            connection.setAutoCommit(false);
            String sql="update acc_info set balance=balance-? where acc=?";
            statement=connection.prepareStatement(sql);
            statement.setObject(1, from.getBalance());
            statement.setObject(2, from.getAcc());
            String sql1="update acc_info set balance=balance+? where acc=?";
            statement=connection.prepareStatement(sql1);
            statement.setObject(1,from.getBalance());
            statement.setObject(2,to.getAcc());
            statement.executeUpdate();
            String sql2="insert into acc_records values(default,?,?,?,2,now())";
            statement=connection.prepareStatement(sql2);
            statement.setObject(1,from.getAcc());
            statement.setObject(2,from.getName());
            statement.setObject(3,from.getBalance());
            statement.executeUpdate();
            String sql3="insert into acc_records values(default,?,?,?,1,now())";
            statement=connection.prepareStatement(sql3);
            statement.setObject(1,to.getAcc());
            statement.setObject(2,to.getName());
            statement.setObject(3,from.getBalance());
            statement.executeUpdate();
            connection.commit();
        }catch (SQLException e){
            e.printStackTrace();
            try {
                connection.rollback();
            }catch (SQLException e1){
                e1.printStackTrace();
            }
        }

    }
}
