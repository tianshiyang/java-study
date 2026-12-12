package org.example.chapter03_oop.section01_basic.lesson07_interface;

public class InterfaceDemo {
    static void main() {
        System.out.println(new Student("小明").getName());
        System.out.println(new Teacher("李老师").getName());

        Named person = new Student("小明");
        System.out.println(person.greeting());
    }
}

class Student implements Named {
    private final String name;

    public Student(String name) {
        this.name = name;
    }

    @Override
    public String getName() {
        return name;
    }
}

class Teacher implements Named {
    private final String name;

    public Teacher(String name) {
        this.name = name;
    }

    @Override
    public String getName() {
        return name;
    }
}
