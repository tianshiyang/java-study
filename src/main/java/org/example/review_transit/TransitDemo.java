package org.example.review_transit;

public class TransitDemo {
    static void main() {
        TransitCard ming = new TransitCard(400);
        ride("小明", ming, 10);
        ride("小明", ming, 11);
        ride("小明", ming, 0);
        ride("小明", ming, 1);

        TransitCard hong = new TransitCard(150, new StudentFare());
        ride("小红", hong, 11);

        FarePolicy trialFare = _ -> 1;
        TransitCard trial = new TransitCard(2, trialFare);
        ride("体验卡", trial, 50);
    }

    // 用刷卡前后的余额计算实际扣款，单位为分。
    private static void ride(String name, TransitCard card, int kilometers) {
        int before = card.getBalance();
        String result;
        try {
            result = card.swipe(kilometers) ? "成功" : "余额不足";
        } catch (IllegalArgumentException e) {
            result = e.getMessage();
        }
        int after = card.getBalance();
        System.out.printf("%s刷 %d 公里，%s，实扣 %d 分，余额 %d 分%n",
                name, kilometers, result, before - after, after);
    }
}
