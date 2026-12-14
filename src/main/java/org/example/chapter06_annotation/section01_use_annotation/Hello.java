package org.example.chapter06_annotation.section01_use_annotation;

public class Hello {
    @Check(min = 0, max = 100, value = 55)
    public int n;

    @Check(value = 99)
    public int p;

    @Check(99)
    public int x;

    @Check
    public int y;
}
