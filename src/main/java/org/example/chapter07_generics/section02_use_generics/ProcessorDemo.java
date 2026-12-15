package org.example.chapter07_generics.section02_use_generics;

public class ProcessorDemo {
    static void main() {
        StringProcessor stringProcessor = new StringProcessor();
        String name = stringProcessor.process(" 张三 ");

        System.out.println(name);

        Processor<Integer> integerProcessor = new IntegerProcessor();
        Integer number = integerProcessor.process(-100);
        System.out.println(number);
    }
}
