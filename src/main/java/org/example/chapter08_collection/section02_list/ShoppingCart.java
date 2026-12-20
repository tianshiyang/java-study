package org.example.chapter08_collection.section02_list;

import java.util.ArrayList;
import java.util.List;

public class ShoppingCart {
    private final List<Integer> productIds = new ArrayList<>();

    public void add(int productId) {
        productIds.add(productId);
    }

    public void addAll(List<Integer> productIds) {
        this.productIds.addAll(productIds);
    }

    public boolean remove(int productId) {
        return this.productIds.remove(Integer.valueOf(productId));
    }

    public boolean contains(int productId) {
        return this.productIds.contains(productId);
    }

    public int size() {
        return this.productIds.size();
    }

    public void removeInvalidProducts(List<Integer> invalidIds) {
        this.productIds.removeAll(invalidIds);
    }

    public List<Integer> getTopProducts(int count) {
        if (count < 0) {
            throw new IllegalArgumentException("获取商品的数量不能小于0");
        }

        int endIndex = Math.min(count, this.productIds.size());
        return new ArrayList<>(this.productIds.subList(0, endIndex));
    }

    public List<Integer> getProducts() {
        return new ArrayList<>(this.productIds);
    }
}
