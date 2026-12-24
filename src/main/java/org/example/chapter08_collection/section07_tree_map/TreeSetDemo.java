package org.example.chapter08_collection.section07_tree_map;

import java.util.*;

public class TreeSetDemo {
    static void main() {
        NavigableSet<Integer> numbers = new TreeSet<>();
        numbers.addAll(List.of(30, 10, 50, 20, 30, 40));

        System.out.println(numbers);
        // [10, 20, 30, 40, 50]，自动排序并去重

        System.out.println(numbers.first()); // 10

        System.out.println(numbers.last()); // 50

        System.out.println(numbers.floor(25)); // 20

        System.out.println(numbers.ceiling(25)); // 30

        System.out.println(numbers.subSet(20, 50));

        Set<ExamStudent> students = new TreeSet<>(
            Comparator.comparingInt(ExamStudent::score)
                .reversed()
                .thenComparing(ExamStudent::id)
        );
        System.out.println(students.add(new ExamStudent(1L, "张三", 90))); // true

        System.out.println(students.add(new ExamStudent(2L, "李四", 80))); // true

        System.out.println(students.add(new ExamStudent(3L, "王五", 90))); // false
        System.out.println(students.size());
    }
}
