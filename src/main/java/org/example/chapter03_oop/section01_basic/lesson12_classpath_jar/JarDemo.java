package org.example.chapter03_oop.section01_basic.lesson12_classpath_jar;

public class JarDemo {
    static void main(String[] args) {
        String name = args.length > 0 ? args[0] : "小明";
        System.out.println(new Greeting(name).text());
    }

    static class Greeting {
        private final String name;

        public Greeting(String name) {
            this.name = name;
        }

        String text() {
            return "你好" + name;
        }
    }
}
