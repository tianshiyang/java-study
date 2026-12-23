package org.example.chapter19_functional.section01_basic;

public record Product(
        Long id,       // 商品ID
        String name,   // 商品名称
        int price,     // 商品价格
        int stock      // 商品库存
) {
}
