package org.example.chapter07_generics.section01_what_is_generics;

import java.util.ArrayList;

public class GenericInheritanceDemo {
    static void main() {
//        Person person = new Person();
//        Student student = new Student();
//        Person anotherPerson = student;
//        anotherPerson.run();
        ArrayList<Person> people = new ArrayList<>();
        people.add(new Person());
        people.add(new Student());

        for (Person person : people) {
            person.run();
        }
    }
}

class Person {
    public void run() {
        System.out.println("普通人跑步");
    }
}

class Student extends Person {
    @Override
    public void run() {
        System.out.println("学生跑步");
    }

    public void study() {
        System.out.println("学生学习");
    }
}
