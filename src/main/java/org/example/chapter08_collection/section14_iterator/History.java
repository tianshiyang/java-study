package org.example.chapter08_collection.section14_iterator;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;


public class History<T> implements Iterable<T> {
    private final List<T> datas = new ArrayList<>();

    @Override
    public Iterator<T> iterator() {
        return new ReverseIterator();
    }

    public int size() {
        return datas.size();
    }

    public void add(T data) {
        datas.add(data);
    }

    class ReverseIterator implements Iterator<T> {
        private int cursor = datas.size() - 1;

        @Override
        public boolean hasNext() {
            return cursor >= 0;
        }

        @Override
        public T next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            T data = datas.get(cursor);
            cursor --;
            return data;
        }
    }
}
