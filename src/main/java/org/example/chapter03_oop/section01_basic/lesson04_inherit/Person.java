package org.example.chapter03_oop.section01_basic.lesson04_inherit;

public class Person {
    private final String name;

    public Person(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("姓名不能为空");
        }
        this.name = name.strip();
    }

    public String getName() {
        return this.name;
    }
}
