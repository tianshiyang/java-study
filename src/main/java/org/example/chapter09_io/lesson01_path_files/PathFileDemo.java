package org.example.chapter09_io.lesson01_path_files;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class PathFileDemo {
    static void main() throws IOException {
        /*
         * 实验 01：创建路径对象
         * */
        // 1. 创建目录路径
        Path dir = Path.of("target", "io-demo", "reports");

        // 2. 拼接文件路径
        Path report = dir.resolve("orders-2026-04-01.txt");

        System.out.println(dir);
        System.out.println(report);

        // 3. 判断文件是否存在
        System.out.println(Files.exists(report));

        // 4. 获取当前工作目录
        Path currentDir = Path.of("").toAbsolutePath();
        System.out.println(currentDir);

        // 5. 将相对路径转化为绝对路径
        Path absolutePath = report.toAbsolutePath();
        System.out.println(absolutePath);

        // 6. 判断是否为绝对路径
        System.out.println(report.isAbsolute());
        System.out.println(absolutePath.isAbsolute());

        // 7. 获取文件名称
        System.out.println(report.getFileName());

        // 8. 获取父目录
        System.out.println(report.getParent());

        // 9. 创建多级目录
        Files.createDirectories(dir);

        // 10. 判断目录是否存在
        System.out.println(Files.exists(dir));
        System.out.println(Files.isDirectory(dir));

        // 11. 如果文件不存在则创建文件
        if (Files.notExists(report)) {
            Files.createFile(report);
        }

        // 12. 判断文件是否存在
        System.out.println(Files.exists(report));
        System.out.println(Files.isRegularFile(report));

        // 13. 获取文件大小，单位为字节
        System.out.println(Files.size(report));

        // 14 尝试再次创建已经存在的文件
        // Files.createFile(report);

        // 15 创建副本路径
        Path copy = dir.resolve("copy.txt");

        // 16. 复制文件
        Files.copy(report, copy);

        System.out.println(Files.exists(report));
        System.out.println(Files.exists(copy));

        // 17. 创建备份文件路径
        Path backup = dir.resolve("backup.txt");

        // 18. 将copy.txt 重命名为backup.txt
        Files.move(copy, backup);

        Files.delete(backup);
        System.out.println(Files.exists(copy));
        System.out.println(Files.exists(backup));

        // 19. 获取当前目录下的所有文件和子目录
        try (var paths = Files.list(dir)) {
            paths.sorted().forEach(path -> System.out.println(path.getFileName()));
        }

        System.out.println("==========");
        // 20. 查询目录下所有txt文件
        try (var paths = Files.list(dir)) {
            List<String> fileNames = paths.filter(Files::isRegularFile)
                .map(path -> path.getFileName().toString())
                .filter(name -> name.endsWith("txt"))
                .sorted()
                .toList();
            System.out.println(fileNames);
        }

        // 21 删除之前生成的备份文件
        boolean deleted = Files.deleteIfExists(backup);

        System.out.println(deleted);             // true，删除成功
        System.out.println(Files.exists(backup)); // false

        // 22 再次删除同一个文件
        boolean deletedAgain = Files.deleteIfExists(backup);

        System.out.println(deletedAgain); // false，文件已经不存在
    }

}
