package org.example.chapter08_collection.practice_order_system;

import java.util.*;

public class OrderService {
    private static final Set<OrderStatus> VALID_STATUSES = EnumSet.of(
            OrderStatus.PAID, OrderStatus.SHIPPED, OrderStatus.COMPLETED
    );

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

    // 判断订单是否参与销量、消费和购买用户统计
    private boolean isValidOrder(Order order) {
        return VALID_STATUSES.contains(order.status());
    }

    // 按商品录入顺序统计有效订单的销量
    public Map<String, Integer> countProductSales() {
        Map<String, Integer> result = new LinkedHashMap<>();
        for (Product product : products.values()) {
            result.put(product.name(), 0);
        }
        for (Order order : orders) {
            if (!isValidOrder(order)) {
                continue;
            }
            for (OrderItem item : order.items()) {
                Product product = getProductById(item.productId());
                result.merge(product.name(), item.quantity(), Integer::sum);
            }
        }
        return result;
    }

    // 按实付总额降序、有效订单数降序、用户 ID 升序取前 rank 名
    public List<UserConsumption> getConsumptionRanking(int rank) {
        if (rank < 0) {
            throw new IllegalArgumentException("排行榜人数不能小于 0");
        }
        if (rank == 0) {
            return new ArrayList<>();
        }

        Map<Long, List<Order>> userGroup = groupOrdersByUser();
        TreeSet<UserConsumption> userConsumptions = new TreeSet<>(
                Comparator.comparingInt(UserConsumption::totalAmount)
                        .thenComparingInt(UserConsumption::orderCount)
                        .reversed()
                        .thenComparing(UserConsumption::userId));
        for (Map.Entry<Long, List<Order>> entry : userGroup.entrySet()) {
            int totalAmount = 0;
            int orderCount = 0;

            for (Order order : entry.getValue()) {
                if (isValidOrder(order)) {
                    totalAmount += calculatePaidAmount(order);
                    orderCount++;
                }
            }
            if (orderCount == 0) {
                continue;
            }

            User user = getUserById(entry.getKey());
            userConsumptions.add(new UserConsumption(user.id(), user.name(), orderCount, totalAmount));
        }

        // TreeSet 已按排名排序，取满指定人数就停止遍历
        List<UserConsumption> result = new ArrayList<>();
        for (UserConsumption consumption : userConsumptions) {
            result.add(consumption);
            if (result.size() == rank) {
                break;
            }
        }
        return result;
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

    // 按首次有效购买的顺序返回指定商品的用户
    public List<User> getProductBuyers(Long productId) {
        Map<Long, User> buyers = new LinkedHashMap<>();
        for (Order order : orders) {
            if (!isValidOrder(order)) {
                continue;
            }
            for (OrderItem item : order.items()) {
                if (productId.equals(item.productId())) {
                    buyers.putIfAbsent(order.userId(), getUserById(order.userId()));
                    break; // 当前订单的其他明细属于同一位用户
                }
            }
        }
        return new ArrayList<>(buyers.values());
    }
}
