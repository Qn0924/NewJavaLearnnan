package dbutils;

import java.sql.*;

public class MyQueryRunner {
    public Object query(Connection connection, String sql, MyBeanHandler handler,Object... param) {
        try {
            PreparedStatement statement = connection.prepareStatement(sql);
            //判断param类型
            for (int i = 0; i < param.length; i++) {
                if (param[i] instanceof Integer) {
                    statement.setInt(i + 1, (Integer) param[i]);
                }
                if (param[i] instanceof String) {
                    statement.setString(i + 1, (String) param[i]);
                }
            }
            // Statement statement=connection.createStatement();
            ResultSet resultSet = statement.executeQuery();
            return handler.handle(resultSet);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

        public Object query(Connection connection, String sql, MyBeanListHandler handler){
            try {
               PreparedStatement statement=connection.prepareCall(sql);
                ResultSet resultSet = statement.executeQuery();
                return handler.handle(resultSet);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
    }
}
