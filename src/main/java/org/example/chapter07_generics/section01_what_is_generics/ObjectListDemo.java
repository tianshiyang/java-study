package org.example.chapter07_generics.section01_what_is_generics;

import java.util.ArrayList;

public class ObjectListDemo {
    static void main() {
        ArrayList<Object> names = new ArrayList<>();
        names.add("张三");
        names.add(100);
        names.add(true);

        System.out.println(names);

        String firstName = (String) names.get(0);
//        String secondName = (String) names.get(1);

        System.out.println(firstName);
//        System.out.println(secondName);
    }
}
