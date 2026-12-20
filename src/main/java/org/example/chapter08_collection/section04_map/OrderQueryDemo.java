package org.example.chapter08_collection.section04_map;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class OrderQueryDemo {
    static void main() {
        // 模拟数据库返回的用户数据
        List<User> users = List.of(
                new User(1001L, "张三"),
                new User(1002L, "李四"),
                new User(1003L, "王五")
        );
        // 模拟数据库返回的订单数据
        List<Order> orders = List.of(
                new Order("A001", 1002L),
                new Order("A002", 1001L),
                new Order("A003", 1002L),
                new Order("A004", 9999L)
        );

        Map<Long, User> userMap = new HashMap<>();

        for (User user : users) {
            userMap.put(user.id(), user);
        }

        for (Order order : orders) {
            User user = userMap.get(order.userId());

            String userName = user == null ? "未知用户" : user.name();

            System.out.println(order.orderNo() + " - " + userName);
        }
    }
}

record User(Long id, String name) {
}

record Order(String orderNo, Long userId) {}
