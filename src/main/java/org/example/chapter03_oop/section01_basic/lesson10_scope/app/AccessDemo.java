package org.example.chapter03_oop.section01_basic.lesson10_scope.app;
import org.example.chapter03_oop.section01_basic.lesson10_scope.people.Person;

public class AccessDemo {
    static void main() {
        Student student = new Student();
        student.inspect(student, student);

        Person person = new Person();
        System.out.println(person.publicName);
        System.out.println(person.readPrivateName());

        // System.out.println(person.protectedName);
        // System.out.println(person.packageName);
        // System.out.println(person.privateName);
    }
}
