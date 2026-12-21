package org.example.chapter08_collection.practice_order_system;

import java.util.*;

public class OrderService {
    private final Map<Long, User> users = new HashMap<>();
    private final Map<Long, Product> products = new HashMap<>();
    private final LinkedHashMap<String, Order> orders = new LinkedHashMap<>();
    private final Map<Integer, Integer> discountRules;

    public OrderService(List<User> users, List<Product> products, List<Order> orders, Map<Integer, Integer> discountRules) {
        for (User user : users) {
            this.users.put(user.id(), user);
        }
        for (Product product : products) {
            this.products.put(product.id(), product);
        }
        for (Order order : orders) {
            if (this.orders.get(order.orderNo()) == null) {
                this.orders.putLast(order.orderNo(), order);
            }
        }

        this.discountRules = discountRules;
    }

    public User getUserById(Long userId) {
        return this.users.get(userId);
    }

    public Product getProductById(Long productId) {
        return this.products.get(productId);
    }

    public LinkedHashSet<Order> getOrders() {
        return new LinkedHashSet<>(this.orders.values());
    }
}
