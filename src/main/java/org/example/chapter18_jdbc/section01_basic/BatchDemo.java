package org.example.chapter18_jdbc.section01_basic;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

class Student {
    private String name;
    private int gender;
    private int grade;
    private int score;

    public Student(String name, int gender, int grade, int score) {
        this.name = name;
        this.gender = gender;
        this.grade = grade;
        this.score = score;
    }

    public String getName() {
        return name;
    }

    public int getGender() {
        return gender;
    }

    public int getGrade() {
        return grade;
    }

    public int getScore() {
        return score;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setGender(int gender) {
        this.gender = gender;
    }

    public void setGrade(int grade) {
        this.grade = grade;
    }

    public void setScore(int score) {
        this.score = score;
    }
}

public class BatchDemo {

    static void main() throws SQLException {
        String url = "jdbc:mysql://127.0.0.1:3306/learnjdbc";
        String username = "root";
        String password = "root123";

        ArrayList<Student> students = new ArrayList<>(List.of(
            new Student("zhangsan", 1, 1, 60),
            new Student("lisi", 1, 1, 60),
            new Student("wangswu", 1, 1, 60),
            new Student("zhaoliu", 1, 1, 60)
        ));

        try (Connection conn = DriverManager.getConnection(url, username, password)) {
            try (PreparedStatement ps = conn.prepareStatement(
                "INSERT INTO students (name, gender, grade, score) VALUES (?,?,?,?)")) {
                for (Student s : students) {
                    ps.setString(1, s.getName());
                    ps.setInt(2, s.getGender());
                    ps.setInt(3, s.getGrade());
                    ps.setInt(4, s.getScore());
                    ps.addBatch();
                }
                int[] ns = ps.executeBatch();
                for (int n : ns) {
                    System.out.println(n + " inserted.");
                }
            }
        }
    }
}
