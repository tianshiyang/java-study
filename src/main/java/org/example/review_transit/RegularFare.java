package org.example.review_transit;

public class RegularFare extends TransitCard implements FarePolicy {
    public RegularFare(String name, int amount) {
        super(name, amount);
    }

    @Override
    public void pay(int lucheng) {
        int costAmount = 0;
        if (lucheng >= 1 & lucheng <= 10) {
            costAmount = 200;
        } else if (lucheng > 10 & lucheng <= 100) {
            costAmount = 300;
        } else {
            System.out.println("里程无效");
            return;
        }
        if (amount < costAmount) {
            System.out.println("余额不足");
            return;
        }
        amount -= costAmount;
        System.out.println(this.name + "支付成功, 余额：" + getAmount());
    }
}
