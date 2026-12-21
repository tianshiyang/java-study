package org.example.chapter08_collection.section07_tree_map;

import java.util.Comparator;
import java.util.Map;
import java.util.TreeMap;

public class TreeMapDemo {
    static void main() {
        Map<Integer, String> products = new TreeMap<>(Comparator.reverseOrder());

        products.put(30, "手机");
        products.put(10, "电脑");
        products.put(50, "键盘");
        products.put(20, "耳机");
        products.put(40, "鼠标");

        System.out.println(products);
        // {10=电脑, 20=耳机, 30=手机, 40=鼠标, 50=键盘}

        products.put(15, "平板");

        System.out.println(products.keySet());
    }
}
