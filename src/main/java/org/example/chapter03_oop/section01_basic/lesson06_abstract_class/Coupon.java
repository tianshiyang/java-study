package org.example.chapter03_oop.section01_basic.lesson06_abstract_class;

abstract public class Coupon {
    abstract int discount(int orderAmount);

    public int payable(int amount) {
        return amount - discount(amount);
    }
}
