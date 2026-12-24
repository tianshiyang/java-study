package org.example.chapter19_functional.section03_stream.lesson05_to_collection;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class OrderCollectDemo {
    record OrderRow(
            String orderNo,  // 订单号
            long userId,     // 用户 ID
            int paidAmount   // 实付金额
    ) {}

    static void main() {
        List<OrderRow> rawOrders = List.of(
                new OrderRow("A001", 1001L, 120),
                new OrderRow("A002", 1002L, 80),
                new OrderRow("A003", 1001L, 50),
                new OrderRow("A001", 1001L, 999) // 重复订单，按业务规则保留第一条
        );

        Map<String, OrderRow> ordersByNo = rawOrders
                .stream()
                .collect(Collectors.toMap(
                        OrderRow::orderNo,
                        Function.identity(),
                        (first, duplicate) -> first,
                        LinkedHashMap::new
                ));

        var orders = ordersByNo.values();
        Map<Long, List<OrderRow>> ordersByUser = orders
                .stream()
                .collect(
                        Collectors
                                .groupingBy(OrderRow::userId)
                );

        Map<Long, Integer> paidByUser = orders
                .stream()
                .collect(
                        Collectors.
                                groupingBy(
                                        OrderRow::userId, Collectors.summingInt(OrderRow::paidAmount)
                                )
                );
    }
}
