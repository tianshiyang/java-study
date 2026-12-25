package org.example.chapter19_functional.practice;

import org.example.chapter08_collection.practice_order_system.Order;
import org.example.chapter08_collection.practice_order_system.OrderItem;
import org.example.chapter08_collection.practice_order_system.OrderStatus;
import org.example.chapter08_collection.practice_order_system.Product;

import java.util.Comparator;
import java.util.IntSummaryStatistics;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class OrderReportDemo {
    static void main() {
        List<Product> products = List.of(new Product(101L, "键盘", 120), new Product(102L, "鼠标", 60),
            new Product(103L, "耳机", 100), new Product(104L, "手机壳", 30));
        List<Order> orders = List.of(
            new Order("A001", 1003L, OrderStatus.PAID, List.of(new OrderItem(103L, 3))),
            new Order("A002", 1002L, OrderStatus.PAID, List.of(new OrderItem(103L, 1))),
            new Order("A003", 1001L, OrderStatus.COMPLETED, List.of(new OrderItem(101L, 1), new OrderItem(102L, 1))),
            new Order("A004", 1001L, OrderStatus.SHIPPED, List.of(new OrderItem(103L, 1))),
            new Order("A005", 1002L, OrderStatus.PAID, List.of(new OrderItem(101L, 3))),
            new Order("A006", 1003L, OrderStatus.PENDING, List.of(new OrderItem(104L, 2))),
            new Order("A007", 1004L, OrderStatus.CANCELLED, List.of(new OrderItem(101L, 10))),
            new Order("A001", 1003L, OrderStatus.PAID, List.of(new OrderItem(103L, 100)))
        );

        // 0. 筛选有效订单，按订单号去重，保留首次出现的有效记录。
        // 方式1 因为实现了Order的hashcode和equals
        // List<Order> validOrders = orders.stream()
        //     .filter(order -> List.of(OrderStatus.PAID, OrderStatus.COMPLETED, OrderStatus.SHIPPED)
        //         .contains(order.status())).distinct().toList();

        // 方式2 通过toMap的第三个数组搞
        List<Order> validOrders = orders.stream()
            .filter(order -> List.of(OrderStatus.PAID, OrderStatus.COMPLETED, OrderStatus.SHIPPED)
                .contains(order.status()))
            .collect(Collectors.toMap(
                Order::orderNo,
                Function.identity(),
                (oldValue, newValue) -> oldValue,
                LinkedHashMap::new
            ))
            .values().stream().toList();
        System.out.println(validOrders.size()); // 5

        // 01 查询买过指定商品的用户 ID。按首次有效购买的顺序排列，每人只出现一次。
        long productId = 103L;
        List<Long> buyerIds = validOrders.stream()
            .filter(order -> order.items().stream().filter(orderItem -> orderItem.productId().equals(productId)).count()
                > 0)
            .map(Order::userId)
            .toList();
        System.out.println(buyerIds); // [1003, 1002, 1001]。改查 104L 时应为 []。

        // 02 按商品 ID 统计有效销量。按商品录入顺序输出，未售出的商品也显示 0。
        // 第一步：展开有效订单的明细，按商品 ID 累加购买数量。
        Map<Long, Integer> quantityByProduct = validOrders.stream()
            .flatMap(order -> order.items().stream())
            .collect(Collectors.groupingBy(OrderItem::productId, Collectors.summingInt(OrderItem::quantity)));

        // 第二步：按录入顺序遍历全部商品，从销量表中查出当前商品的销量，查不到就填 0。
        Map<Long, Integer> salesByProduct = products.stream()
            .collect(Collectors.toMap(
                Product::id,
                product -> quantityByProduct.getOrDefault(product.id(), 0),
                (first, duplicate) -> first,
                LinkedHashMap::new
            ));
        System.out.println(salesByProduct); // {101=4, 102=1, 103=5, 104=0}

        // 03 按有效订单的原价总额取前两名。总额相同时，订单多的优先，再按用户 ID 升序。
        Map<Long, Integer> productPrice = products.stream()
            .collect(Collectors.toMap(Product::id, Product::price));

        // 每笔订单只产生一个金额，因此 getSum() 是用户的原价总额，getCount() 是订单数。
        Map<Long, IntSummaryStatistics> statisticsByUser = validOrders.stream()
            .collect(Collectors.groupingBy(
                Order::userId,
                Collectors.summarizingInt(order -> order.items().stream()
                    .mapToInt(item -> item.quantity() * productPrice.get(item.productId()))
                    .sum())
            ));

        // reversed() 同时反转前两项，最后加上的用户 ID 仍按升序排列。
        Comparator<Map.Entry<Long, IntSummaryStatistics>> rankingRule = Comparator
            .comparingLong((Map.Entry<Long, IntSummaryStatistics> entry) -> entry.getValue().getSum())
            .thenComparingLong(entry -> entry.getValue().getCount())
            .reversed()
            .thenComparing(Map.Entry::getKey);

        List<Long> topBuyerIds = statisticsByUser.entrySet().stream()
            .sorted(rankingRule)
            .limit(2)
            .map(Map.Entry::getKey)
            .toList();
        System.out.println(topBuyerIds); // [1002, 1003]，原价总额依次为 460 元、300 元。
    }
}
