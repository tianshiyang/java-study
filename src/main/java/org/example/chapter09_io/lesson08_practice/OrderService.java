package org.example.chapter09_io.lesson08_practice;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.List;

public class OrderService {
    private final String template; // 中文日报模板

    public OrderService(String template) {
        this.template = template;
    }

    // 01 逐行导入 UTF-8 支付明细，保留原顺序，输入流由调用方关闭
    public List<Order> importOrders(InputStream in) throws IOException {
        // TODO 跳过表头和空白行，将每条明细转成 Order。先跑通 01，再补 04 的校验。
        BufferedReader reader = new BufferedReader(new InputStreamReader(in, StandardCharsets.UTF_8));

        List<Order> orders = new ArrayList<>();

        reader.readLine();

        String line;

        while ((line = reader.readLine()) != null) {
            if (line.isBlank()) {
                continue;
            }
            String[] fields = line.split(",", -1);

            String orderNo = fields[0];
            Instant paidAt = Instant.parse(fields[1]);
            long amountInCents = Long.parseLong(fields[2]);

            Order order = new Order(orderNo, paidAt, amountInCents);
            orders.add(order);
        }
        return orders;
    }

    // 02 按门店当地日期汇总订单号和实付金额
    public OrderReport generateReport(List<Order> orders, LocalDate date, ZoneId zone) {
        // TODO 按支付时刻筛选，包含当天零点，排除次日零点。无成交时返回空订单号列表和 0 分。
        return null;
    }

    // 03 填充模板，向调用方提供的输出流写入 UTF-8 日报
    public void exportReport(OrderReport report, OutputStream out) throws IOException {
        // TODO 替换 template 中的四个占位符，保留换行。若使用 Writer，记得刷新，不要关闭 out。
    }
}
