package org.example.chapter08_collection.practice_order_system;

public record Product(
        Long id,       // 商品ID
        String name,   // 商品名称
        int price      // 商品单价
) {
}