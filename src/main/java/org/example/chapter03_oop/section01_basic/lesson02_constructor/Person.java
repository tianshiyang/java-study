package org.example.chapter03_oop.section01_basic.lesson02_constructor;

public class Person {
    private String name;
    private int age;

    public Person(String name, int age) {
        if (age < 0) {
            throw new IllegalArgumentException("年龄不能小于0");
        }
        this.name = name;
        this.age = age;

    }

    public Person(String name) {
        this(name, 0);
    }

    public Person() {
        this("匿名");
    }

    public String getName() {
        return this.name;
    }

    public int getAge() {
        return this.age;
    }
}
