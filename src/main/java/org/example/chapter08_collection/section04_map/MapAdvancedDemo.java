package org.example.chapter08_collection.section04_map;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MapAdvancedDemo {
    static void main() {
        Map<Long, Integer> scores = new HashMap<>();
        scores.put(1001L, 80);

        System.out.println(scores.getOrDefault(1001L, 0));
        System.out.println(scores.getOrDefault(1002L, 0));

        scores.put(1003L, null);
        System.out.println(scores.getOrDefault(1003L, 0));

        Map<Long, String> users = new HashMap<>();
        users.putIfAbsent(1001L, "张三");
        users.putIfAbsent(1001L, "李三峰");
        System.out.println(users.get(1001L));

        Map<String, List<String>> departments = new HashMap<>();
        departments.computeIfAbsent("技术部", key -> new ArrayList<>()).add("张三");


        List<String> products = List.of(
                "手机", "电脑", "手机", "耳机", "手机", "电脑"
        );
        Map<String, Integer> counts = new HashMap<>();
        for (String product : products) {
            int count = counts.getOrDefault(product, 0);
            counts.put(product, count + 1);
        }

        for (String product : products) {
            counts.merge(product, 1, (oldValue, newValue) -> oldValue + newValue);
        }

    }
}
