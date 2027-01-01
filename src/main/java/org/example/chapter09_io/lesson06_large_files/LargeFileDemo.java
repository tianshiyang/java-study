package org.example.chapter09_io.lesson06_large_files;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.stream.Stream;

public class LargeFileDemo {
    private static final Path DATA_DIR =
        Path.of("src/main/java/org/example/chapter09_io/io_data");

    static void main() throws IOException {
        Path source = DATA_DIR.resolve("orders.csv");

        long count = 0;
        long total = 0;

        try (BufferedReader reader = Files.newBufferedReader(source, StandardCharsets.UTF_8)) {
            // 读取第一行表头
            String header = reader.readLine();

            // 从第二行开始读订单
            String line;
            while ((line = reader.readLine()) != null) {
                String[] fields = line.split(",", -1);
                long amount = Long.parseLong(fields[2]);
                total += amount;
                count++;
            }
        }
        System.out.println("订单数量：" + count); // 5
        System.out.println("支付金额：" + total); // 15000

        Path source2 = DATA_DIR.resolve("orders-large.csv");
        generateOrders(source2, 1_000_000);
        System.out.println("文件大小：" + Files.size(source2) / 1024 / 1024 + " MB");
        try (Stream<String> lines = Files.lines(source2)) {
            System.out.println(lines.skip(1).count());
        }
    }

    private static void generateOrders(Path path, int size) throws IOException {
        // 创建缓冲字符输出流
        try (BufferedWriter writer = Files.newBufferedWriter(path, StandardCharsets.UTF_8)) {
            // 写入表头
            writer.write("orderNo,paidAt,amountInCents");
            writer.newLine();
            // 循环生成订单
            for (int i = 1; i <= size; i++) {
                writer.write("A" + i + ",2026-04-01T04:00:00Z,3000");
                writer.newLine();
            }
        }
    }
}
