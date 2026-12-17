package org.example.chapter07_generics.section06_super;

import java.util.ArrayList;
import java.util.List;

public class NumberSuperDemo {
    static void main() {
        List<Object> objects = new ArrayList<>();
        List<Number> numbers = new ArrayList<>();
        List<Integer> integers = new ArrayList<>();

        objects.add("Hello");
        numbers.add(100);
        integers.add(200);

        // 实验1：接收列表
        List<Number> a = numbers;
//        List<Number> b = objects; // 泛型不变性，无法接收父类泛型列表

        // super通配符
        List<? super Number> c = numbers; // 接收自身泛型列表
        List<? super Number> d = objects; // 接收父类泛型列表
//        List<? super Number> e = integers; // 无法接收子类泛型列表

        // 实验2：添加元素
        List<? super Number> list = objects;
        list.add(100);
        list.add(3.14);
        list.add(10L);
//        list.add(new Object());

        Number number = 20;
        list.add(number); // 添加Number自身类型

//        list.add(new Object()); // 无法添加父类对象
//        list.add("java"); // String 不属于Number

        // 实验3 获取元素
        System.out.println(list);
        Object obj = list.get(0);

//        Number n = list.get(0); // 无法保证读取到的是 Number
    }
}
