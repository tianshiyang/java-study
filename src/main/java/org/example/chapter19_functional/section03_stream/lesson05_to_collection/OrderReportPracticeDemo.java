package org.example.chapter19_functional.section03_stream.lesson05_to_collection;

import org.example.chapter19_functional.section03_stream.lesson05_to_collection.OrderCollectDemo.OrderRow;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class OrderReportPracticeDemo {

    static void main() {
        // 金额单位为元，列表按下单时间从早到晚排列。
        List<OrderRow> orders = List.of(
            new OrderRow("A001", 1001L, 120),
            new OrderRow("A002", 1002L, 80),
            new OrderRow("A003", 1001L, 50),
            new OrderRow("A004", 1003L, 300),
            new OrderRow("A005", 1002L, 200),
            new OrderRow("A006", 1001L, 100)
        );

        // 01 筛选单笔实付至少 100 元的订单，按金额从高到低排列，只返回订单号。
        List<String> priorityOrderNos = orders.stream()
            .filter(orderRow -> orderRow.paidAmount() >= 100)
            .sorted(
                Comparator.comparingInt(OrderRow::paidAmount).reversed())
            .map(OrderRow::orderNo)
            .collect(Collectors.toCollection(ArrayList::new));
        System.out.println(priorityOrderNos); // [A004, A005, A001, A006]

        // 02 客服要按用户 ID 查询最近一次下单的订单号。同一用户多次出现时，保留最后一笔。
        Map<Long, String> latestOrderNoByUser = orders.stream()
            .collect(Collectors.toMap(OrderRow::userId, OrderRow::orderNo, (oldValue, newValue) -> newValue));
        System.out.println(latestOrderNoByUser); // {1001=A006, 1002=A005, 1003=A004}，键顺序不限

        // 03 只统计单笔实付至少 100 元的订单。按用户分组，把符合条件的订单号按下单顺序用英文逗号拼接。
        // TODO 返回用户 ID 到订单号文本的映射，只包含有符合条件订单的用户。
        Map<Long, String> qualifyingOrderNosByUser = orders.stream()
            .filter(orderRow -> orderRow.paidAmount() >= 100)
            .collect(Collectors.groupingBy(OrderRow::userId,
                Collectors.mapping(OrderRow::orderNo, Collectors.joining(","))));
        System.out.println(qualifyingOrderNosByUser); // {1001=A001,A006, 1002=A005, 1003=A004}，键顺序不限

        // 04 运营要给累计实付最高的两位用户发券。金额相同时，用户 ID 小的排在前面。
        Map<Long, Integer> totalPaidByUser = orders.stream()
            .collect(Collectors.toMap(OrderRow::userId, OrderRow::paidAmount, Integer::sum));
        
        System.out.println(totalPaidByUser); // {1001=270, 1002=280, 1003=300}，键顺序不限

        List<Long> topUserIds = totalPaidByUser.entrySet()
            .stream()
            .sorted(Map.Entry.<Long, Integer>comparingByValue().reversed().thenComparing(Map.Entry.comparingByKey()))
            .map(Map.Entry::getKey)
            .limit(2)
            .toList();
        System.out.println(topUserIds); // [1003, 1002]
        // 验证并列规则：把 A003 的金额从 50 改成 60，再运行。此时用户 1001 和 1002 都消费了 280 元，预期 [1003, 1001]。
    }
}
