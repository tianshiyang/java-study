package org.example.chapter03_oop.section02_core.lesson03_string_joiner;

import java.util.StringJoiner;

public class Main {
    static void main() {
        String[] names = {"Bob", "Alice", "Grace"};
        var sj = new StringJoiner(", ", "hello ", "!");

        for (String name : names) {
            sj.add(name);
        }

        System.out.println(sj.toString());;
    }
}
