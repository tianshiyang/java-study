package org.example.chapter08_collection.practice_order_system;

import java.util.*;

public class OrderService {
    private final Map<Long, User> users = new HashMap<>();
    private final Map<Long, Product> products = new HashMap<>();
    private final LinkedHashSet<Order> orders = new LinkedHashSet<>();
    private final Map<Integer, Integer> discountRules;

    public OrderService(List<User> users, List<Product> products, List<Order> orders, Map<Integer, Integer> discountRules) {
        for (User user : users) {
            this.users.put(user.id(), user);
        }
        for (Product product : products) {
            this.products.put(product.id(), product);
        }
        this.orders.addAll(orders);

        this.discountRules = discountRules;
    }

    public User getUserById(Long userId) {
        return this.users.get(userId);
    }

    public Product getProductById(Long productId) {
        return this.products.get(productId);
    }

    public LinkedHashSet<Order> getOrders() {
        return this.orders;
    }

    public int calculateOriginalAmount(Order order) {
        List<OrderItem> orderItems = order.items();
        int amount = 0;
        for (OrderItem item : orderItems) {
            Product product = getProductById(item.productId());
            amount += product.price() * item.quantity();
        }
        return amount;
    }
}
