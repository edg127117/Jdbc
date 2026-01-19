package com.coder.homework.dao;

import util.DBUtil;
import util.IdType;
import util.TableId;

import java.lang.reflect.Field;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Locale;
import java.util.UUID;

public class BaseDao<T> {
        private Class<T> persistentClass;

    public BaseDao() {
            Type type = this.getClass().getGenericSuperclass();
            if (type instanceof ParameterizedType) {
                persistentClass = (Class<T>) ((ParameterizedType) type).getActualTypeArguments()[0];
            }
        }

        public int save(T entity) {

            Class<?> aClass = entity.getClass();
            Field[] declaredFields = aClass.getDeclaredFields();
            Object[] values = new Object[declaredFields.length];

            IdType idType = null;
            for (Field field : declaredFields) {
                TableId annotation = field.getAnnotation(TableId.class);
                if (annotation != null) {
                    idType = annotation.value();
                    break;
                }
            }
            StringBuilder sql = new StringBuilder("insert into ");
            sql.append(aClass.getSimpleName().toLowerCase(Locale.ROOT)).append("(");
            int index = 0;
            for (Field field : declaredFields) {
                sql.append(field.getName()).append(",");
                field.setAccessible(true);
                try {
                    values[index++] = field.get(entity);
                } catch (IllegalAccessException e) {
                    e.printStackTrace();
                }
            }
            sql.setCharAt(sql.length() - 1, ')');
            sql.append(" values (");
            for (int i = 0; i < declaredFields.length; i++) {
                sql.append("?,");
            }

            if (idType == IdType.UUID) {
                values[0] = UUID.randomUUID().toString().replace("-", "");
            } else if (idType == IdType.AUTO_INCREMENT) {
                int x = sql.indexOf("?");
                sql.replace(x, x + 1, "default");
                System.arraycopy(values, 1, values, 0, values.length - 1);
                values = Arrays.copyOf(values, values.length - 1);
            }
            sql.setCharAt(sql.length() - 1, ')');
            return DBUtil.executeUpdatePrepared(sql.toString(), values);
        }

        public int delete(Object id) {
            try {
                T entity = persistentClass.getDeclaredConstructor().newInstance();
                String name = persistentClass.getSimpleName();//获取当前操作类的名字
                Field[] fields = entity.getClass().getDeclaredFields();
                String idFieldName = null;
                for (Field field : fields) {
                    if (field.getName().contains("id") || field.getName().contains("Id")) {
                        idFieldName = field.getName();
                        break;
                    }
                }
                String sql = "delete from " + name.toLowerCase(Locale.ROOT) + " where " + idFieldName + "=?";
                return DBUtil.executeUpdatePrepared(sql, id);
            } catch (Exception e) {
                e.printStackTrace();
            }
            return -1;
        }

    }
