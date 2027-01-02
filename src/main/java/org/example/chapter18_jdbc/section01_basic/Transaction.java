package org.example.chapter18_jdbc.section01_basic;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Transaction {
    static void main() throws SQLException {
        String url = "jdbc:mysql://127.0.0.1:3306/learnjdbc";
        String username = "root";
        String password = "root123";
        try (Connection conn = DriverManager.getConnection(url, username, password)) {
            conn.setAutoCommit(false);
            try {
                // insert
                // update
                // delete
                conn.commit();
            } catch (SQLException | RuntimeException e) {
                conn.rollback();
                throw e;
            }
        }
    }
}
