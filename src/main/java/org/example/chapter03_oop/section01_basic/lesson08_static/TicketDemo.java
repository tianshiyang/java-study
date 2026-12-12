package org.example.chapter03_oop.section01_basic.lesson08_static;

public class TicketDemo {
    static void main() {
        System.out.println(Ticket.getIssuedCount()); // 0

        Ticket first = new Ticket();
        Ticket second = new Ticket();
        Ticket alias = first;

        System.out.println(first.getNumber());       // 1
        System.out.println(second.getNumber());      // 2
        System.out.println(alias.getNumber());       // 1
        System.out.println(Ticket.getIssuedCount()); // 2
    }
}
