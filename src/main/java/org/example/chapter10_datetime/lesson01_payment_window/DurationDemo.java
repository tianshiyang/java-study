package org.example.chapter10_datetime.lesson01_payment_window;

import java.time.Duration;
import java.time.Instant;

public class DurationDemo {
    static void main() {
        // 1. 创建不同单位的时间长度
        Duration days = Duration.ofDays(2);
        Duration hours = Duration.ofHours(2);
        Duration minutes = Duration.ofMinutes(30);
        Duration seconds = Duration.ofSeconds(90);
        Duration mills = Duration.ofMillis(1500);
        System.out.println(days);
        System.out.println(hours);
        System.out.println(minutes);
        System.out.println(seconds);
        System.out.println(mills);

        System.out.println("===========");

        // 2.创建一个90分钟的时间长度
        Duration duration = Duration.ofMinutes(90);
        System.out.println(duration);
        System.out.println(duration.toDays());
        System.out.println(duration.toHours());
        System.out.println(duration.toMinutes());
        System.out.println(duration.toSeconds());
        System.out.println(duration.toMillis());

        System.out.println("================");

        // 3. 获取时间长度中的各个组成部分
        Duration duration1 = Duration.ofSeconds(5325);
        System.out.println(duration1);
        System.out.println(duration1.toHoursPart());
        System.out.println(duration1.toMinutesPart());
        System.out.println(duration1.toSecondsPart());
        System.out.println(duration1.toHours());
        System.out.println(duration1.toMinutes());
        System.out.println(duration1.toSeconds());

        // 04 格式化倒计时
        String countdown = String.format("%02d:%02d:%02d",
            duration.toHours(),
            duration.toMinutesPart(),
            duration.toSecondsPart());
        System.out.println(countdown);

        // 验证码发送时间
        Instant sentAt = Instant.parse("2026-01-01T10:00:00Z");

        // 验证码有效期
        Duration validity = Duration.ofMinutes(5);

        // 计算失效时间
        Instant expiresAt = sentAt.plus(validity);

        System.out.println(sentAt);    // 2026-01-01T10:00:00Z
        System.out.println(validity);  // PT5M
        System.out.println(expiresAt); // 2026-01-01T10:05:00Z

        // 14 模拟用户提交验证码的时间
        Instant submittedAt = Instant.parse("2026-01-01T10:02:30Z");
        // 15 计算验证码已经发送了多久
        Duration elapsed = Duration.between(sentAt, submittedAt);
        System.out.println(elapsed);             // PT2M30S
        System.out.println(elapsed.toSeconds()); // 150
        // 16 计算验证码剩余有效时间
        Duration remaining = Duration.between(submittedAt, expiresAt);

        System.out.println(remaining);             // PT2M30S
        System.out.println(remaining.toSeconds()); // 150

        // 17. 判断提交时间是否早于失效时间
        System.out.println(submittedAt.isBefore(expiresAt));
        System.out.println(submittedAt.isAfter(expiresAt));
        System.out.println(submittedAt.equals(expiresAt));

        // 20. 使用compareTo比较时间
        System.out.println(submittedAt.compareTo(expiresAt));
        System.out.println(expiresAt.compareTo(submittedAt));
        System.out.println(expiresAt.compareTo(expiresAt));

        // 21失效前一毫秒
        Instant before = expiresAt.minusMillis(1);

        // 刚好失效
        Instant equal = expiresAt;

        // 23失效后一毫秒
        Instant after = expiresAt.plusMillis(1);

        // 26.视频最大允许时长
        Duration maxDuration = Duration.ofMinutes(5);

        // 27 三个用户上传的视频
        Duration video1 = Duration.ofSeconds(299);
        Duration video2 = Duration.ofSeconds(300);
        Duration video3 = Duration.ofSeconds(301);

        System.out.println(video1);
    }
}
