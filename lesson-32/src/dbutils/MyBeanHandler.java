package dbutils;

import org.apache.commons.dbutils.ResultSetHandler;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.sql.ResultSet;
import java.sql.SQLException;

public class MyBeanHandler<T> implements ResultSetHandler {

    private Class clazz;

    public MyBeanHandler(Class clazz) {
        this.clazz = clazz;
    }

    @Override
    public Object handle(ResultSet resultSet) throws SQLException {
        //创建Java对象
        Object object=null;
        try {
            Constructor constructor = clazz.getConstructor(null);
            object= constructor.newInstance(null);
            //给对象属性赋值
            if(resultSet.next()){
                Field[] fields = clazz.getDeclaredFields();
                for (Field field : fields) {
                    String fieldName = field.getName();
                    String typeName = field.getType().getName();
                    Object value=null;
                    switch (typeName){
                        case "java.lang.Integer":
                            value=resultSet.getInt(fieldName);
                            break;
                        case"java.lang.String":
                            value=resultSet.getString(fieldName);
                            break;
                    }
                    String methodName="set"+fieldName.substring(0,1).toUpperCase()+fieldName.substring(1);
                    Method method = clazz.getMethod(methodName, field.getType());
                    method.invoke(object,value);
                }
            }

        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        return (T) object;
    }
}
