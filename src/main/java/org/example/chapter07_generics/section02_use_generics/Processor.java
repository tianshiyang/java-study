package org.example.chapter07_generics.section02_use_generics;

public interface Processor<T> {
    T process(T value);
}
