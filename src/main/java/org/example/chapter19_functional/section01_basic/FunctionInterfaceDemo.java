package org.example.chapter19_functional.section01_basic;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class FunctionInterfaceDemo {
    static void main() {
        // 判断
        Predicate<Integer> isAdult = age -> age >= 18;
        System.out.println(isAdult.test(20));

        // 数据转化
        Function<String, Integer> parseNumber = str -> Integer.parseInt("123");

        // 消费数据
        Consumer<String> logger = message -> System.out.println(message);

        // 提供数据
        Supplier<List<String>> createList = () -> new ArrayList<>();
        List<String> list1 = createList.get();

        Predicate<Integer> greaterThan100 = greaterThan(100);
        System.out.println(greaterThan100.test(120)); // true

        int minAmount = 100;

        Predicate<Integer> check = amount -> amount >= minAmount;

    }

    static Predicate<Integer> greaterThan(int min) {
        return number -> number > min;
    }
}
