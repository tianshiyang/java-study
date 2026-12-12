package org.example.chapter03_oop.section01_basic.lesson06_abstract_class;

public class CouponDemo {
    static void main() {
        CashCoupon cc = new CashCoupon();
        System.out.println(cc.payable(100));

        ThresholdCoupon tc = new ThresholdCoupon();
        System.out.println(tc.payable(100));
    }
}
