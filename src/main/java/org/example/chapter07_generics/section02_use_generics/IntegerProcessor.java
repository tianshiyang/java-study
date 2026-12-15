package org.example.chapter07_generics.section02_use_generics;

public class IntegerProcessor implements Processor<Integer>{
    @Override
    public Integer process(Integer value) {
        return Math.max(value, 0);
    }
}
