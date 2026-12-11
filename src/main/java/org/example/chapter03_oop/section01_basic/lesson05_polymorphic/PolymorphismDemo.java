package org.example.chapter03_oop.section01_basic.lesson05_polymorphic;

public class PolymorphismDemo {
    static void main() {
        Person person = new Person();
        Student student = new Student();

        startRace(person, 1);
        startRace(student, 2);

    }
    static void startRace(Person participant, int s) {
        participant.run(s);
    }
}

class Person {
//    void run() {
//        System.out.println("普通人开始跑步");
//    }
    void run(int s) {
        System.out.println("普通人开始跑步" + s);
    }
}

class Student extends Person {
    @Override
    void run(int s) {
        System.out.println("学生开始跑步" + s);
    }
}
