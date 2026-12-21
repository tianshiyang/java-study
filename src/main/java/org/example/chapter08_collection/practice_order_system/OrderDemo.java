package org.example.chapter08_collection.practice_order_system;

import java.util.LinkedList;
import java.util.List;
import java.util.ArrayList;
import java.util.Map;

public class OrderDemo {

    static void main() {

        // ==================== 用户基础数据 ====================

        List<User> users = List.of(
                new User(1001L, "张三", false),
                new User(1002L, "李四", true),
                new User(1003L, "王五", false),
                new User(1004L, "赵六", true)
        );

        // ==================== 商品基础数据 ====================

        List<Product> products = List.of(
                new Product(101L, "键盘", 120),
                new Product(102L, "鼠标", 60),
                new Product(103L, "耳机", 100),
                new Product(104L, "手机壳", 30)
        );

        // ==================== 满减优惠规则 ====================

        Map<Integer, Integer> discountRules = Map.of(
                0, 0,
                100, 10,
                300, 40,
                500, 80,
                1000, 200
        );

        // ==================== 订单数据 ====================

        List<Order> orders = List.of(

                // 王五：耳机 × 3，原价300，实付260
                new Order(
                        "A001",
                        1003L,
                        OrderStatus.PAID,
                        List.of(
                                new OrderItem(103L, 3)
                        )
                ),

                // 李四：耳机 × 1，原价100，实付90
                new Order(
                        "A002",
                        1002L,
                        OrderStatus.PAID,
                        List.of(
                                new OrderItem(103L, 1)
                        )
                ),

                // 张三：键盘 × 1、鼠标 × 1，原价180，实付170
                new Order(
                        "A003",
                        1001L,
                        OrderStatus.COMPLETED,
                        List.of(
                                new OrderItem(101L, 1),
                                new OrderItem(102L, 1)
                        )
                ),

                // 张三：耳机 × 1，原价100，实付90
                new Order(
                        "A004",
                        1001L,
                        OrderStatus.SHIPPED,
                        List.of(
                                new OrderItem(103L, 1)
                        )
                ),

                // 李四：键盘 × 3，原价360，实付320
                new Order(
                        "A005",
                        1002L,
                        OrderStatus.PAID,
                        List.of(
                                new OrderItem(101L, 3)
                        )
                ),

                // 王五：待支付订单，不参与消费统计
                new Order(
                        "A006",
                        1003L,
                        OrderStatus.PENDING,
                        List.of(
                                new OrderItem(104L, 2)
                        )
                ),

                // 赵六：已取消订单，不参与消费统计
                new Order(
                        "A007",
                        1004L,
                        OrderStatus.CANCELLED,
                        List.of(
                                new OrderItem(101L, 10)
                        )
                ),

                // 重复订单，故意修改商品数量，验证是否保留第一条
                new Order(
                        "A001",
                        1003L,
                        OrderStatus.PAID,
                        List.of(
                                new OrderItem(103L, 100)
                        )
                )
        );

        // ==================== 初始化业务服务 ====================

        OrderService service = new OrderService(
                users,
                products,
                orders,
                discountRules
        );

        // ==================== 需求01：基础查询与去重 ====================

        // System.out.println("===== 基础查询 =====");
        //
        // System.out.println(service.getUserById(1001L));
        // // User[id=1001, name=张三, vip=false]
        //
        // System.out.println(service.getProductById(101L));
        // // Product[id=101, name=键盘, price=120]
        //
        // System.out.println(service.getUserById(9999L)); // null
        //
        // System.out.println(service.getProductById(999L)); // null
        //
        // System.out.println(service.getOrders().size()); // 7
        // System.out.println(service.getOrders()); // 7
        //
        // System.out.println(service.getOrders().getFirst().items());
        // // [OrderItem[productId=103, quantity=3]]

        // ==================== 需求02：订单原始金额 ====================

        // System.out.println("===== 原始金额 =====");
        //
        // System.out.println(
        //         service.calculateOriginalAmount(orders.get(0))
        // ); // 300
        //
        // System.out.println(
        //         service.calculateOriginalAmount(orders.get(2))
        // ); // 180

        // // ==================== 需求03：满减优惠 ====================
        //
        // System.out.println("===== 满减优惠 =====");
        //
        // System.out.println(service.calculateDiscount(0)); // 0
        // System.out.println(service.calculateDiscount(99)); // 0
        // System.out.println(service.calculateDiscount(100)); // 10
        // System.out.println(service.calculateDiscount(180)); // 10
        // System.out.println(service.calculateDiscount(300)); // 40
        // System.out.println(service.calculateDiscount(500)); // 80
        // System.out.println(service.calculateDiscount(1200)); // 200
        //
        // System.out.println(
        //         service.calculatePaidAmount(orders.get(0))
        // ); // 260
        // //
        // System.out.println(
        //         service.calculatePaidAmount(orders.get(4))
        // ); // 320

        // service.calculateDiscount(-1);
        // 预期抛出 IllegalArgumentException
        //
        // // ==================== 需求04：订单分组 ====================
        //
        // System.out.println("===== 用户订单分组 =====");
        //
        // Map<Long, List<Order>> groups = service.groupOrdersByUser();
        //
        // System.out.println(groups.get(1001L).size()); // 2
        // System.out.println(groups.get(1002L).size()); // 2
        // System.out.println(groups.get(1003L).size()); // 2
        // System.out.println(groups.get(1004L).size()); // 1
        //
        // System.out.println(groups.get(1001L).getFirst().orderNo());
        // // A003
        //
        // // ==================== 需求05：订单状态统计 ====================
        //
        // System.out.println("===== 订单状态统计 =====");
        //
        // System.out.println(service.countOrdersByStatus());
        //
        // // {PENDING=1, PAID=3, SHIPPED=1, COMPLETED=1, CANCELLED=1}
        //
        // // ==================== 需求06：商品销量 ====================
        //
        // System.out.println("===== 商品销量 =====");
        //
        // System.out.println(service.countProductSales());
        //
        // // {键盘=4, 鼠标=1, 耳机=5, 手机壳=0}
        //
        // // ==================== 需求07：消费排行榜 ====================
        //
        // System.out.println("===== 消费排行榜 =====");
        //
        // List<UserConsumption> ranking =
        //         service.getConsumptionRanking(10);
        //
        // for (UserConsumption item : ranking) {
        //     System.out.println(item);
        // }
        //
        // // UserConsumption[userId=1002, userName=李四, orderCount=2, totalAmount=410]
        // // UserConsumption[userId=1001, userName=张三, orderCount=2, totalAmount=260]
        // // UserConsumption[userId=1003, userName=王五, orderCount=1, totalAmount=260]
        //
        // System.out.println(service.getConsumptionRanking(2).size()); // 2
        //
        // System.out.println(service.getConsumptionRanking(0)); // []
        //
        // // service.getConsumptionRanking(-1);
        // // 预期抛出 IllegalArgumentException
        //
        // // ==================== 需求08：订单发货优先级 ====================
        //
        // System.out.println("===== 待发货订单 =====");
        //
        // List<Order> shippingOrders = service.getShippingOrders();
        //
        // for (Order order : shippingOrders) {
        //     System.out.println(order.orderNo());
        // }
        //
        // // A005
        // // A002
        // // A001
        //
        // // ==================== 需求09：商品购买用户 ====================
        //
        // System.out.println("===== 耳机购买用户 =====");
        //
        // List<User> buyers = service.getProductBuyers(103L);
        //
        // for (User user : buyers) {
        //     System.out.println(user.name());
        // }
        //
        // // 王五
        // // 李四
        // // 张三
        //
        // System.out.println(service.getProductBuyers(104L)); // []
        //
        // System.out.println(service.getProductBuyers(999L)); // []
        //
        // // ==================== 集合安全性验证 ====================
        //
        // System.out.println("===== 集合安全性 =====");
        //
        // List<Order> orderCopy = service.getOrders();
        //
        // orderCopy.clear();
        //
        // System.out.println(service.getOrders().size()); // 7
        //
        // groups.get(1001L).clear();
        //
        // System.out.println(
        //         service.groupOrdersByUser().get(1001L).size()
        // ); // 2
        //
        // ranking.clear();
        //
        // System.out.println(
        //         service.getConsumptionRanking(10).size()
        // ); // 3
        //
        // // ==================== 空订单验证 ====================
        //
        // System.out.println("===== 空订单场景 =====");
        //
        // OrderService emptyService = new OrderService(
        //         users,
        //         products,
        //         new ArrayList<>(),
        //         discountRules
        // );
        //
        // System.out.println(emptyService.getOrders()); // []
        //
        // System.out.println(emptyService.getConsumptionRanking(10)); // []
        //
        // System.out.println(emptyService.getShippingOrders()); // []
        //
        // System.out.println(emptyService.countProductSales());
        // // {键盘=0, 鼠标=0, 耳机=0, 手机壳=0}
        //
        // System.out.println(emptyService.countOrdersByStatus());
        // // {PENDING=0, PAID=0, SHIPPED=0, COMPLETED=0, CANCELLED=0}
    }
}
