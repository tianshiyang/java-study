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
        List<String> orderNos = new ArrayList<>();
        long total = 0;

        for (Order order : orders) {
            // 将支付时刻转化为门店当地日期
            LocalDate paidDate = order.paidAt().atZone(zone).toLocalDate();

            if (paidDate.equals(date)) {
                orderNos.add(order.orderNo());
                total += order.amountInCents();
            }
        }
        return new OrderReport(date, zone, orderNos, total);
    }

    // 03 填充模板，向调用方提供的输出流写入 UTF-8 日报
    public void exportReport(OrderReport report, OutputStream out) throws IOException {
        String text = template.replace("{store}", report.zone().getId())
            .replace("{date}", report.date().toString())
            .replace("{count}", String.valueOf(report.orderNos().size()))
            .replace("{amountInCents}", String.valueOf(report.totalInCents()));

        Writer writer = new OutputStreamWriter(out, StandardCharsets.UTF_8);
        writer.write(text);
        writer.flush();
    }
}
