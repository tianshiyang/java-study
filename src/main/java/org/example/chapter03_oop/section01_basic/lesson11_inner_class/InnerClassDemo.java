package org.example.chapter03_oop.section01_basic.lesson11_inner_class;

public class InnerClassDemo {
    static void main() {
        TicketOffice office = new TicketOffice("A窗口");

        TicketOffice.Display display = office.new Display();
        TicketOffice.Snapshot snapshot = office.snapshot();

        office.rename("B窗口");
        System.out.println(display.readName());
        System.out.println(snapshot.readName());
    }
}

class TicketOffice {
    private String name;

    TicketOffice(String name) {
        this.name = name;
    }

    void rename(String name) {
        this.name = name;
    }

    class Display {
        String readName() {
//            return TicketOffice.this.name;
            return name;
        }
    }

    static class Snapshot {
        private final String name;

        Snapshot(String name) {
            this.name = name;
        }

        String readName() {
            return this.name;
        }
    }

    Snapshot snapshot() {
        return new Snapshot(this.name);
    }
}
