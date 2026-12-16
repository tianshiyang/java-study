package org.example.chapter07_generics.section03_write_generics;

public class Pair<T> {
    private final T first;
    private final T last;

    public Pair(T first, T last) {
        this.first = first;
        this.last = last;
    }

    public T getFirst() {
        return first;
    }
    public T getLast() {
        return last;
    }
    
    public static <K> Pair<K> create(K first, K last) {
        return new Pair<>(first, last);
    }

    static <T> T getFirst(T[] array) {
        return array[0];
    }
}
