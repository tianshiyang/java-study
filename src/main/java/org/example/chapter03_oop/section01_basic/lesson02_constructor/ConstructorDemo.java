package org.example.chapter03_oop.section01_basic.lesson02_constructor;

public class ConstructorDemo {
    public static void main(String[] args) {
//        Person person = new Person("小明", 20);
//
//        System.out.println(person.getName());
//        System.out.println(person.getAge());
//
//        Person person2 = new Person("小红");
//
//        System.out.println(person2.getName());
//        System.out.println(person2.getAge());
//
//        Person person3 = new Person();
//
//        System.out.println(person3.getName());
//        System.out.println(person3.getAge());
//
//        Person person4 = new Person("小李", -1);
//
//        System.out.println(person4.getName());
//        System.out.println(person4.getAge());
//
        Person person5 = new Person("小明", 20);
        Student student = new Student("小红", 22);

        System.out.println(person5.getName());
        System.out.println(student.getName());
    }
}
