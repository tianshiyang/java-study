package org.example.chapter08_collection.section14_iterator;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

public class StudentGroup implements Iterable<String> {
    private final List<String> students = new ArrayList<>();

    public void add(String name) {
        students.add(name);
    }

    @Override
    public Iterator<String> iterator() {
//        return students.iterator();
        return new ReverseIterator();
    }

    private class ReverseIterator implements Iterator<String> {
        private int cursor = students.size() - 1;

        @Override
        public boolean hasNext() {
            return cursor >= 0;
        }

        @Override
        public String next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }

            String student = students.get(cursor);
            cursor --;
            return student;
        }
    }
}
