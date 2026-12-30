package org.example.chapter10_datetime.lesson06_order_report;

import org.example.chapter08_collection.practice_order_system.OrderStatus;

import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class OrderService {
    private static final Duration PAYMENT_WINDOW = Duration.ofMinutes(30);

    // 计算订单的支付截止时刻
    public Instant calculateDeadline(Order order) {
        return order.createdAt().plus(PAYMENT_WINDOW);
    }

    // 判断当前是否允许支付
    public boolean canPay(Order order, Instant now) {
        if (!order.status().equals(OrderStatus.PENDING)) {
            return false;
        }
        return now.isBefore(calculateDeadline(order));
    }

    // 计算剩余支付时长
    public Duration remainingTime(Order order, Instant now) {
        if (!canPay(order, now)) {
            return Duration.ZERO;
        }
        Instant deadline = calculateDeadline(order);
        return Duration.between(now, deadline);
    }

    // 按门店时区展示支付时刻
    public String formatPaidAt(Instant paidAt, ZoneId zone) {

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("uuuu-MM-dd HH:mm:ss");
        return ZonedDateTime.ofInstant(paidAt, zone).format(formatter);
    }

    // 汇总门店当地一天内的有效支付
    public DailyReport buildReport(List<Order> orders, LocalDate date, ZoneId zone) {
        Instant start = date.atStartOfDay(zone).toInstant();
        Instant end = date.plusDays(1).atStartOfDay(zone).toInstant();

        List<Order> validOrders = orders.stream()
            .filter(order -> order.status() == OrderStatus.PAID
                || order.status() == OrderStatus.SHIPPED
                || order.status() == OrderStatus.COMPLETED)
            .filter(order -> order.paidAt() != null)
            .filter(order -> !order.paidAt().isBefore(start)
                && order.paidAt().isBefore(end))
            .toList();

        List<String> orderNos = validOrders.stream().map(Order::orderNo).toList();

        long totalInCents = validOrders.stream().mapToLong(Order::amountInCents).sum();

        return new DailyReport(orderNos, totalInCents);
    }
}
