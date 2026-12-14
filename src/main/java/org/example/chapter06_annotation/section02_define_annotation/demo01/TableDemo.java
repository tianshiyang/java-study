package org.example.chapter06_annotation.section02_define_annotation.demo01;

public class TableDemo {
    static void main() {
        String userTable = getTableName(User.class);
        String orderTable = getTableName(Order.class);

        System.out.println(userTable);
        System.out.println(orderTable);
    }

    static String getTableName(Class<?> clazz) {
        Table table = clazz.getAnnotation(Table.class);

        if (table == null) {
            throw new IllegalArgumentException("当前类没有配置表明");
        }
        return table.value();
    }
}
