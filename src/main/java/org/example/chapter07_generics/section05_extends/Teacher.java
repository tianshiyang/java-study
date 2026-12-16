package org.example.chapter07_generics.section05_extends;

public class Teacher extends Person {
    public Teacher(String name) {
        super(name);
    }
    public void teach() {
        System.out.println("正在教学");
    }
}
