package org.example.chapter10_datetime.lesson06_order_report;

import org.example.chapter08_collection.practice_order_system.OrderStatus;

import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.List;

public class OrderReportDemo {
    // 运行订单支付与日报验收用例
    static void main() {
        OrderService service = new OrderService();

        // ==================== 订单数据（金额单位为分，时间为 UTC） ====================
        List<Order> orders = List.of(
            new Order("A001", OrderStatus.PAID, 1000L,
                Instant.parse("2026-03-31T15:50:00Z"), Instant.parse("2026-03-31T15:59:59.999Z")),
            new Order("A002", OrderStatus.SHIPPED, 2000L,
                Instant.parse("2026-03-31T15:55:00Z"), Instant.parse("2026-03-31T16:00:00Z")),
            new Order("A003", OrderStatus.COMPLETED, 3000L,
                Instant.parse("2026-04-01T03:45:00Z"), Instant.parse("2026-04-01T04:00:00Z")),
            new Order("A004", OrderStatus.PAID, 4000L,
                Instant.parse("2026-04-01T15:45:00Z"), Instant.parse("2026-04-01T15:59:59.999Z")),
            new Order("A005", OrderStatus.PAID, 5000L,
                Instant.parse("2026-04-01T15:50:00Z"), Instant.parse("2026-04-01T16:00:00Z")),
            new Order("A006", OrderStatus.PENDING, 6000L, Instant.parse("2026-04-01T15:45:00Z"), null),
            new Order("A007", OrderStatus.CANCELLED, 7000L, Instant.parse("2026-04-01T05:00:00Z"), null)
        );

        Order paid = orders.getFirst(); // A001
        Order pending = orders.get(5);  // A006
        Order cancelled = orders.getLast(); // A007
        Instant deadline = Instant.parse("2026-04-01T16:15:00Z");
        Instant before = deadline.minusMillis(1);
        Instant after = deadline.plusSeconds(1);
        Instant paidCheckAt = Instant.parse("2026-03-31T16:00:00Z");
        Instant cancelledCheckAt = Instant.parse("2026-04-01T05:05:00Z");

        // ==================== 需求 01：计算支付截止时刻 ====================
        System.out.println("===== 01 支付截止时刻 =====");
        System.out.println(service.calculateDeadline(pending)); // 2026-04-01T16:15:00Z（上海已跨天）
        System.out.println(service.calculateDeadline(paid));    // 2026-03-31T16:20:00Z

        // ==================== 需求 02：判断是否允许支付 ====================
        System.out.println("===== 02 是否允许支付 =====");
        System.out.println(service.canPay(pending, before));             // true，截止前 1 毫秒
        System.out.println(service.canPay(pending, deadline));           // false，刚好截止
        System.out.println(service.canPay(pending, after));              // false，已超时
        System.out.println(service.canPay(paid, paidCheckAt));           // false，已支付
        System.out.println(service.canPay(cancelled, cancelledCheckAt)); // false，已取消

        // ==================== 需求 03：计算剩余支付时长 ====================
        System.out.println("===== 03 剩余支付时长 =====");
        System.out.println(service.remainingTime(pending, pending.createdAt())); // PT30M，刚下单
        System.out.println(service.remainingTime(pending, before));             // PT0.001S，剩 1 毫秒
        System.out.println(service.remainingTime(pending, deadline));           // PT0S，刚好截止
        System.out.println(service.remainingTime(pending, after));              // PT0S，已超时
        System.out.println(service.remainingTime(paid, paidCheckAt));           // PT0S，已支付
        System.out.println(service.remainingTime(cancelled, cancelledCheckAt)); // PT0S，已取消

        // ==================== 需求 04：展示同一笔订单的当地支付时间 ====================
        System.out.println("===== 04 支付时间 =====");
        ZoneId shanghai = ZoneId.of("Asia/Shanghai");
        ZoneId newYork = ZoneId.of("America/New_York");
        Instant paidAt = orders.get(1).paidAt(); // A002
        System.out.println(service.formatPaidAt(paidAt, shanghai));                // 2026-04-01 00:00:00
        System.out.println(service.formatPaidAt(paidAt, ZoneId.of("Asia/Tokyo"))); // 2026-04-01 01:00:00
        System.out.println(service.formatPaidAt(paidAt, newYork));                 // 2026-03-31 12:00:00

        // ==================== 需求 05：按门店当地日期统计日报 ====================
        System.out.println("===== 05 门店日报（金额单位为分） =====");
        LocalDate date = LocalDate.parse("2026-04-01");

        // 上海连续三天，注意 A002 和 A005 刚好在当地零点支付
        System.out.println(service.buildReport(orders, date.minusDays(1), shanghai));
        // DailyReport[orderNos=[A001], totalInCents=1000]
        System.out.println(service.buildReport(orders, date, shanghai));
        // DailyReport[orderNos=[A002, A003, A004], totalInCents=9000]
        System.out.println(service.buildReport(orders, date.plusDays(1), shanghai));
        // DailyReport[orderNos=[A005], totalInCents=5000]

        // 纽约同一天
        System.out.println(service.buildReport(orders, date, newYork));
        // DailyReport[orderNos=[A003, A004, A005], totalInCents=12000]

        // 当天无成交、订单列表为空
        System.out.println(service.buildReport(orders, date.plusDays(2), shanghai));
        // DailyReport[orderNos=[], totalInCents=0]
        System.out.println(service.buildReport(List.of(), date, shanghai));
        // DailyReport[orderNos=[], totalInCents=0]
    }
}
