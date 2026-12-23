package org.example.chapter19_functional.section01_basic;

import java.util.List;

public class ProductDemo {

    static void main() {

        List<Product> products = List.of(
                new Product(101L, "键盘", 120, 10),
                new Product(102L, "鼠标", 60, 0),
                new Product(103L, "耳机", 200, 5),
                new Product(104L, "手机壳", 30, 20),
                new Product(105L, "显示器", 1800, 0)
        );

        ProductService service = new ProductService(products);

        // ==================== 需求01 ====================

        System.out.println(
                service.findProducts(product -> product.price() > 100)
        );
        // 键盘、耳机、显示器

        System.out.println(
                service.findProducts(product -> product.stock() == 0)
        );
        // 鼠标、显示器

        System.out.println(
                service.findProducts(
                        product -> product.price() > 100 && product.stock() > 0
                )
        );
        // 键盘、耳机

        // ==================== 需求02 ====================

        List<String> names =
                service.convertProducts(product -> product.name());

        List<Integer> prices =
                service.convertProducts(product -> product.price());

        List<Long> ids =
                service.convertProducts(product -> product.id());

        System.out.println(names);
        // [键盘, 鼠标, 耳机, 手机壳, 显示器]

        System.out.println(prices);
        // [120, 60, 200, 30, 1800]

        System.out.println(ids);
        // [101, 102, 103, 104, 105]

        // ==================== 需求03 ====================

        service.processProducts(product -> {
            if (product.stock() == 0) {
                System.out.println(product.name() + "库存不足");
            }
        });

        // 鼠标库存不足
        // 显示器库存不足

        // ==================== 需求04 ====================

        Product p1 = service.findByIdOrDefault(101L, () -> {
            System.out.println("创建默认商品");
            return new Product(0L, "默认商品", 0, 0);
        });

        System.out.println(p1);
        // 返回键盘，不应打印“创建默认商品”

        Product p2 = service.findByIdOrDefault(999L, () -> {
            System.out.println("创建默认商品");
            return new Product(0L, "默认商品", 0, 0);
        });
        //
        System.out.println(p2);
        // 打印“创建默认商品”，返回默认商品
    }
}
