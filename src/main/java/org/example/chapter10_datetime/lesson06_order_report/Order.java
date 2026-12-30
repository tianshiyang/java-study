package org.example.chapter10_datetime.lesson06_order_report;

import org.example.chapter08_collection.practice_order_system.OrderStatus;

import java.time.Instant;

public record Order(
    String orderNo,      // 订单编号
    OrderStatus status,  // 订单状态
    long amountInCents,  // 订单金额（分）
    Instant createdAt,   // 下单时刻
    Instant paidAt       // 支付时刻，未支付时为 null
) {
}
