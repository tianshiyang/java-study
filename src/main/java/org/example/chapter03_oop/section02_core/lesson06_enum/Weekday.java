package org.example.chapter03_oop.section02_core.lesson06_enum;

public enum Weekday {
    MON(1, "周一"), TUE(2, "周二"),WED(3, "星期三"), THU(4, "星期四"), FRI(5, "星期五"), SAT(6, "星期六"), SUN(0, "星期日");
    private int dayValue;
    private String chinese;

    Weekday(int dayValue, String chinese) {
        this.dayValue = dayValue;
        this.chinese = chinese;
    }
    public int getDayValue() {
        return dayValue;
    }

    @Override
    public String toString() {
        return this.chinese;
    }
}
