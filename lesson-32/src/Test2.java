import com.mchange.v2.c3p0.ComboPooledDataSource;
import dbutils.MyBeanHandler;
import dbutils.MyBeanListHandler;
import dbutils.MyQueryRunner;
import org.apache.commons.dbutils.handlers.BeanListHandler;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.List;

public class Test2 {
    public static void main(String[] args) throws Exception {
        ComboPooledDataSource dataSource = new ComboPooledDataSource();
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

        String sql="select *from user";
        MyQueryRunner myQueryRunner=new MyQueryRunner();
        List<User> list = (List<User>) myQueryRunner.query(connection, sql, new MyBeanListHandler<User>(User.class));
        for (User user : list) {
            System.out.println(user);
        }
//        String sql = "select *from user where name=? and id=? and age=?";
//        MyQueryRunner myQueryRunner = new MyQueryRunner();
//        User user = (User) myQueryRunner.query(connection, sql, new MyBeanHandler<>(User.class), "user2", 10, 23);
//        System.out.println(user);
        //DBUtils
//        QueryRunner queryRunner=new QueryRunner();
//        List<User> query = queryRunner.query(connection, sql, new BeanListHandler<User>(User.class));
//        for (User user : query) {
//            System.out.println(user);
//        }
//        System.out.println("***********************************************");
//        String sql2="select *from user where id=?";
//        User query1 = queryRunner.query(connection, sql2, new BeanHandler<>(User.class),10);
//        System.out.println(query1);

//        PreparedStatement statement=connection.prepareStatement(sql);
//        statement.setInt(1,10);
//        statement.setInt(2,23);
//        ResultSet resultSet=statement.executeQuery();
//        if(resultSet.next()){
//            int anInt = resultSet.getInt(1);
//            String string = resultSet.getString(2);
//            int anInt1 = resultSet.getInt(3);
//            System.out.println(anInt);
//            System.out.println(string);
//            System.out.println(anInt1);
        //}
    }
}
