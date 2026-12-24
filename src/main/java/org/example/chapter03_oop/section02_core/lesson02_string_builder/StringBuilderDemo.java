package org.example.chapter03_oop.section02_core.lesson02_string_builder;

public class StringBuilderDemo {
    public static void main(String[] args) {
        String[] fields = {"name", "position", "salary"};
        String table = "employee";
        String insert = buildInsertSql(table, fields);
        System.out.println(insert);
        String s = "INSERT INTO employee (name, position, salary) VALUES (?, ?, ?)";
        System.out.println(s.equals(insert) ? "测试成功" : "测试失败");
    }

    static String buildInsertSql(String table, String[] fields) {
        StringBuffer sb = new StringBuffer(1024);
        sb.append("INSERT INTO ")
            .append(table)
            .append(" (" + String.join(", ", fields) + ")")
            .append(" VALUES (?, ?, ?)");
        return sb.toString();
    }
}
