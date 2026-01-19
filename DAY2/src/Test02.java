import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;
import java.util.UUID;

public class Test02 {
    public static void main(String[] args) throws ParseException {
        Scanner scanner = new Scanner(System.in);
        for (int i = 0; i < 4; i++) {
            String id = UUID.randomUUID().toString().replace("-", "");
            System.out.println("请录入姓名:");
            String name = scanner.next();
            System.out.println("请录入性别");
            String gender = scanner.next();
            System.out.println("请录入离职状态:");
            boolean b = scanner.nextBoolean();
            System.out.println("请录入工资:");
            float sal = scanner.nextFloat();
            System.out.println("请录入入职时间:");
            String time = scanner.next();
            long time1 = new SimpleDateFormat("yyyy-MM-dd").parse(time).getTime();
            Date date = new Date(time1);
            String sql = "insert into emp values(?,?,?,?,?,?)";
            DBUtil.executeUpdatePrepared(sql, id, name, gender, b, sal, date);
        }
    }
}
