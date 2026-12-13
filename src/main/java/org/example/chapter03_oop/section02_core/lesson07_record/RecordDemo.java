package org.example.chapter03_oop.section02_core.lesson07_record;

public class RecordDemo {
    static void main() {
        var receipt = new SwipeReceipt(11, 150, 0);

        System.out.println(receipt.kilometers());
        System.out.println(receipt.charged());
        System.out.println(receipt.balanceAfter());
        System.out.println(receipt);

        var another = new SwipeReceipt(11, 150, 0);
        System.out.println(receipt == another);
        System.out.println(receipt.equals(another));
    }
}
