package org.example.chapter10_datetime.lesson02_billing_month;

import java.time.*;
import java.time.temporal.ChronoUnit;

public class PeriodDemo {
    static void main() {

        // 1. 获取当前日期
        LocalDate today = LocalDate.now();

        // 2. 获取当前时间
        LocalTime nowTime = LocalTime.now();

        // 3. 获取当前时间和日期
        LocalDateTime now = LocalDateTime.now();

        System.out.println(today);
        System.out.println(nowTime);
        System.out.println(now);

        // 4. 获取系统默认时区
        ZoneId zoneId = ZoneId.systemDefault();
        System.out.println(zoneId);

        // 5. 创建指定日期
        LocalDate date = LocalDate.of(2026, 1, 15);
        // 6. 创建指定时间
        LocalTime time = LocalTime.of(10, 30, 45);
        // 7. 创建指定日期和时间
        LocalDateTime dateTime = LocalDateTime.of(2026, 1, 15, 10, 30, 45);

        System.out.println(date);
        System.out.println(time);
        System.out.println(dateTime);

        // 08 非法日期实验，每次取消一行注释运行

        // LocalDate.of(2026, 2, 29); // 非闰年，没有2月29日
        // LocalDate.of(2026, 4, 31); // 4月没有31日
        // LocalDate.of(2026, 13, 1); // 没有13月
        // LocalTime.of(24, 0);       // 小时的合法范围为0~23
        // LocalTime.of(10, 60);      // 分钟的合法范围为0~59

        /*
         * 实验3： LocalDateTime拆分
         * */
        // 10. LocalDateTime拆分
        LocalDateTime orderTime = LocalDateTime.of(2026, 5, 20, 14, 30, 45);
        // 11. 提取日期部分
        LocalDate orderDate = orderTime.toLocalDate();
        // 12. 提取时间部分
        LocalTime orderLocalTime = orderTime.toLocalTime();
        System.out.println(orderDate);
        System.out.println(orderLocalTime);

        /*
         * 实验 04：LocalDate 和 LocalTime 组合
         * */
        // 13. 日期和时间组合
        LocalDateTime result1 = LocalDateTime.of(orderDate, orderLocalTime);
        // 14. 通过日期指定时间
        LocalDateTime result2 = orderDate.atTime(orderLocalTime);
        // 15. 通过时间指定日期
        LocalDateTime result3 = orderLocalTime.atDate(orderDate);

        System.out.println(result1);
        System.out.println(result2);
        System.out.println(result3);

        /*
         * 实验5. 获取一天的开始时间
         * */

        // 16. 获取指定日期的开始时间
        LocalDateTime startOfDay = orderDate.atStartOfDay();

        // 17. 指定当天时间
        LocalDateTime workTime = orderDate.atTime(9, 0);

        // 18. 获取当天能够表示的最大本地时间
        LocalDateTime endOfDay = orderDate.atTime(LocalTime.MAX);

        System.out.println(startOfDay);
        System.out.println(workTime);
        System.out.println(endOfDay);

        // 19.日期时间加减
        LocalDateTime current = LocalDateTime.of(2026, 1, 15, 10, 30);
        System.out.println(current.plusDays(7));
        System.out.println(current.minusDays(7));
        System.out.println(current.plusYears(1));
        System.out.println(current.plusMonths(1));
        System.out.println(current.plusHours(2));
        System.out.println(current.plusMinutes(30));

        // 20.月份加减的特殊情况
        LocalDate jan = LocalDate.of(2025, 1, 31);
        System.out.println(jan.plusMonths(1));
        System.out.println(jan.plusMonths(2));
        System.out.println(jan.plusMonths(1).plusMonths(1));

        // 21. 获取日期属性
        System.out.println(current.getYear());
        System.out.println(current.getMonthValue());
        System.out.println(current.getDayOfMonth());
        System.out.println(current.getHour());
        System.out.println(current.getMinute());
        System.out.println(current.getMonth()); // 返回的是英文日期

        // 22. 修改日期属性
        System.out.println(current.withDayOfMonth(1));
        System.out.println(current.withHour(9));
        System.out.println(current.withMinute(0));

        // 23. 模拟前端传入的日期
        LocalDate startDate = LocalDate.parse("2026-05-01");
        LocalDate endDate = LocalDate.parse("2026-05-31");

        // 24. 构建数据库查询范围
        LocalDateTime start = startDate.atStartOfDay();
        LocalDateTime end = endDate.plusDays(1).atStartOfDay();
        System.out.println(start);
        System.out.println(end);

        // 25. 模拟订单创建时间
        LocalDateTime createAt = LocalDateTime.of(2026, 5, 31, 23, 59, 59);

        // 26. 判断订单是否在查询范围内
        boolean inRange = !createAt.isBefore(start) && createAt.isBefore(end);
        System.out.println(inRange);

        // 27. 计算两个日期之间的间隔
        LocalDate first = LocalDate.of(2024, 1, 1);
        LocalDate last = LocalDate.of(2024, 3, 1);

        // 28. 获取年月日跨度
        Period period = Period.between(first, last);
        System.out.println(period);
        System.out.println(period.getMonths());
        System.out.println(period.getDays());

        // 29. 获取相差的总天数
        long totalDays = ChronoUnit.DAYS.between(first, last);
        System.out.println(totalDays);
    }
}
