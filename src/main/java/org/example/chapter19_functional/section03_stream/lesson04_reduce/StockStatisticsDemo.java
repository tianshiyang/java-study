package org.example.chapter19_functional.section03_stream.lesson04_reduce;

import org.example.chapter19_functional.section01_basic.Product;

import java.util.Comparator;
import java.util.List;

public class StockStatisticsDemo {
    static void main() {
        List<Product> products = List.of(
                new Product(101L, "键盘", 120, 10),
                new Product(102L, "鼠标", 60, 0),
                new Product(103L, "耳机", 200, 5),
                new Product(104L, "手机壳", 30, 20)
        );

        // 有货商品种类数，每条商品记录一次
        long inStockCount = products.stream().filter(product -> product.stock() > 0).count();
        System.out.println(inStockCount);

        // 库存总价值，每条商品记录先算单价 × 库存，再求和
        long totalValue = products.stream().mapToLong(product -> (long) product.stock() * product.price()).sum();
        System.out.println(totalValue);

        // 只有有货商品参与比较，全部缺货时显示“暂无有货商品”
        String highestPrice = products.stream()
                .filter(product -> product.stock() > 0)
                .mapToInt(Product::price)
                .max()
                .stream()
                .mapToObj(price -> "￥" + price)
                .findFirst()
                .orElse("暂无有货商品");

        System.out.println(highestPrice);
    }
}
