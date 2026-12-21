package org.example.chapter08_collection.section07_tree_map;

import java.util.EnumMap;
import java.util.Map;

public class EnumMapDemo {
    static void main() {
        Map<OrderStatus, String> statusNames = new EnumMap<>(OrderStatus.class);

        statusNames.put(OrderStatus.COMPLETED, "已完成");
        statusNames.put(OrderStatus.PENDING, "待支付");
        statusNames.put(OrderStatus.PAID, "已支付");
        statusNames.put(OrderStatus.CANCELLED, "已取消");

        System.out.println(statusNames.get(OrderStatus.PAID));
        System.out.println(statusNames.keySet());
    }
}
enum OrderStatus {
    PENDING,
    PAID,
    COMPLETED,
    CANCELLED
}