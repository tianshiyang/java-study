package org.example.chapter10_datetime.lesson01_payment_window;

import java.time.Duration;
import java.time.Instant;

public class VerificationCodeDemo {
    private static final Duration RESEND_INTERVAL = Duration.ofMinutes(1);

    // 演示验证码重发间隔和最后一毫秒的判断
    static void main() {
        Instant sentAt = Instant.parse("2026-06-10T09:00:00Z");
        Instant nextSendAt = sentAt.plus(RESEND_INTERVAL);
        System.out.println("本次发送时刻：" + sentAt);
        System.out.println("下次可发送时刻：" + nextSendAt);

        Instant now = Instant.parse("2026-06-10T09:00:59.999Z");
        Duration remaining = Duration.between(now, nextSendAt);
        System.out.println("剩余整秒数：" + remaining.toSeconds());
        System.out.println("剩余毫秒数：" + remaining.toMillis());
        System.out.println("仍需等待：" + now.isBefore(nextSendAt));
    }
}
