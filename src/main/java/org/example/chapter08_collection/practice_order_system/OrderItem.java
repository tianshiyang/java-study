package org.example.chapter08_collection.practice_order_system;

public record OrderItem(
        Long productId, // 商品ID
        int quantity    // 购买数量
) {
}
