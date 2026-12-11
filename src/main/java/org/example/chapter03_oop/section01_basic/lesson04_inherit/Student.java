package org.example.chapter03_oop.section01_basic.lesson04_inherit;

public class Student extends Person {
    private final String studentId;

    public Student(String name, String studentId) {
        super(name);
        this.studentId = studentId;
    }

    public String getStudentId() {
        return this.studentId;
    }
}
