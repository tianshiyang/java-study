package org.example.chapter08_collection.section02_list;

import java.util.List;

public class ShoppingCartDemo {

    static void main() {

        ShoppingCart cart = new ShoppingCart();

        // 场景一：单个和批量添加商品
        cart.add(101);
        cart.add(102);
        cart.addAll(List.of(103, 104, 101, 105, 103));

        System.out.println(cart.getProducts());
        // [101, 102, 103, 104, 101, 105, 103]

        System.out.println(cart.size()); // 7

        // 场景二：根据商品ID删除
        System.out.println(cart.remove(101)); // true
        System.out.println(cart.remove(999)); // false

        System.out.println(cart.getProducts());
        // [102, 103, 104, 101, 105, 103]

        // 场景三：判断商品是否存在
        System.out.println(cart.contains(101)); // true
        System.out.println(cart.contains(999)); // false

        // 场景四：批量清理失效商品
        cart.removeInvalidProducts(List.of(103, 105));

        System.out.println(cart.getProducts());
        // [102, 104, 101]

        // 场景五：获取前N个商品
        System.out.println(cart.getTopProducts(2)); // [102, 104]
        System.out.println("===");
        System.out.println(cart.getTopProducts(100)); // [102, 104, 101]
        System.out.println(cart.getTopProducts(0)); // []

        // 场景六：验证内部数据的安全性
        List<Integer> products = cart.getProducts();

        products.clear();

        System.out.println(cart.size()); // 3

        List<Integer> topProducts = cart.getTopProducts(2);

        topProducts.clear();

        System.out.println(cart.getProducts()); // [102, 104, 101]

        // 场景七：非法参数
        // cart.getTopProducts(-1); // IllegalArgumentException
    }
}
