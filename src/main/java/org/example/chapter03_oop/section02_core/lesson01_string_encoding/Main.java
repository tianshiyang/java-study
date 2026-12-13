package org.example.chapter03_oop.section02_core.lesson01_string_encoding;
public class Main {
    static void main() {
        String s = "hello";

        // 字符串比较
        System.out.println(s.equals("hello"));
        System.out.println(s.equals("HELLO".toLowerCase()));
        System.out.println(s.equalsIgnoreCase("HellO")); // 忽略大小写

        // 是否包含子串
        System.out.println(s.contains("ll"));
        System.out.println(s.indexOf("l"));
        System.out.println(s.lastIndexOf("l"));
        System.out.println(s.startsWith("he"));
        System.out.println(s.endsWith("llo"));

        // 提取子串
        System.out.println(s.substring(2));
        System.out.println(s.substring(2, 4));

        // 去掉首位空白字符
        String s1 = " hhh ";
        System.out.println(s1.trim());
        System.out.println("".isEmpty()); // 是否空串
        System.out.println(" ".isEmpty());
        System.out.println("".isBlank()); // 是否只包含空白字符
        System.out.println(" ".isBlank());

        // 替换字符串
        System.out.println(s.replace("l", "w"));

        // 分割字符串
        String s2 = "A,B,C,D";
        System.out.println(s.split("\\,"));

        // 拼接字符串
        String[] arr = {"A", "B", "C"};
        System.out.println(String.join("**", arr));

        // 格式化字符串
        String s3 = "Hi %s, your score is %.2f!";
        System.out.println(s3.formatted("Alice", 80.2222));

        // 类型转化
        System.out.println(String.valueOf(123));
        System.out.println(String.valueOf(45.67));
        System.out.println(String.valueOf(true));
        System.out.println(String.valueOf(new Object()));

        System.out.println(Integer.parseInt("123"));
        System.out.println(Integer.parseInt("a",16));

        System.out.println(Boolean.parseBoolean("true"));
        System.out.println(Boolean.parseBoolean("FALSE"));

        // 转化为char
        char[] cs = "Hello".toCharArray();
        String s5 = new String(cs);
        System.out.println(cs);
        cs[0] = 'X';
        System.out.println(s5);

    }
}
