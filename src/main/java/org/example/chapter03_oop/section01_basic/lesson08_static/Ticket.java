package org.example.chapter03_oop.section01_basic.lesson08_static;

public class Ticket {
    private final int number;
    private static int count = 0;

    public Ticket() {
        count += 1;
        number = count;
    }

    int getNumber() {
        return number;
    }
    static int getIssuedCount() {
        return count;
    }
}
