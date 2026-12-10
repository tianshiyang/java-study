package org.example.chapter03_oop.section01_basic.lesson01_method;

public class StudentScore {
    private int[] numbers = new int[0];
    public boolean replaceScores(int... scores) {
        if (scores == null) {
            return false;
        }
        for (int score : scores) {
            if (score < 0 || score > 100) {
                return false;
            }
        }
        this.numbers = scores.clone();
        return true;
    }
    public int[] getNumbers() {
        return numbers.clone();
    }
    public int getPassingCount() {
        int count = 0;
        for (int number : numbers) {
            if (number >= 60) {
                count++;
            }
        }
        return count;
    }
}
