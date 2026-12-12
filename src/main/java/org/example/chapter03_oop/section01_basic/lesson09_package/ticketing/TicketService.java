package org.example.chapter03_oop.section01_basic.lesson09_package.ticketing;

public class TicketService {
    public String issue(int number) {
        return TicketFormatter.format(number);
    }
}
