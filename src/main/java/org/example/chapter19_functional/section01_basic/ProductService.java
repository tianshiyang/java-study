package org.example.chapter19_functional.section01_basic;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.function.Function;
import java.util.function.Supplier;

public class ProductService {
    private final List<Product> products;

    public ProductService(List<Product> products) {
        this.products = products;
    }

    public List<Product> findProducts(Predicate<Product> predicate) {
        List<Product> result = new ArrayList<>();
        for (Product product : products) {
            if (predicate.test(product)) {
                result.add(product);
            }
        }
        return result;
    }

    public <R> List<R> convertProducts(Function<Product, R> function) {
        List<R> result = new ArrayList<>();
        for (Product product : products) {
            result.add(function.apply(product));

        }
        return result;
    }

    public void processProducts(Consumer<Product> consumer) {
        this.products.forEach(product -> consumer.accept(product));
    }

    public Product findByIdOrDefault(Long productId, Supplier<Product> supplier) {
        for (Product product : products) {
            if (product.id().equals(productId)) {
                return product;
            }
        }
        return supplier.get();
    }
}
