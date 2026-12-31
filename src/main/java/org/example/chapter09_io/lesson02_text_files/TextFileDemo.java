package org.example.chapter09_io.lesson02_text_files;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.List;

public class TextFileDemo {
    private static final Path DATA_DIR = Path.of("src/main/java/org/example/chapter09_io/io_data");

    static void main() throws IOException {
        // 1. 获取文件路径
        Path storeFile = DATA_DIR.resolve("store.txt");

        // 2. 读取文件中的全部内容
        String content = Files.readString(storeFile);
        System.out.println(content);

        // 3. 去除首尾空白字符串
        String storeName = content.strip();
        System.out.println(storeName);

        // 04 比较去除空白字符前后的长度
        System.out.println(content.length());   // 5，包含文件末尾的换行符
        System.out.println(storeName.length()); // 4

        /* 实验2写入文本文件 */
        Path reportFile = DATA_DIR.resolve("report.txt");

        // 6. 写入门店名称
        Files.writeString(reportFile, storeName);

        // 7. 重新读取文件，验证写入结果
        String result = Files.readString(reportFile);

        System.out.println(result);

        // 8. 第一次写入
        Files.writeString(reportFile, "上海门店，订单数量：3");
        System.out.println(Files.readString(reportFile));

        // 9. 第二次写入
        Files.writeString(reportFile, "上海门店，订单数量：5");

        System.out.println(Files.readString(reportFile));

        // 10. 获取当前操作系统的换行符
        String lineSeparator = System.lineSeparator();

        // 11. 写入报表标题
        Files.writeString(reportFile, "上海门店订单日报" + lineSeparator);

        // 12. 追加订单数量
        Files.writeString(reportFile, "成交订单：3笔" + lineSeparator, StandardOpenOption.APPEND);

        // 13. 追加订单金额
        Files.writeString(reportFile, "成交金额：90元" + lineSeparator, StandardOpenOption.APPEND);

        // 14. 读取完整报表
        System.out.println("======");
        System.out.println(Files.readString(reportFile));

        System.out.println("======");

        /* 实验 05：将文件读取为 List */
        // 16. 获取订单文件路径
        Path orderFile = DATA_DIR.resolve("orders.csv");

        // 17. 按行读取数据
        List<String> lines = Files.readAllLines(orderFile);

        System.out.println(lines.size());
        System.out.println(lines.getFirst());
        System.out.println(lines.get(1));

        // 18. 遍历每一行
        System.out.println("=====");
        lines.forEach(System.out::println);

        // 19. 跳过表头，提取订单编号
        List<String> orderNos = lines.stream().skip(1).map(line -> line.split(",")[0]).toList();
        System.out.println(orderNos);

        /* 实验 06：将 List 写入文件 */
        // 20 定义订单编号导出文件
        Path exportFile = DATA_DIR.resolve("order-nos.txt");

        // 21 将集合中的每个元素按行写入文件
        Files.write(exportFile, orderNos);

        // 22 读取文件内容
        System.out.println(Files.readString(exportFile));

        // 23 定义中文字符串
        String text = "上海门店";

// 24 获取字符串长度
        System.out.println(text.length()); // 4

// 25 将字符串转换为UTF-8字节数组
        byte[] bytes = text.getBytes(StandardCharsets.UTF_8);

        System.out.println(bytes.length); // 12

// 26 写入文件
        Files.writeString(reportFile, text, StandardCharsets.UTF_8);

// 27 获取文件大小
        System.out.println(Files.size(reportFile)); // 12

        // 28 英文字符
        System.out.println("Java".length()); // 4
        System.out.println("Java".getBytes(StandardCharsets.UTF_8).length); // 4

// 29 中文字符
        System.out.println("你好".length()); // 2
        System.out.println("你好".getBytes(StandardCharsets.UTF_8).length); // 6

// 30 Emoji
        System.out.println("😀".length()); // 2
        System.out.println("😀".getBytes(StandardCharsets.UTF_8).length); // 4
    }
}
