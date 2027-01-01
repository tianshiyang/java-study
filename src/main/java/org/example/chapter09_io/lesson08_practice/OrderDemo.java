package org.example.chapter09_io.lesson08_practice;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Arrays;
import java.util.List;

public class OrderDemo {
    private static final Path DATA_DIR = Path.of("src/main/java/org/example/chapter09_io/io_data");

    // 模拟财务上传支付明细、查询门店日报并下载中文报表
    static void main() throws IOException {
        String template = Files.readString(DATA_DIR.resolve("template.txt"));
        OrderService service = new OrderService(template);

        System.out.println("===== 01 导入订单 =====");
        List<Order> orders;
        try (InputStream request = Files.newInputStream(DATA_DIR.resolve("orders.csv"))) {
            orders = service.importOrders(request);
        }
        System.out.println(orders.size()); // 5
        System.out.println(orders.stream().map(Order::orderNo).toList()); // [A001, A002, A003, A004, A005]
        System.out.println(orders.stream().mapToLong(Order::amountInCents).sum()); // 15000

        System.out.println("===== 02 查询当地日报 =====");
        LocalDate date = LocalDate.of(2026, 4, 1);
        ZoneId shanghai = ZoneId.of("Asia/Shanghai");
        ZoneId newYork = ZoneId.of("America/New_York");
        OrderReport report = service.generateReport(orders, date, shanghai);
        System.out.println(report); // 上海 4 月 1 日，[A002, A003, A004]，9000 分
        System.out.println(service.generateReport(orders, date, newYork)); // 纽约同日，[A003, A004, A005]，12000 分
        System.out.println(service.generateReport(orders, date.plusDays(1), shanghai)); // [A005]，5000 分
        System.out.println(service.generateReport(orders, date.plusDays(2), shanghai)); // []，0 分

        System.out.println("===== 03 下载上海日报 =====");
        ByteArrayOutputStream response = new ByteArrayOutputStream();
        service.exportReport(report, response);
        System.out.println(response.toString(StandardCharsets.UTF_8));
        // Asia/Shanghai · 2026-04-01 支付日报
        // 成交笔数：3
        // 实付金额：9000 分

        ByteArrayOutputStream second = new ByteArrayOutputStream();
        service.exportReport(report, second);
        boolean sameReport = response.size() > 0 && Arrays.equals(response.toByteArray(), second.toByteArray());
        System.out.println(sameReport); // true，两次下载都有内容且字节一致

        System.out.println("===== 04 检查导入边界 =====");
        System.out.println(service.importOrders(new ByteArrayInputStream(new byte[0]))); // []，空文件
        byte[] header = "orderNo,paidAt,amountInCents\n".getBytes(StandardCharsets.UTF_8);
        System.out.println(service.importOrders(new ByteArrayInputStream(header))); // []，只有表头
        try (InputStream request = Files.newInputStream(DATA_DIR.resolve("orders-invalid.csv"))) {
            System.out.println(service.importOrders(request)); // 应抛出异常，不能返回部分订单
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage()); // 第 4 行金额无效，空行也计入行号
        }
    }
}
