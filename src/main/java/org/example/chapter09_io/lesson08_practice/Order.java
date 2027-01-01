package org.example.chapter09_io.lesson08_practice;

import java.time.Instant;

public record Order(
    String orderNo,     // 订单编号
    Instant paidAt,     // 支付时刻
    long amountInCents  // 实付金额（分）
) {
}
