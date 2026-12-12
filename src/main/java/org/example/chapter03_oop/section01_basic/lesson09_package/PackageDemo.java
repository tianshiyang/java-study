package org.example.chapter03_oop.section01_basic.lesson09_package;

import org.example.chapter03_oop.section01_basic.lesson08_static.Ticket;


public class PackageDemo {
    static void main() {
        Ticket ticket = new Ticket();
        System.out.println(ticket.getClass().getSimpleName());
        System.out.println(ticket.getClass().getName());

        var railTicket = new org.example.chapter03_oop.section01_basic.lesson09_package.rail.Ticket();
        System.out.println(ticket.getClass().getName());
        System.out.println(railTicket.getClass().getName());
    }
}
