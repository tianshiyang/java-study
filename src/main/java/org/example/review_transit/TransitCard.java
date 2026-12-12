package org.example.review_transit;

public class TransitCard {
    private int balance;
    private final FarePolicy policy;

    public TransitCard(int balance) {
        this(balance, new RegularFare());
    }

    public TransitCard(int balance, FarePolicy policy) {
        if (balance < 0) {
            throw new IllegalArgumentException("初始余额不能为负数");
        }
        if (policy == null) {
            throw new IllegalArgumentException("请选择票价规则");
        }
        this.balance = balance;
        this.policy = policy;
    }

    public boolean swipe(int kilometers) {
        if (kilometers < 1 || kilometers > 100) {
            throw new IllegalArgumentException("里程无效");
        }
        int fare = policy.fareFor(kilometers);
        if (fare < 0) {
            throw new IllegalStateException("票价不能为负数");
        }
        if (balance < fare) {
            return false;
        }
        balance -= fare;
        return true;
    }

    public int getBalance() {
        return balance;
    }
}
