package org.example.chapter03_oop.section01_basic.lesson06_abstract_class;

public class AbstractClassDemo {
    static void main() {
        Person participant = new Student("小明");
        participant.startRace(100);
    }
}

abstract class Person {
    private final String name;

    protected Person(String name) {
        this.name = name;
    }

    public final void startRace(int meters) {
        if (meters <= 0) {
            throw new IllegalArgumentException("比赛距离必须大于 0");
        }

        System.out.println(name + " 准备起跑");
        run(meters);
    }

    protected abstract void run(int meters);
}

class Student extends Person {
    public Student(String name) {
        super(name);
    }

    @Override
    protected void run (int meters) {
        System.out.println("学生跑了 " + meters + " 米");
    }
}
