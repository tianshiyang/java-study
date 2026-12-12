package org.example.chapter03_oop.section01_basic.lesson08_static;

public class StaticDemo {
    static void main() {
        System.out.println(Student.getCount());

        Student ming = new Student("小明");
        System.out.println(Student.getCount());

        Student hong = new Student("小红");
        System.out.println(Student.getCount());

        System.out.println(ming.getName());
        System.out.println(hong.getName());

        printName(ming);
    }

    static void printName(Student student) {
        System.out.println(student.getName());
    }
}
class Student {
    private final String name;
    private static int count = 0;

    public Student(String name) {
        this.name = name;
        count++;
    }

    public String getName() {
        return name;
    }

    public static int getCount() {
        return count;
    }

}