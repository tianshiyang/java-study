package org.example.chapter07_generics.section02_use_generics;

public class Student implements Comparable<Student> {
    private String name;
    private int score;

    public Student(String name, int score) {
        this.name = name;
        this.score = score;
    }

    @Override
    public String toString() {
        return name + "-" + score;
    }

//    @Override
//    public int compareTo(Student other) {
//        return this.name.compareTo(other.name);
//    }

    @Override
    public int compareTo(Student other) {
        return Integer.compare(this.score, other.score);
    }
}
