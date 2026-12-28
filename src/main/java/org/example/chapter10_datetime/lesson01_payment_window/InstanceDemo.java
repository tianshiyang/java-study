package org.example.chapter10_datetime.lesson01_payment_window;

import java.time.Instant;

public class InstanceDemo {
    static void main() {
        // 1. 获取当前时间
        Instant now = Instant.now();
        System.out.println(now);

        // 2. 获取指定时间
        Instant createAt = Instant.parse("2026-01-01T10:00:00Z");
        System.out.println(createAt);

        // 3. 获取毫秒时间戳
        long millis = createAt.toEpochMilli();
        System.out.println(millis);

        // 4. 获取毫秒级时间戳
        long second = createAt.getEpochSecond();
        System.out.println(second);

        // 5. 毫秒时间戳转化为Instant
        Instant time1 = Instant.ofEpochMilli(millis);
        System.out.println(time1);

        // 6. 秒级时间戳转化为Instant
        Instant time2 = Instant.ofEpochSecond(second);
        System.out.println(time2);

        // 8. 增加300秒
        Instant expireAt = createAt.plusSeconds(300);
        System.out.println(createAt);
        System.out.println(expireAt);

        // 9. 减少300秒
        Instant time4 = expireAt.minusSeconds(60);
        System.out.println(time4);

        // 10.增加500毫秒
        Instant time5 = createAt.plusMillis(500);
        System.out.println(time5);
    }
}
