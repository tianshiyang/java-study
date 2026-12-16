package org.example.chapter07_generics.section05_extends;

import java.util.ArrayList;
import java.util.List;

public class SchoolDemo {
    static void main() {
        List<Student> students = new ArrayList<>();
        students.add(new Student("张三"));
        students.add(new Student("李四"));

        List<Teacher> teachers = new ArrayList<>();
        teachers.add(new Teacher("王老师"));
        teachers.add(new Teacher("赵老师"));

        eat(teachers);
        eat(students);

        Person person = getFirst(teachers);
        Student student = getFirst(students);
    }

    static void eat(List<? extends Person> people) {
//        people.add(new Person("普通人"));   // ❌
//        people.add(new Student("学生"));    // ❌
//        people.add(new Teacher("老师"));    // ❌
        for (Person person : people) {
            person.eat();
        }
    }

//    static Person getFirst(List<? extends Person> people) {
//        return people.get(0);
//    }

    static <T extends Person> T getFirst(List<T> people) {
        return people.get(0);
    }
}
