package org.example.chapter10_datetime.lesson01_payment_window;

import java.time.Duration;
import java.time.Instant;

public class PaymentWindowPractice {
    private static final Duration PAYMENT_WINDOW = Duration.ofMinutes(30);

    // 计算订单的支付截止时刻
    static Instant calculateDeadline(Instant createdAt) {
        // TODO 1 使用 createdAt 和 PAYMENT_WINDOW 计算截止时刻，替换占位返回值。
        return createdAt;
    }

    // 判断订单在指定时刻是否已过期
    static boolean isExpired(Instant deadline, Instant now) {
        // TODO 2 刚好到达截止时刻也算过期。
        return false;
    }

    // 计算剩余支付时长，过期后返回零
    static Duration remainingTime(Instant deadline, Instant now) {
        // TODO 3 保留不足一秒的部分。
        return Duration.ZERO;
    }

    // 按顺序核对三道题，遇到第一个不符合预期的结果时停止
    static void main() {
        Instant createdAt = Instant.parse("2026-12-31T23:50:00Z");
        Instant deadline = Instant.parse("2027-01-01T00:20:00Z");
        Instant before = deadline.minusMillis(1);
        Instant after = deadline.plusSeconds(1);

        if (!check("1 · 跨年截止时间", deadline, calculateDeadline(createdAt))
            || !check("1 · 普通订单", Instant.parse("2026-06-10T09:45:00Z"),
                calculateDeadline(Instant.parse("2026-06-10T09:15:00Z")))) {
            return;
        }
        if (!check("2 · 截止前 1 毫秒", false, isExpired(deadline, before))
            || !check("2 · 刚好截止", true, isExpired(deadline, deadline))
            || !check("2 · 截止后 1 秒", true, isExpired(deadline, after))) {
            return;
        }
        if (!check("3 · 刚下单", PAYMENT_WINDOW, remainingTime(deadline, createdAt))
            || !check("3 · 只剩 1 毫秒", Duration.ofMillis(1), remainingTime(deadline, before))
            || !check("3 · 刚好截止", Duration.ZERO, remainingTime(deadline, deadline))
            || !check("3 · 已过期", Duration.ZERO, remainingTime(deadline, after))) {
            return;
        }
        System.out.println("全部通过！请再补一组自己的样例。");
    }

    // 输出当前样例的核对结果
    private static boolean check(String label, Object expected, Object actual) {
        if (expected.equals(actual)) {
            System.out.println("通过 · " + label);
            return true;
        }
        System.out.printf("再试一次 · %s，预期 %s，实际 %s%n", label, expected, actual);
        return false;
    }
}
