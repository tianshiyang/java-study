package org.example.chapter03_oop.section01_basic.lesson06_abstract_class;

public class ThresholdCoupon extends Coupon {
    @Override
    int discount(int orderAmount) {
        return 8;
    }
}
