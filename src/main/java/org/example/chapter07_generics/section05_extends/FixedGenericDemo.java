package org.example.chapter07_generics.section05_extends;

import java.util.ArrayList;
import java.util.List;

public class FixedGenericDemo {
    static void main() {
        List<Person> people = new ArrayList<>(); // 普通人列表
        List<Student> students = new ArrayList<>(); // 学生列表
        List<CollegeStudent> colleges = new ArrayList<>(); // 大学生列表

        Person person = new Person();
        Student student = new Student();
        CollegeStudent college = new CollegeStudent();


        // 向普通人列表添加元素，相当于 add(Person value)
        people.add(person);  // ✅ 添加自身类型
        people.add(student); // ✅ 添加子类，Student 可以向上转型为 Person
        people.add(college); // ✅ 添加子类，CollegeStudent 可以向上转型为 Person

        // 向学生列表添加元素，相当于 add(Student value)
        // students.add(person); // ❌ 添加父类，普通人不一定是学生
        students.add(student);   // ✅ 添加自身类型
        students.add(college);   // ✅ 添加子类，大学生一定是学生

        // 向大学生列表添加元素，相当于 add(CollegeStudent value)
        // colleges.add(person);  // ❌ 添加父类，普通人不一定是大学生
        // colleges.add(student); // ❌ 添加父类，学生不一定是大学生
        colleges.add(college);    // ✅ 添加自身类型

        // 从普通人列表获取元素，相当于 Person get(int index)
        Person p1 = people.get(0);          // ✅ 自身类型接收
        // Student p2 = people.get(0);      // ❌ 父类返回值无法直接赋值给子类
        // CollegeStudent p3 = people.get(0); // ❌ 普通人不一定是大学生

        // 从学生列表获取元素，相当于 Student get(int index)
        Person s1 = students.get(0);          // ✅ 使用父类接收，向上转型
        Student s2 = students.get(0);         // ✅ 自身类型接收
        // CollegeStudent s3 = students.get(0); // ❌ 学生不一定是大学生

        // 从大学生列表获取元素，相当于 CollegeStudent get(int index)
        Person c1 = colleges.get(0);         // ✅ 使用父类接收，向上转型
        Student c2 = colleges.get(0);        // ✅ 使用父类接收，向上转型
        CollegeStudent c3 = colleges.get(0); // ✅ 自身类型接收

        Person p4 = new CollegeStudent(); // ✅ 声明类型为 Person，实际类型为 CollegeStudent
        // students.add(p4); // ❌ 编译器无法保证 Person 一定是 Student
        // colleges.add(p4); // ❌ 编译器无法保证 Person 一定是 CollegeStudent

        people.add(p4);     // ✅ 编译器认为 p4 是 Person

        if (p4 instanceof CollegeStudent cs) { // 判断实际对象是否为大学生
            students.add(cs); // ✅ 类型判断通过，cs 的类型为 CollegeStudent
            colleges.add(cs); // ✅ 类型判断通过，cs 的类型为 CollegeStudent
        }

    }
}

class Person {

    public void eat() {
        System.out.println("吃饭");
    }
}

class Student extends Person {

    public void study() {
        System.out.println("学习");
    }
}

class CollegeStudent extends Student {

    public void research() {
        System.out.println("科研");
    }
}
