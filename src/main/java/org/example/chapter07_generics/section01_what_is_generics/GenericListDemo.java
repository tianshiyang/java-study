package org.example.chapter07_generics.section01_what_is_generics;

import java.util.ArrayList;

public class GenericListDemo {
    static void main() {
        ArrayList<String> names = new ArrayList<>();

        names.add("张三");
        names.add("李四");
        names.add("王五");

//        ArrayList<int> numbers = new ArrayList<int>();

//        names.add(10);
//        names.add(true);
//        names.add(12.5);

        String firstName = names.get(0);

        System.out.println(firstName);
        System.out.println(firstName.length());
        System.out.println(names.size());
    }
}
