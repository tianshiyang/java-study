package org.example.chapter09_io.lesson03_byte_stream;

import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public class ByteStreamDemo {
    private static final Path DATA_DIR =
        Path.of("src/main/java/org/example/chapter09_io/io_data");

    static void main() throws IOException {
        Path source = DATA_DIR.resolve("payment.txt");

        // 01 创建文件输入流
        InputStream input = Files.newInputStream(source);

        // 02 每次读取一个字节
        System.out.println(input.read());
        System.out.println(input.read());
        System.out.println(input.read());

        input.close();

        // 5. 重新创建输入流
        InputStream input2 = Files.newInputStream(source);
        int value;
        while ((value = input2.read()) != -1) {
            System.out.println(value + " ");
        }
        System.out.println();

        // 使用try-finally报成资源关闭
        try (InputStream input3 = Files.newInputStream(source)) {
            int data = input3.read();
            System.out.println(data);

        } finally {
            System.out.println("输入流已关闭");
        }

        // 使用byte批量读取中文文件
        try (InputStream in = Files.newInputStream(source)) {
            byte[] buffer = new byte[6];
            int count;
            while ((count = in.read(buffer)) != -1) {
                System.out.println("本次读取字节数：" + count);

                // 将本次实际读取的字节转化为字符串
                String text = new String(buffer, 0, count, StandardCharsets.UTF_8);
                System.out.println(text);
            }
        }

        // 定义输出文件
        Path outputFile = DATA_DIR.resolve("payment-output.txt");

        // 13. 创建输出流
        try (OutputStream out = Files.newOutputStream(outputFile)) {
            String text = "订单支付成功";

            byte[] data = text.getBytes(StandardCharsets.UTF_8);

            out.write(data);
        }
        System.out.println(Files.readString(outputFile));


        // 创建带缓冲区的流
        try (OutputStream out = new BufferedOutputStream(Files.newOutputStream(outputFile))) {
            // 写入缓冲区
            out.write("订单".getBytes(StandardCharsets.UTF_8));
            System.out.println(Files.size(outputFile));

            // 主动刷新缓存区
            out.flush();

            System.out.println(Files.size(outputFile));
            // 20 刷新后仍然可以继续写入
            out.write("已支付".getBytes(StandardCharsets.UTF_8));

            System.out.println(Files.size(outputFile)); // 6
        }
        // 21 自动关闭 BufferedOutputStream 时，会刷新剩余数据
        System.out.println(Files.size(outputFile));       // 15
        System.out.println(Files.readString(outputFile)); // 订单已支付


        /* 手动复制实验 */
        Path target = DATA_DIR.resolve("payment-copy.txt");

        try (InputStream in = Files.newInputStream(source); OutputStream out = Files.newOutputStream(target)) {
            byte[] buffer = new byte[6];
            int count;

            while ((count = in.read(buffer)) != -1) {
                out.write(buffer, 0, count);
            }
            System.out.println(Files.readString(target));     // 订单已支付
            System.out.println(Files.size(target));           // 15
            System.out.println(Files.mismatch(source, target)); // -1，内容一致
        }
    }
}
