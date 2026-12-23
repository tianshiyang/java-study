package org.example.chapter19_functional.section02_method_ref;


import org.example.chapter19_functional.section01_basic.Product;

import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.function.Supplier;

public class MethodReferenceDemo {
    static void main() {
        // Lambda写法
        Function<String, Integer> covert1 = str -> Integer.parseInt(str);

        // 方法引用写法
        Function<String, Integer> convert2 = Integer::parseInt;

        System.out.println(covert1.apply("123"));
        System.out.println(convert2.apply("123"));

        BinaryOperator<Integer> sum1 = (a, b) -> Integer.sum(a, b);
        BinaryOperator<Integer> sum2 = Integer::sum;
        System.out.println(sum2.apply(10, 20));

        // Lambda
        Function<Integer, String> formatter1 = price -> formatPrice(price);
        // 方法引用
        Function<Integer, String> formatter2 = MethodReferenceDemo::formatPrice;

        // Lambda
        Product product = new Product(101L, "键盘", 120, 10);
        MethodReferenceDemo demo = new MethodReferenceDemo();
        Function<Product, String> formatter3 = (p) -> demo.formatProduct(p);
        Function<Product, String> formatter = demo::formatProduct;

        Product keyboard = new Product(101L, "键盘", 120, 10);

        Product mouse = new Product(102L, "鼠标", 60, 20);

        Supplier<String> name = keyboard::name;
        System.out.println(name.get());

        Function<Product, String> getter2 = Product::name;
        getter2.apply(mouse);
    }

    static String formatPrice(Integer price) {
        return "$" + price;
    }
    public String formatProduct(Product product) {
        return product.name() + "，价格：" + product.price();
    }
}
