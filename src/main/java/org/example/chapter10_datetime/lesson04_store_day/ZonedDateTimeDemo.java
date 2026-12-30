package org.example.chapter10_datetime.lesson04_store_day;

import java.time.*;
import java.time.format.DateTimeFormatter;

public class ZonedDateTimeDemo {
    static void main(String[] args) {
        /*
         * 实验 01：获取指定时区的当前时间
         * */
        // 1. 获取系统默认时区
        ZoneId systemZone = ZoneId.systemDefault();
        System.out.println(systemZone);

        // 2. 创建指定时区
        ZoneId shanghai = ZoneId.of("Asia/Shanghai");
        ZoneId newYork = ZoneId.of("America/New_York");
        ZoneId tokyo = ZoneId.of("Asia/Tokyo");

        // 3. 获取指定时区的当前日期时间
        ZonedDateTime shanghaiNow = ZonedDateTime.now(shanghai);
        ZonedDateTime newYorkNow = ZonedDateTime.now(newYork);
        ZonedDateTime tokyoNow = ZonedDateTime.now(tokyo);

        System.out.println(shanghaiNow);
        System.out.println(newYorkNow);
        System.out.println(tokyoNow);

        /*
         * 实验 02：Instant 转换为指定时区的日期时间
         * */
        // 04 模拟订单支付时刻
        Instant paidAt = Instant.parse("2026-03-31T16:30:00Z");

        // 05 转换为上海时间
        ZonedDateTime shanghaiTime = paidAt.atZone(shanghai);

        // 06 转换为纽约时间
        ZonedDateTime newYorkTime = paidAt.atZone(newYork);

        System.out.println(paidAt);
        System.out.println(shanghaiTime);
        System.out.println(newYorkTime);

        // 7. 提取当前日期
        System.out.println(shanghaiTime.toLocalDate());
        System.out.println(newYorkTime.toLocalDate());

        // 8. 提取当前时间
        System.out.println(shanghaiTime.toLocalTime());
        System.out.println(newYorkTime.toLocalTime());

        // 9. 提取时区信息
        System.out.println(shanghaiTime.getZone());
        System.out.println(shanghaiTime.getOffset());

        /*
         * 实验 03：LocalDateTime 转换为 Instant
         * */
        // 10 模拟前端传递的日期时间
        String input = "2026-04-01 00:30:00";

        // 11. 定义格式化器
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("uuuu-MM-dd HH:mm:ss");

        // 12. 解析为不带时区的日期时间
        LocalDateTime appointmentTime = LocalDateTime.parse(input, formatter);

        // 13. 指定预约所在的时区
        ZonedDateTime appointmentWithZone = appointmentTime.atZone(shanghai);

        // 14. 转化为确定的时间点
        Instant appointmentInstant = appointmentWithZone.toInstant();

        System.out.println(appointmentTime);
        System.out.println(appointmentWithZone);
        System.out.println(appointmentInstant);

        /* 实验 04：两个时区之间的转换 */
        // 15. 将上海时间转换为纽约时间，保持实际时刻不变
        ZonedDateTime converted = shanghaiTime.withZoneSameInstant(newYork);
        System.out.println(shanghaiTime);
        System.out.println(converted);

        // 16. 比较两个对象是否完全相等
        System.out.println(shanghaiTime.equals(converted));
        // 17. 比较两个对象是否表示同一个时刻
        System.out.println(shanghaiTime.isEqual(converted));
        // 18. 转化为Instant后比较
        System.out.println(shanghaiTime.toInstant().equals(converted.toInstant()));
        System.out.println(converted.toInstant());

        /* 实验 06：构建带时区的日期查询范围 */
        // 24 前端选择的查询日期
        LocalDate queryDate = LocalDate.of(2026, 4, 1);

        // 25. 获取上海当天零点对应的实际日期
        Instant start = queryDate.atStartOfDay(shanghai).toInstant();

        // 获取上海次日零点对应的实际时刻
        Instant end = queryDate.plusDays(1).atStartOfDay(shanghai).toInstant();

        System.out.println(start);
        System.out.println(end);

        // 27. 判断之前的订单是否在查询范围内
        boolean isRange = !paidAt.isBefore(start) && paidAt.isBefore(end);
        System.out.println(isRange);
    }

}
