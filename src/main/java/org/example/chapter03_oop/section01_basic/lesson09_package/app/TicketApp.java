package org.example.chapter03_oop.section01_basic.lesson09_package.app;

import org.example.chapter03_oop.section01_basic.lesson09_package.ticketing.TicketService;

public class TicketApp {
    static void main() {
        TicketService ticketService = new TicketService();
        String result = ticketService.issue(7);
        System.out.println(result);
    }
}
