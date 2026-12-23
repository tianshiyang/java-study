package org.example.chapter19_functional.section02_method_ref;

import org.example.chapter19_functional.section01_basic.Product;

import java.util.ArrayList;
import java.util.List;
import java.util.function.BiFunction;
import java.util.function.BiPredicate;
import java.util.function.BinaryOperator;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;

public class MethodReferencePractice {

    // 使用 Java 25 的实例 main，方便第 15 题直接使用 this
    void main() {
        Product keyboard = new Product(101L, "键盘", 120, 10);
        Product mouse = new Product(102L, "鼠标", 60, 0);

        // 先运行一次。每题只改等号右边的表达式，再运行并对照注释检查输出。
        // ==================== 第一组：把 Lambda 改成方法引用 ====================

        // 第 1 题：获取字符串长度
        Function<String, Integer> f1 = String::length;
        System.out.println(f1.apply("Java")); // 4

        // 第 2 题：将字符串转换成整数
        Function<String, Integer> f2 = Integer::parseInt;
        System.out.println(f2.apply("120")); // 120

        // 第 3 题：打印消息
        Consumer<String> f3 = System.out::println;
        f3.accept("订单已发货"); // 订单已发货

        // 第 4 题：每次创建一个独立的商品列表
        Supplier<List<Product>> f4 = ArrayList::new;
        List<Product> first = f4.get();
        first.add(keyboard);
        System.out.println(f4.get().size()); // 0

        // 第 5 题：获取传入商品的名称
        Function<Product, String> f5 = Product::name;
        System.out.println(f5.apply(keyboard)); // 键盘
        System.out.println(f5.apply(mouse)); // 鼠标

        // 第 6 题：计算两个整数的和
        BinaryOperator<Integer> f6 = Integer::sum;
        System.out.println(f6.apply(10, 20)); // 30

        // 第 7 题：判断订单号是否以指定前缀开头
        BiPredicate<String, String> f7 = String::startsWith;
        System.out.println(f7.test("A001", "A")); // true
        System.out.println(f7.test("A001", "B")); // false

        // ==================== 第二组：把方法引用还原成 Lambda ====================

        // 第 8 题：获取键盘的名称，和第 5 题对比回调需要几个参数
        Supplier<String> f8 = () -> new Product(101L, "键盘", 12, 2).name();
        System.out.println(f8.get()); // 键盘

        // 第 9 题：将字符串转换成大写
        Function<String, String> f9 = (str) -> str.toUpperCase();
        System.out.println(f9.apply("java")); // JAVA

        // 第 10 题：获取商品价格
        Function<Product, Integer> f10 = (product) -> product.price();
        System.out.println(f10.apply(mouse)); // 60

        // 第 11 题：从指定下标开始截取字符串
        BiFunction<String, Integer, String> f11 = (str, number) -> str.substring(number);
        System.out.println(f11.apply("SKU-101", 4)); // 101

        // ==================== 第三组：判断能否直接改成方法引用 ====================
        // 只使用已有方法。能改的直接改，其他题在旁边写下原因。

        // 第 12 题：计算库存总价值
        Function<Product, Integer> f12 = product -> product.price() * product.stock();
        System.out.println(f12.apply(keyboard)); // 1200

        // 第 13 题：获取商品名称
        Function<Product, String> f13 = product -> product.name();
        System.out.println(f13.apply(mouse)); // 鼠标

        // 第 14 题：给商品名称添加前缀
        Function<Product, String> f14 = product -> "商品名称：" + product.name();
        System.out.println(f14.apply(keyboard)); // 商品名称：键盘

        // 第 15 题：调用当前对象的方法计算实付金额
        Function<Product, Integer> f15 = product -> this.calculatePaidAmount(product);
        System.out.println(f15.apply(keyboard)); // 110
    }

    // 按练习规则计算单件商品的实付金额，满 100 减 10
    private int calculatePaidAmount(Product product) {
        return product.price() >= 100 ? product.price() - 10 : product.price();
    }
}
