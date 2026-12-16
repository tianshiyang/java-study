package org.example.chapter07_generics.section05_extends;

public class Person {
    private final String name;

    public Person(String name) {
        this.name = name;
    }

    public void eat() {
        System.out.println(name + "正在吃饭");
    }
}
