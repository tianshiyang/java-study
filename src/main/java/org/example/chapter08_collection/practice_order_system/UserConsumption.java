package org.example.chapter08_collection.practice_order_system;

public record UserConsumption(
        Long userId,      // 用户ID
        String userName,  // 用户名称
        int orderCount,   // 有效消费订单数量
        int totalAmount   // 实际消费总金额
) {
}
