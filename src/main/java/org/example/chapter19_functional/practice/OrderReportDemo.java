package org.example.chapter19_functional.practice;

import org.example.chapter08_collection.practice_order_system.Order;
import org.example.chapter08_collection.practice_order_system.OrderItem;
import org.example.chapter08_collection.practice_order_system.OrderService;
import org.example.chapter08_collection.practice_order_system.OrderStatus;
import org.example.chapter08_collection.practice_order_system.Product;
import org.example.chapter08_collection.practice_order_system.User;

import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class OrderReportDemo {
    static void main() {
        List<User> users = List.of(new User(1001L, "张三", false), new User(1002L, "李四", true),
            new User(1003L, "王五", true), new User(1004L, "赵六", true));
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
        OrderService service = new OrderService(users, products, orders, Map.of(0, 0, 100, 10, 300, 40, 1000, 200));

        // 0. 从 service.getOrders() 取已按订单号去重的数据，只保留 PAID、SHIPPED、COMPLETED。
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
        Map<Long, Integer> salesByProduct = Map.of(); // TODO 使用 validOrders 和 products
        System.out.println(salesByProduct); // {101=4, 102=1, 103=5, 104=0}

        // 03 取消费前两名的用户 ID。依次按总实付降序、有效订单数降序、用户 ID 升序。
        // 单笔实付直接用 service.calculatePaidAmount(order)。可拆成多个中间变量。
        List<Long> topBuyerIds = List.of(); // TODO 使用 validOrders
        System.out.println(topBuyerIds); // [1002, 1001]。1001 和 1003 都实付 260 元，订单数分别为 2 和 1。
    }
}
