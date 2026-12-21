package org.example.chapter08_collection.practice_order_system;

import java.util.*;

public class OrderService {
    private final Map<Long, User> users = new HashMap<>();
    private final Map<Long, Product> products = new LinkedHashMap<>();
    private final LinkedHashSet<Order> orders = new LinkedHashSet<>();
    private final NavigableMap<Integer, Integer> discountRules;

    public OrderService(List<User> users, List<Product> products, List<Order> orders, Map<Integer, Integer> discountRules) {
        for (User user : users) {
            this.users.put(user.id(), user);
        }
        for (Product product : products) {
            this.products.put(product.id(), product);
        }
        this.orders.addAll(orders);

        this.discountRules = new TreeMap<>(discountRules);

    }

    public User getUserById(Long userId) {
        return this.users.get(userId);
    }

    public Product getProductById(Long productId) {
        return this.products.get(productId);
    }

    public List<Order> getOrders() {
        return new ArrayList<>(this.orders);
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

    public int calculateDiscount(int amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("参数错误");
        }
        Map.Entry<Integer, Integer> rule =
                discountRules.floorEntry(amount);
        return rule == null ? 0 : rule.getValue();
    }

    public int calculatePaidAmount(Order order) {
        int totalAmount = calculateOriginalAmount(order);
        return totalAmount - calculateDiscount(totalAmount);
    }

    public Map<Long, List<Order>> groupOrdersByUser() {
        Map<Long, List<Order>> result = new LinkedHashMap<>();
        for (Order order : orders) {
            result.computeIfAbsent(order.userId(), (key) -> new ArrayList<>()).add(order);
        }
        return result;
    }

    public Map<OrderStatus, Integer> countOrdersByStatus() {
        Map<OrderStatus, Integer> result = new EnumMap<>(OrderStatus.class);
        for (OrderStatus status : OrderStatus.values()) {
            result.put(status, 0);
        }

        for (Order order : orders) {
            result.merge(order.status(), 1, Integer::sum);
        }
        return result;
    }

    public Map<String, Integer> countProductSales() {
        Map<String, Integer> result = new LinkedHashMap<>();
        for (Product product : products.values()) {
            result.put(product.name(), 0);
        }
        for (Order order : orders) {
            if (List.of(OrderStatus.COMPLETED, OrderStatus.PAID, OrderStatus.SHIPPED).contains(order.status())) {
                for (OrderItem item : order.items()) {
                    Product product = getProductById(item.productId());
                    result.merge(product.name(), item.quantity(), Integer::sum);
                }
            }
        }
        return result;
    }

    public List<UserConsumption> getConsumptionRanking(int rank) {
        if (rank < 0) {
            throw new IllegalArgumentException("参数错误");
        }
        Map<Long, List<Order>> userGroup = groupOrdersByUser();
        TreeSet<UserConsumption> userConsumptions = new TreeSet<>(
                Comparator.comparingInt(UserConsumption::totalAmount)
                        .thenComparing(UserConsumption::orderCount)
                            .reversed()
                        .thenComparing(UserConsumption::userId));
        for (Map.Entry<Long, List<Order>> item : userGroup.entrySet()) {
            int totalAmount = 0;

            for (Order order : item.getValue()) {
                if (List.of(OrderStatus.COMPLETED, OrderStatus.PAID, OrderStatus.SHIPPED).contains(order.status())) {
                    totalAmount += calculatePaidAmount(order);
                }
            }
            UserConsumption userConsumption = new UserConsumption(item.getKey(), getUserById(item.getKey()).name(), item.getValue().size(), totalAmount);
            userConsumptions.add(userConsumption);

        }

        return new ArrayList<>(userConsumptions).subList(0, Math.min(userConsumptions.size() - 1, rank));
    }

    public List<Order> getShippingOrders() {
        PriorityQueue<Order> queueOrders = new PriorityQueue<>(Comparator.comparing(
                (Order order) -> getUserById(order.userId()).vip())
                .thenComparing(this::calculatePaidAmount)
                    .reversed()
                .thenComparing(Order::orderNo)
        );
        for (Order order : orders) {
            if (order.status().equals(OrderStatus.PAID)) {
                queueOrders.offer(order);
            }
        }

        List<Order> result = new ArrayList<>();

        while (!queueOrders.isEmpty()) {
            Order cur = queueOrders.poll();
            result.add(cur);
        }

        return result;
    }

    public List<User> getProductBuyers(Long productId) {
        Map<Long, List<User>> map = new HashMap<>();
        for (Order order : orders) {
            if (List.of(OrderStatus.COMPLETED, OrderStatus.PAID, OrderStatus.SHIPPED).contains(order.status())) {
                for (OrderItem orderItem : order.items()) {
                    map.computeIfAbsent(orderItem.productId(), (key) -> new ArrayList<User>()).add(getUserById(order.userId()));
                }
            }

        }
        return map.getOrDefault(productId, List.of());
    }
}
