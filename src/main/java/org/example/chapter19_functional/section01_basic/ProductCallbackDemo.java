package org.example.chapter19_functional.section01_basic;

import java.util.List;

public class ProductCallbackDemo {

    static void main() {

        List<Product> products = List.of(
                new Product(102L, "鼠标", 60, 0),
                new Product(101L, "键盘", 120, 10),
                new Product(103L, "耳机", 200, 5),
                new Product(104L, "手机壳", 30, 20),
                new Product(105L, "显示器", 1800, 0)
        );

        ProductCallbackPractice practice = new ProductCallbackPractice();

        // ==================== 需求01：统计符合条件的商品数量 ====================

        System.out.println(
                practice.countMatching(products, product -> product.price() > 100)
        );
        // 3

        System.out.println(
                practice.countMatching(products, product -> product.stock() > 10)
        );
        // 1

        System.out.println(
                practice.countMatching(List.of(), product -> true)
        );
        // 0

        // ==================== 需求02：缺货商品通知 ====================

        // number 是通知序号，从 1 开始，只统计缺货商品
        int count = practice.notifyOutOfStock(products, (product, number) -> {
            System.out.println(number + ". " + product.name() + "缺货");
        });
        // 1. 鼠标缺货
        // 2. 显示器缺货

        System.out.println(count);
        // 2
        //
        // // ==================== 需求03：生成商品标签 ====================
        //
        // // index 是商品在原列表中的下标，从 0 开始
        // List<String> labels = practice.buildLabels(products, (product, index) ->
        //         index + ": " + product.name() + " ¥" + product.price()
        // );
        //
        // System.out.println(labels);
        // // [0: 鼠标 ¥60, 1: 键盘 ¥120, 2: 耳机 ¥200, 3: 手机壳 ¥30, 4: 显示器 ¥1800]
        //
        // labels.clear();
        // System.out.println(products.size());
        // // 5
        //
        // // ==================== 需求04：获取首个有库存的商品名称 ====================
        //
        // String name = practice.firstAvailableName(products, () -> {
        //     System.out.println("生成缺货提示");
        //     return "暂时缺货";
        // });
        //
        // System.out.println(name);
        // // 键盘，不应打印“生成缺货提示”
        //
        // List<Product> soldOut = List.of(products.getFirst(), products.getLast());
        // String soldOutName = practice.firstAvailableName(soldOut, () -> {
        //     System.out.println("生成缺货提示");
        //     return "全部售罄";
        // });
        //
        // System.out.println(soldOutName);
        // // 生成缺货提示（只打印一次）
        // // 全部售罄
        //
        // System.out.println(
        //         practice.firstAvailableName(List.of(), () -> "暂无商品")
        // );
        // // 暂无商品
        //
        // // ==================== 需求05：汇总指定商品的数值 ====================
        //
        // // 只对符合条件的商品执行转换，将转换得到的整数相加。没有匹配项时返回 0。
        // int stock = practice.sumMatching(
        //         products,
        //         product -> product.price() > 100,
        //         product -> product.stock()
        // );
        // System.out.println(stock);
        // // 15（键盘 10 + 耳机 5 + 显示器 0）
        //
        // int inventoryValue = practice.sumMatching(
        //         products,
        //         product -> product.stock() > 0,
        //         product -> product.price() * product.stock()
        // );
        // System.out.println(inventoryValue);
        // // 2800（键盘 1200 + 耳机 1000 + 手机壳 600）
        //
        // System.out.println(practice.sumMatching(
        //         products,
        //         product -> product.price() > 2000,
        //         product -> product.price()
        // ));
        // // 0
    }
}
