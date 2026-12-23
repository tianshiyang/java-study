package org.example.chapter19_functional.section01_basic;

public class LambdaDemo {
    static void main() {
        Calculator add = (a, b) -> a + b;
        Calculator subtract = (a, b) -> a - b;
        Calculator multiply = (a, b) -> a * b;
        System.out.println(add.calculate(10, 5));
        System.out.println(subtract.calculate(10, 5)); // 5
        System.out.println(multiply.calculate(10, 5)); // 50

        int result1 = execute(10, 5, (a, b) -> a + b);
    }
    static int execute(int a, int b, Calculator calculator) {
        return calculator.calculate(a, b);
    }
}
