package org.example.chapter03_oop.section01_basic.lesson01_method;

public class TicketBoxDemo {
    static void main() {
        TicketBox box = new TicketBox();
        System.out.println(box.takeTickets(2));
        System.out.println(box.getRemaining());
        System.out.println(box.takeTickets(2));
        System.out.println(box.getRemaining());

        int number = 3;
        int[] numbers = {3};

        changeNumber(number);
        changeFirst(numbers);

        System.out.println(number);
        System.out.println(numbers[0]);

        System.out.println(count(10, 20));
        System.out.println(count(numbers));
        System.out.println(count());

    }
    private static void changeNumber(int number) {
        number = 9;
    }

    private static void changeFirst(int... numbers) {
        numbers[0] = 9;
    }

    private static int count(int... numbers) {
        return numbers.length;
    }
}

class TicketBox {
    private int remaining = 0;

    public boolean takeTickets(int amount) {
        if (!canTick(amount)) {
            return false;
        }
        remaining -= amount;
        return true;
    }

    private boolean canTick(int amount) {
        return amount > 0 & amount <= remaining;
    }

    public int getRemaining() {
        return remaining;
    }
}
