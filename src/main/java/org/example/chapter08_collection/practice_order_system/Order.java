package org.example.chapter08_collection.practice_order_system;

import java.util.List;
import java.util.Objects;

public record Order(
        String orderNo,         // 订单编号
        Long userId,            // 用户ID
        OrderStatus status,     // 订单状态
        List<OrderItem> items   // 订单明细
) {
    @Override
    public boolean equals(Object obj) {
        if (getClass() != obj.getClass()) {
            return false;
        }
        return ((Order) obj).orderNo.equals(orderNo());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(orderNo);
    }
}
