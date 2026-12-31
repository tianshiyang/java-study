package org.example.chapter09_io.lesson04_character_stream;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public class OrderTextDemo {
    private static final Path DATA_DIR =
        Path.of("src/main/java/org/example/chapter09_io/io_data");

    static void main() throws IOException {
        Path source = DATA_DIR.resolve("payment.txt");

        // 1. 将字节输入流转化为字符输入流
        try (Reader reader = new InputStreamReader(Files.newInputStream(source), StandardCharsets.UTF_8)) {
            int value;
            while ((value = reader.read()) != -1) {
                System.out.println((char)value);
            }
        }

        // 2. 使用char[] 批量读取
        try (Reader reader = Files.newBufferedReader(source, StandardCharsets.UTF_8)) {
            char[] buffer = new char[4];

            int count;

            while ((count = reader.read(buffer)) != -1) {
                String text = new String(buffer, 0, count);
                System.out.println(text);
            }
        }

        // 04 定义订单备注文件
        Path target = DATA_DIR.resolve("order-notes.txt");

        // 5. 创建带缓冲区的字符输出流
        try (BufferedWriter writer = Files.newBufferedWriter(target, StandardCharsets.UTF_8)) {
            writer.write("A002 订单已支付");

            writer.newLine();
            writer.newLine();

            // 09 写入第二条订单
            writer.write("A003 请开电子发票");
        }

        // 10 创建带缓冲区的字符输入流
        try (BufferedReader reader = Files.newBufferedReader(target, StandardCharsets.UTF_8)) {
            String line;

            while ((line = reader.readLine()) != null) {
                System.out.println("[" + line + "]");
            }
        }
    }
}
