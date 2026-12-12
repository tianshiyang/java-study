package org.example.chapter03_oop.section01_basic.lesson07_interface;

public interface Named {
    String getName();

    default String greeting() {
        return "你好" + getName();
    }
}
