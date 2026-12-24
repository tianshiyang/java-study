package org.example.chapter19_functional.section03_stream.lesson02_map;

import org.example.chapter08_collection.practice_order_system.Order;
import org.example.chapter08_collection.practice_order_system.OrderItem;
import org.example.chapter08_collection.practice_order_system.OrderStatus;

import java.util.List;
import java.util.Map;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class OrderItemStreamDemo {
    static void main() {
        List<Order> orders = List.of(
            new Order("A001", 1001L, OrderStatus.PAID, List.of(new OrderItem(101L, 2), new OrderItem(102L, 1))),
            new Order("A002", 1002L, OrderStatus.PAID, List.of(new OrderItem(101L, 3)))
        );

        List<Long> productIds = orders.stream()
            .flatMap(order -> order.items().stream())
            .map(OrderItem::productId)
            .distinct()
            .toList();
        System.out.println(productIds); // [101, 102]

        // TODO 按商品 ID 汇总销量。同一种商品在多笔订单中出现时，累加购买数量。
        // System.out.println(orders.stream().flatMap(order -> order.items().stream()));
        Map<Long, Integer> quantityByProduct = orders.stream().flatMap(order -> order.items().stream()).collect(
            Collectors.groupingBy(OrderItem::productId, Collectors.summingInt(OrderItem::quantity)));
        System.out.println(quantityByProduct); // {101=5, 102=1}，键顺序不限
    }
}
