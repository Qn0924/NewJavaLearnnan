package dbutils;

import org.apache.commons.dbutils.ResultSetHandler;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class MyBeanListHandler<T> implements ResultSetHandler {
    private Class clazz;

    public MyBeanListHandler(Class clazz) {
        this.clazz = clazz;
    }

    @Override
    public Object handle(ResultSet resultSet) throws SQLException {
        List<T> list=new ArrayList<>();
        while (resultSet.next()) {
            try {
                Constructor constructor = clazz.getConstructor(null);
                Object object = constructor.newInstance(null);
                Field[] declaredFields = clazz.getDeclaredFields();
                for (Field declaredField : declaredFields) {
                    String fieldName = declaredField.getName();
                    String name = declaredField.getType().getName();
                    Object value=null;
                    switch (name){
                        case "java.lang.Integer":
                            value=resultSet.getInt(fieldName);
                            break;
                        case "java.lang.String":
                            value=resultSet.getString(fieldName);
                            break;
                    }
                    String methodName="set"+fieldName.substring(0,1).toUpperCase()+fieldName.substring(1);
                    Method method=clazz.getMethod(methodName,declaredField.getType());
                    method.invoke(object,value);
                }
                list.add((T)object);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
        return list;
    }

}
