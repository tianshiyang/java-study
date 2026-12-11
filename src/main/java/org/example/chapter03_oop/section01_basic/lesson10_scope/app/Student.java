package org.example.chapter03_oop.section01_basic.lesson10_scope.app;

import org.example.chapter03_oop.section01_basic.lesson10_scope.people.Person;

public class Student extends Person {
    public void inspect(Student other, Person person) {
        // 不同包的子类
        System.out.println(this.publicName);
        System.out.println(this.protectedName);
        // System.out.println(this.defaultName); // 访问不到
        // System.out.println(this.privateName); // 访问不到

        // 另一个student继承的对象
        System.out.println(other.publicName);
        System.out.println(other.protectedName);
        // System.out.println(other.defaultName); // 访问不到
        // System.out.println(other.privateName); // 访问不到


        System.out.println(person.publicName);
        // System.out.println(person.protectedName); // 访问不到
        // System.out.println(person.defaultName); // 访问不到
        // System.out.println(person.privateName); // 访问不到

    }
}
