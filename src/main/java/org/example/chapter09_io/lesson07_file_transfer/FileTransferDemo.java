package org.example.chapter09_io.lesson07_file_transfer;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.Arrays;

public class FileTransferDemo {
    private static final Path DATA_DIR =
        Path.of("src/main/java/org/example/chapter09_io/io_data");

    static void main() throws IOException {
        Path local = DATA_DIR.resolve("payment.txt");
        Path saved = DATA_DIR.resolve("uploaded-payment.txt");

        // 1. 读取文件的全部字节
        byte[] data = Files.readAllBytes(local);
        System.out.println(data.length);

        // 2. 将字节数组转化成输入流
        try (InputStream request = new ByteArrayInputStream(data)) {
            byte[] bytes = request.readAllBytes();
            System.out.println(new String(bytes, StandardCharsets.UTF_8));
        }

        // 3. 模拟前端上传文件
        try (InputStream request = new ByteArrayInputStream(data)) {
            // 4. 调用上传方法
            long size = upload(request, saved);
            System.out.println("上传大小：" + size); // 15

            // 05 查看上传后的文件内容
            System.out.println(Files.readString(saved)); // 订单已支付

            // 06 再次尝试读取
            System.out.println(request.read()); // -1
        }

        // 7. 创建内存输出流
        ByteArrayOutputStream response = new ByteArrayOutputStream();

        // 8. 下载刚才上传的文件
        long downloadSize = download(saved, response);
        System.out.println("下载大小：" + downloadSize); // 15

        // 9. 获取内存中保存的字节数量
        System.out.println(response.size());

        // 10. 将内存中的字节转化成字符串
        System.out.println(response.toString(StandardCharsets.UTF_8));

        // 11. 获取内存中的字节数组
        byte[] downloadData = response.toByteArray();

        // 12. 对比上传前和下载后的文件内容
        System.out.println(Arrays.equals(data, downloadData));
    }

    // 保存上传的文件
    private static long upload(InputStream in, Path target) throws IOException {
        return Files.copy(in, target, StandardCopyOption.REPLACE_EXISTING);
    }

    // 下载指定文件
    private static long download(Path source, OutputStream out) throws IOException {

        try (InputStream in = Files.newInputStream(source)) {

            return in.transferTo(out);
        }
    }
}
