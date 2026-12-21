package org.example.chapter08_collection.section07_tree_map;

import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

public class DiscountDemo {
    static void main() {
        NavigableMap<Integer, Integer> discounts = new TreeMap<>();
        discounts.put(0, 0);
        discounts.put(100, 10);
        discounts.put(300, 40);
        discounts.put(500, 80);
        discounts.put(1000, 200);

        Map.Entry<Integer, Integer> rule = discounts.floorEntry(300);
        System.out.println(rule.getKey());
        System.out.println(rule.getValue());

        discounts.firstKey(); // 最小key
        discounts.lastKey(); // 最大key
        discounts.floorKey(300); // 小于等于300的最大key
        discounts.lowerKey(300); // 严格小于300的最大key
        discounts.ceilingKey(300); // 大于等于300的最小key
        discounts.higherKey(300); // 严格大于300的最小key

        // 范围查询
        System.out.println(discounts.subMap(100, 500));// 获取大于等于100、小于500的规则
        System.out.println(discounts.subMap(100, true, 400, true));// 获取大于等于100、小于等于500的规则
        System.out.println(discounts.headMap(500)); // 获取小于500的规则
        System.out.println(discounts.tailMap(500)); // 获取大于等于500的规则
    }
}
