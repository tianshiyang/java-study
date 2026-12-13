package org.example.chapter03_oop.section02_core.lesson06_enum;

public class Main {
    static void main() {
        Weekday mon = Weekday.MON;
        System.out.println(mon.toString().equals("周一"));

        Weekday day = Weekday.SUN;
        switch (day) {
            case MON -> System.out.println(1);
            case THU -> System.out.println(2);
            default -> System.out.println(-1);
        }
    }
}
