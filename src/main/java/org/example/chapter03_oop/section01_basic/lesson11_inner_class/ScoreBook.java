package org.example.chapter03_oop.section01_basic.lesson11_inner_class;

public class ScoreBook {
    private final int[] scores;

    public ScoreBook(int... scores) {
        this.scores = scores.clone();
    }

    class Cursor {
        int i = -1;

        int next() {
            i ++;
            return scores[i];
        }

        boolean hasNext() {
            return i < scores.length - 1;
        }
    }

    Cursor openCursor() {
        return new Cursor();
    }
}
