package org.example.chapter08_collection.section07_tree_map;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ComparableDemo {
    static void main() {
        List<Student> students = new ArrayList<>();
        students.add(new Student(1003, "王五"));
        students.add(new Student(1001, "张三"));
        students.add(new Student(1002, "李四"));
        Collections.sort(students);
        System.out.println(students);
    }
}

record Student(int id, String name) implements Comparable<Student> {
    @Override
    public int compareTo(Student o) {
        return Integer.compare(id, o.id);
    }
}
