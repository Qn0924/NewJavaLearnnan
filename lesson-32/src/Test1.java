import com.mchange.v2.c3p0.ComboPooledDataSource;

import java.beans.PropertyVetoException;
import java.sql.Connection;
import java.sql.Statement;

public class Test1 {
    public static void main(String[] args) {
        try {
            ComboPooledDataSource dataSource=new ComboPooledDataSource();
            //设置数据驱动
            dataSource.setDriverClass("com.mysql.cj.jdbc.Driver");
            //设置URL
            dataSource.setJdbcUrl("jdbc:mysql://localhost:3306/yi?serverTimezone=Asia/Shanghai&useUnicode=true&characterEncoding=utf8");
            //设置用户名
            dataSource.setUser("root");
            //设置密码
            dataSource.setPassword("123456");
            //设置连接池参数
            //连接池初始化大小
            dataSource.setInitialPoolSize(20);
            //连接池最大连接数
            dataSource.setMaxPoolSize(40);
            //连接池最小连接数
            dataSource.setMinPoolSize(2);
            //连接池每次增加的连接数
            dataSource.setAcquireIncrement(5);
            Connection connection = dataSource.getConnection();
            String sql="insert into user(name,age) values('user2',23)";
            Statement statement = connection.createStatement();
            int i = statement.executeUpdate(sql);
            System.out.println(i);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
