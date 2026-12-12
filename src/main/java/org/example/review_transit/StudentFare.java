package org.example.review_transit;

public class StudentFare extends TransitCard implements FarePolicy {
    public StudentFare(String name, int amount) {
        super(name, amount);
    }

    @Override
    public void pay(int lucheng) {
        int costAmount;
        if (lucheng >= 1 & lucheng <= 10) {
            costAmount = 100;
        } else if (lucheng > 10 & lucheng <= 100) {
            costAmount = 150;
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
