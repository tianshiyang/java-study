package org.example.chapter03_oop.section01_basic.lesson07_interface;

public class InterfaceDemo {
    static void main() {
        System.out.println(new Student("小明", "S001").getName());
        System.out.println(new Teacher("李老师").getName());

        Student person = new Student("小明", "S001");
        System.out.println(person.greeting());

        printId(person);
    }
    static void printId(Identified target) {
        System.out.println(target.getId());
    }
}

class Student implements Named, Identified {
    private final String name;
    private final String id;

    public Student(String name, String id) {
        this.name = name;
        this.id = id;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public String getId() {
        return id;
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
