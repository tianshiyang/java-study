package org.example.review_transit;

public interface FarePolicy {
    // 计算有效里程的票价，单位为分。
    int fareFor(int kilometers);
}
