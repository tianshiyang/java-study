package org.example.chapter08_collection.section14_iterator;

public class StudentGroupDemo {
    static void main() {
        StudentGroup group = new StudentGroup();

        group.add("张三");
        group.add("李四");
        group.add("王五");

        for (String name : group) {
            System.out.println(name);
        }
    }
}
