import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class Test {
    public static void main(String[] args) {
        //加载驱动
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            //获取连接
            String url = "jdbc:mysql://localhost:3306/yi?serverTimezone=Asia/Shanghai&useUnicode=true&characterEncoding=utf8";
            String user = "root";
            String password = "123456";
            Connection connection = DriverManager.getConnection(url, user, password);
            //执行sql
//            String  sql="insert into user(name,age) values('user1',22)";
//            Statement statement=connection.createStatement();
//            int i = statement.executeUpdate(sql);
//            System.out.println(i);
//            String sql="update user set name='user2',age=23 where id=8";
//            Statement statement=connection.createStatement();
//            int i=statement.executeUpdate(sql);
//            System.out.println(i);
//            String sql="delete from user where id=8";
//            Statement statement=connection.createStatement();
//            int i = statement.executeUpdate(sql);
//            System.out.println(i);
            String sql="select *from user";
            Statement statement=connection.createStatement();
            ResultSet resultSet = statement.executeQuery(sql);
            while(resultSet.next()){
                int id=resultSet.getInt(1);
                String name=resultSet.getString(2);
                int age=resultSet.getInt(3);
                System.out.println(id);
                System.out.println(name);
                System.out.println(age);
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
