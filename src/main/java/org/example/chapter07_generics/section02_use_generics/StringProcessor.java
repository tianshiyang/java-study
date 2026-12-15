package org.example.chapter07_generics.section02_use_generics;

public class StringProcessor implements Processor<String>{
    @Override
    public String process(String value) {
        return value.strip();
    }
}
