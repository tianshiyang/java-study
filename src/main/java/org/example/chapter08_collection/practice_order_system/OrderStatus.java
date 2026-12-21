package org.example.chapter08_collection.practice_order_system;

public enum OrderStatus {
    PENDING,    // 待支付
    PAID,       // 已支付，待发货
    SHIPPED,    // 已发货
    COMPLETED,  // 已完成
    CANCELLED   // 已取消
}
