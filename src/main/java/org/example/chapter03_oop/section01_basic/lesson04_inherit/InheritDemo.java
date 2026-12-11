package org.example.chapter03_oop.section01_basic.lesson04_inherit;

public class InheritDemo {
    static void main() {
        Student student = new Student("小明", "S001");

        System.out.println(student.getName());
        System.out.println(student.getStudentId());

        // Person person = student;
        // System.out.println(person == student);       // true
        // System.out.println(person.getName());        // 小明
        // System.out.println(person.getStudentId());
    }
}
