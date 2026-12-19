package org.example.chapter08_collection.section14_iterator;

import java.util.Iterator;
import java.util.List;

public class IteratorDemo {
    static void main() {
        List<String> names = List.of("张三", "李四", "王五");

        Iterator<String> iterator = names.iterator(); // 创建迭代器

        System.out.println(iterator.next());
        System.out.println(iterator.next());

        System.out.println(iterator.next());
        System.out.println(iterator.next());
        System.out.println(iterator.next());

        System.out.println(iterator.hasNext());
    }
}
