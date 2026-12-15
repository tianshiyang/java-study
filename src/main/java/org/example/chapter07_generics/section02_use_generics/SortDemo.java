package org.example.chapter07_generics.section02_use_generics;

import java.util.Arrays;

public class SortDemo {
    static void main() {
        String[] names = {"Bob", "Alice", "Lily"};

        Arrays.sort(names);
        System.out.println(Arrays.toString(names));

        Student[] students = {
                new Student("Bob", 61),
                new Student("Alice", 88),
                new Student("Lily", 75)
        };

        Arrays.sort(students);
        System.out.println(Arrays.toString(students));
    }
}
