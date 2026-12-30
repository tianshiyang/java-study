package org.example.chapter10_datetime.lesson03_date_input;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class DateTimeFormatterDemo {
    static void main() {
        // 01. 字符串转化为日期
        LocalDate date = LocalDate.parse("2026-05-31");

        // 2. 字符串转化为时间
        LocalTime time = LocalTime.parse("09:05:00");

        // 3. 字符串转化为时间和日期
        LocalDateTime dateTime = LocalDateTime.parse("2026-05-31T09:05:00");
        System.out.println(date);
        System.out.println(time);
        System.out.println(dateTime);

        /*
         * 实验 02：自定义格式解析
         * */
        // 5. 创建日期时间格式化器
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("uuuu-MM-dd HH:mm:ss");

        // 6. 按指定格式解析字符串
        String input = "2026-05-31 09:05:00";

        LocalDateTime createAt = LocalDateTime.parse(input, formatter);
        System.out.println(createAt);

        /*
         * 实验 03：日期时间对象转换为字符串
         * */
        // 7. 使用指定格式输出
        String text1 = createAt.format(formatter);
        System.out.println(text1);

        // 8. 只显示日期
        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("uuuu-MM-dd");
        String text2 = createAt.format(dateFormatter);
        System.out.println(text2);

        // 9. 中文日期格式
        DateTimeFormatter chineseFormatter = DateTimeFormatter.ofPattern("uuuu年MM月dd日 HH:mm");
        String text3 = createAt.format(chineseFormatter);
        System.out.println(text3);

        // 10 生成文件名称常用的日期格式
        DateTimeFormatter fileFormatter = DateTimeFormatter.ofPattern("uuuuMMddHHmmss");
        String fileName = "订单报表_" + createAt.format(fileFormatter) + ".xlsx";
        System.out.println(fileName);
    }
}
