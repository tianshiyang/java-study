package org.example.chapter03_oop.section01_basic.lesson06_abstract_class;

public class CashCoupon extends Coupon {
    @Override
    int discount(int totalAmount) {
        return (totalAmount / 100) * 20;
    }
}
