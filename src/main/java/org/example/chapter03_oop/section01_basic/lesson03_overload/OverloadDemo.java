package org.example.chapter03_oop.section01_basic.lesson03_overload;

public class OverloadDemo {
    public static String format(String value) {
        return "\"" + value + "\"";
    }

    public static String format(Object value) {
        return String.valueOf(value);
    }
    public static int format(int value) {
        return value;
    }
    static void main() {
        String text = "Java";
        Object sameText = text;

        System.out.println(format(text));
        System.out.println(format(sameText));
        System.out.println(format((String) sameText));
        System.out.println(format(11));
    }
}
