package org.example.chapter10_datetime.lesson06_order_report;

import java.util.List;

public record DailyReport(
    List<String> orderNos, // 按输入顺序排列的订单号
    long totalInCents      // 实付总额（分）
) {
}
