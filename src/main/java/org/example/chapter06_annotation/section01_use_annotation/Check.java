package org.example.chapter06_annotation.section01_use_annotation;

public @interface Check {
    int min() default 0;
    int max() default 100;
    int value() default 0;
}
