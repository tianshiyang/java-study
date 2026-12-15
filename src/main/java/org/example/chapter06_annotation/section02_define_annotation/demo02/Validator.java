package org.example.chapter06_annotation.section02_define_annotation.demo02;

import java.lang.reflect.Field;

public class Validator {
    public static void validate(Object target) throws IllegalAccessException {

        // 获取当前对象所属的类
        Class<?> clazz = target.getClass();

        // 获取所有公开字段
        Field[] fields = clazz.getFields();

        for (Field field : fields) {
            // 获取字段上的Range注解
            Range range = field.getAnnotation(Range.class);

            // 没有注解的字段直接跳过
            if (range == null) {
                continue;
            }

            // 获取字段的实际值
            Object value = field.get(target);

            if (value == null) {
                throw new IllegalArgumentException(range.message());
            }

            // 校验字符串长度
            if (value instanceof String str) {
                if (str.length() < range.min() || str.length() > range.max()) {
                    throw new IllegalArgumentException(range.message());
                }
            }
            // 校验整数范围
            else if (value instanceof Integer number) {
                if (number < range.min()
                        || number > range.max()) {

                    throw new IllegalArgumentException(range.message());
                }
            }
            // 处理不支持的字段类型
            else {
                throw new IllegalArgumentException(
                        "不支持的字段类型：" + field.getName()
                );
            }
        }
    }
}
