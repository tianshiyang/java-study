package org.example.chapter07_generics.section05_extends;

public class Student extends Person {

    public Student(String name) {
        super(name);
    }

    public void study() {
        System.out.println("正在学习");
    }
}
