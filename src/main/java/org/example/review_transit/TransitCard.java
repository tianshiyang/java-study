package org.example.review_transit;

public class TransitCard {
    protected int amount = 0;
    protected String name;

    public TransitCard(String name, int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("金额错误");
        }
        this.amount = amount;
        this.name = name;
    }

    public int getAmount() {
        return amount;
    }
}
