public class Test05 {
        public static void main(String[] args) {
            String sql="update emp set sal=sal+? where timestampdiff(YEAR ,hiredate,now())>=? " +
                    "and depart=?";
            DBUtil.executeUpdatePrepared(sql,300,3,0);

        }
    }

