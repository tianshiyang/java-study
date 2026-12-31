package org.example.chapter09_io.lesson05_classpath;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

public class TemplateDemo {
    static void main() throws IOException {
        System.out.println(TemplateDemo.class.getResource("/template.txt"));

        // 2. 获取资源输入流
        try (InputStream in = TemplateDemo.class.getResourceAsStream("/template.txt")) {
            // 3. 判断资源是否存在
            if (in == null) {
                throw new IOException("找不到日报模版");
            }
            String template = new String(in.readAllBytes(), StandardCharsets.UTF_8);
            System.out.println(template);
        }
    }
}
