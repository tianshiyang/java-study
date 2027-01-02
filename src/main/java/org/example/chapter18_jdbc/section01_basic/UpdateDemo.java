package org.example.chapter18_jdbc.section01_basic;

import java.sql.*;

public class UpdateDemo {
    static void main() throws SQLException {
        String url = "jdbc:mysql://127.0.0.1:3306/learnjdbc";
        String username = "root";
        String password = "root123";
        // 新增
        try (Connection conn = DriverManager.getConnection(url, username, password)) {
            try (PreparedStatement ps = conn.prepareStatement(
                "INSERT INTO students (id, grade, name, gender) values (?,?,?,?)", Statement.RETURN_GENERATED_KEYS)) {
                ps.setObject(1, 999);
                ps.setObject(2, 1);
                ps.setObject(3, "Bob");
                ps.setObject(4, "M");
                int n = ps.executeUpdate();
                System.out.println(n);

                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (rs.next()) {
                        long id = rs.getLong(1);
                    }
                }
            }
        }

        // 更新
        try (Connection conn = DriverManager.getConnection(url, username, password)) {
            try (PreparedStatement ps = conn.prepareStatement("UPDATE students SET name=? WHERE id=?")) {
                ps.setObject(1, "Bob");
                ps.setObject(2, 999);
                int n = ps.executeUpdate();
            }

        }

        // 删除
        try (Connection conn = DriverManager.getConnection(url, username, password)) {
            try (PreparedStatement ps = conn.prepareStatement("DELETE FROM students WHERE id=?")) {
                ps.setObject(1, 999);
                int n = ps.executeUpdate();
            }
        }
    }
}
