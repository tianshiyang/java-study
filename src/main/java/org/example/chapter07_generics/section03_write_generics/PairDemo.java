package org.example.chapter07_generics.section03_write_generics;

public class PairDemo {
    static void main() {
        Pair<String> names = new Pair<>("张三", "李四");

        String firstName = names.getFirst();
        String lastName = names.getLast();
        System.out.println(firstName);
        System.out.println(lastName);

        Pair<Integer> ages = new Pair<>(18, 25);
        Integer firstAge = ages.getFirst();
        Integer lastAge = ages.getFirst();
        System.out.println(firstAge + lastAge);

        Pair<String> names1 = Pair.create("张三", "李四");

        Pair<Integer> ages1 = Pair.create(18, 25);

        System.out.println(names1.getFirst());
        System.out.println(ages1.getLast());
    }
}
