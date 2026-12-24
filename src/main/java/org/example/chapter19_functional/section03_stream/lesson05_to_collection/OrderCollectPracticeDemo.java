package org.example.chapter19_functional.section03_stream.lesson05_to_collection;

import org.example.chapter19_functional.section03_stream.lesson05_to_collection.OrderCollectDemo.OrderRow;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class OrderCollectPracticeDemo {

    static void main() {
        List<OrderRow> orders = List.of(
                new OrderRow("A001", 1001L, 120),
                new OrderRow("A002", 1002L, 80),
                new OrderRow("A003", 1001L, 50),
                new OrderRow("A004", 1003L, 300),
                new OrderRow("A005", 1002L, 200),
                new OrderRow("A006", 1001L, 100)
        );

        // 每题独立使用 orders。把 TODO 下一行等号右边的占位值替换成你的 Stream 表达式。

        // ==================== 需求01：提取订单编号 ====================
        List<String> orderNos = orders
                .stream()
                .map(OrderRow::orderNo)
                .collect(Collectors.toCollection(ArrayList::new));
        System.out.println(orderNos);
        // [A001, A002, A003, A004, A005, A006]
        orderNos.add("A007");
        System.out.println(orderNos.size()); // 7
        System.out.println(orders.size()); // 6

        // ==================== 需求02：提取下单用户 ====================
        Set<Long> userIds = orders.stream().map(OrderRow::userId).collect(Collectors.toCollection(LinkedHashSet::new));
        System.out.println(userIds);
        // [1001, 1002, 1003]

        // ==================== 需求03：拼接订单编号 ====================
        String orderNoText = orders.stream().map(OrderRow::orderNo).collect(Collectors.joining(","));
        System.out.println(orderNoText);
        // A001,A002,A003,A004,A005,A006

        // ==================== 需求04：根据订单号查询金额 ====================
        Map<String, Integer> amountByOrderNo = orders
                .stream()
                .collect(
                        Collectors
                                .toMap(
                                        OrderRow::orderNo,
                                        OrderRow::paidAmount
                                )
                );
        System.out.println(amountByOrderNo);
        // {A001=120, A002=80, A003=50, A004=300, A005=200, A006=100}，键顺序不限

        // ==================== 需求05：查询每个用户的首单 ====================
        Map<Long, OrderRow> firstOrderByUser = orders.stream().collect(Collectors.toMap(OrderRow::userId, orderRow -> orderRow, (oldValue, newValue) -> oldValue));
        System.out.println(firstOrderByUser);
        // 查看每个订单对象的 orderNo：1001 → A001，1002 → A002，1003 → A004

        // ==================== 需求06：查询每个用户金额最高的订单 ====================
        Map<Long, OrderRow> maxOrderByUser = orders.stream()
                .collect(Collectors
                        .toMap(
                                OrderRow::userId,
                                Function.identity(),
                                (oldValue, newValue) -> oldValue.paidAmount() >= newValue.paidAmount() ? oldValue : newValue,
                                LinkedHashMap::new
                        )
                );
        System.out.println(maxOrderByUser.keySet()); // [1001, 1002, 1003]
        System.out.println(maxOrderByUser);
        // 查看每个订单对象的 orderNo：1001 → A001，1002 → A005，1003 → A004

        // ==================== 需求07：用 toMap 汇总消费 ====================
        Map<Long, Integer> totalAmountByUser = orders.stream().collect(Collectors.toMap(OrderRow::userId, OrderRow::paidAmount, Integer::sum));
        System.out.println(totalAmountByUser);
        // {1001=270, 1002=280, 1003=300}

        // ==================== 需求08：按用户分组订单 ====================
        Map<Long, List<OrderRow>> ordersByUser = orders.stream().collect(Collectors.groupingBy(OrderRow::userId));
        System.out.println(ordersByUser);
        // 查看各组的 orderNo：1001 → [A001, A003, A006]，1002 → [A002, A005]，1003 → [A004]

        // ==================== 需求09：统计每个用户的订单数 ====================
        Map<Long, Long> orderCountByUser = orders.stream().collect(Collectors.groupingBy(OrderRow::userId, Collectors.counting()));
        System.out.println(orderCountByUser);
        // {1001=3, 1002=2, 1003=1}

        // ==================== 需求10：用 groupingBy 汇总消费 ====================
        Map<Long, Integer> totalAmountByUser2 = orders.stream().collect(Collectors.groupingBy(OrderRow::userId, Collectors.summingInt(OrderRow::paidAmount)));
        System.out.println(totalAmountByUser2);
        // {1001=270, 1002=280, 1003=300}

        // ==================== 需求11：收集每个用户的订单编号 ====================
        Map<Long, List<String>> orderNosByUser = orders.stream().collect(Collectors.groupingBy(OrderRow::userId, Collectors.mapping(OrderRow::orderNo, Collectors.toList())));
        System.out.println(orderNosByUser);
        // {1001=[A001, A003, A006], 1002=[A002, A005], 1003=[A004]}

        // ==================== 需求12：拼接每个用户的订单编号 ====================
        // TODO 按原顺序将每个用户的订单号拼成一个字符串
        Map<Long, String> orderNoTextByUser = orders.stream().collect(
                Collectors.groupingBy(
                        OrderRow::userId,
                        Collectors.mapping(OrderRow::orderNo,
                                Collectors.joining(",")
                        )
                )
        );
        System.out.println(orderNoTextByUser);
        System.out.println(orderNoTextByUser.get(1001L)); // A001,A003,A006
        System.out.println(orderNoTextByUser.get(1002L)); // A002,A005
        System.out.println(orderNoTextByUser.get(1003L)); // A004

        // ==================== 需求13：统计大额订单 ====================
        Map<Long, Integer> result = orders
                .stream()
                .filter(orderRow -> orderRow.paidAmount() >= 100)
                .sorted(Comparator.comparing(OrderRow::userId).reversed())
                .collect(
                        Collectors
                                .groupingBy(OrderRow::userId, Collectors.summingInt(OrderRow::paidAmount))
                );
        System.out.println(result);
        // {1001=220, 1002=200, 1003=300}
    }
}
