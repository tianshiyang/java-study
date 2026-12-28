package org.example.chapter15_maven.section02_dependency;

import org.apache.commons.lang3.StringUtils;

public class BlankDemo {
    static void main() {
        System.out.println(StringUtils.isBlank("   "));
        System.out.println(StringUtils.isBlank("Java"));
    }
}
