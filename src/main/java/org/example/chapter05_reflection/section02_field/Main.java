package org.example.chapter05_reflection.section02_field;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;

public class Main {
    static void main() throws NoSuchFieldException, IllegalAccessException {
        Object p = new Person("xiaoming");
        Class c = p.getClass();
        Field f = c.getDeclaredField("name");
        Object value = f.get(p);
        System.out.println(value);
    }
}

class Person {
    public String name;

    public Person(String name) {
        this.name = name;
    }
}