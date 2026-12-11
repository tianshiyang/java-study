package org.example.chapter03_oop.section01_basic.lesson10_scope.people;

public class Person {
    public String publicName = "公开名称";
    protected String protectedName = "受保护名称";
    String defaultName = "包内名称";
    private String privateName = "私有名称";

    public String readPrivateName() {
        return this.privateName;
    }
}
