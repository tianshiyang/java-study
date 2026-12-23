package org.example.chapter19_functional.section01_basic;

import java.util.List;
import java.util.function.*;

public class ProductCallbackPractice {
    public Long countMatching(List<Product> products, Predicate<Product> predicate) {
        return products.stream().filter(predicate::test).count();
    }

    public int notifyOutOfStock(List<Product> products, BiConsumer<Product, Integer> biConsumer) {
        int result = 0;
        for (int i = 0; i <= products.size() - 1; i ++) {
            if (products.get(i).stock() <= 0) {
                result += 1;
                biConsumer.accept(products.get(i), result);
            }
        }
        return result;
    }
}
