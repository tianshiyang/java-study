package org.example.chapter07_generics.section04_type_erasure;

import org.example.chapter07_generics.section03_write_generics.Pair;

public class ErasureDemo {

    static void main() {

        Pair<String> names = new Pair<>("张三", "李四");

        Pair<Integer> ages = new Pair<>(18, 25);

        System.out.println(names.getClass());
        System.out.println(ages.getClass());

        System.out.println(names.getClass() == ages.getClass());
    }
}
