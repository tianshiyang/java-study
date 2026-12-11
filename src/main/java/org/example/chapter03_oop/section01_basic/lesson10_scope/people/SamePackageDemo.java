package org.example.chapter03_oop.section01_basic.lesson10_scope.people;

public class SamePackageDemo {
    static void main() {
        Person person = new Person();
        System.out.println(person.publicName);
        System.out.println(person.protectedName);
        System.out.println(person.defaultName);
        // System.out.println(person.privateName); // 访问不到
    }
}
