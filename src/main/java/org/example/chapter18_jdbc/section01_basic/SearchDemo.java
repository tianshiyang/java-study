package org.example.chapter18_jdbc.section01_basic;

import java.sql.*;

public class SearchDemo {


    static void main() throws SQLException {
        String url = "jdbc:mysql://127.0.0.1:3306/learnjdbc";
        String username = "root";
        String password = "root123";

        try (Connection conn = DriverManager.getConnection(url, username, password)) {
            try (PreparedStatement ps = conn.prepareStatement(
                "SELECT id, grade, name, gender FROM students WHERE gender=? AND grade=?")) {
                ps.setObject(1, "M");
                ps.setObject(2, 3);
                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        long id = rs.getLong("id");
                        long grade = rs.getLong("grade");
                        String name = rs.getString("name");
                        String gender = rs.getString("gender");
                        System.out.println(id);
                    }

                }

            }
            // try (Statement stmt = conn.createStatement()) {
            //     try (ResultSet rs = stmt.executeQuery("SELECT id, grade, name, gender FROM students WHERE gender=1")) {
            //         while (rs.next()) {
            //             long id = rs.getLong(1);
            //             long grade = rs.getLong(2);
            //             String name = rs.getString(3);
            //             int gender = rs.getInt(4);
            //             System.out.println(id);
            //         }
            //     }
            // }
        }
    }
}
