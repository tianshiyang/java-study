package org.example.chapter09_io.lesson08_practice;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.List;

public record OrderReport(
    LocalDate date,        // 门店当地日期
    ZoneId zone,           // 门店时区
    List<String> orderNos, // 按导入顺序排列的订单号
    long totalInCents      // 实付总额（分）
) {
}
