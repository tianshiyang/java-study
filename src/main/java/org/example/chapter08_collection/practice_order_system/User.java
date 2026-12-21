package org.example.chapter08_collection.practice_order_system;

public record User(
        Long id,       // 用户ID
        String name,   // 用户姓名
        boolean vip    // 是否为VIP用户
) {
}
