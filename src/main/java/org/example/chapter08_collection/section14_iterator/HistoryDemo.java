package org.example.chapter08_collection.section14_iterator;

import java.util.Iterator;

public class HistoryDemo {

    static void main() {

        History<String> history = new History<>();

        history.add("百度");
        history.add("淘宝");
        history.add("京东");

        // 场景一：获取元素数量
        System.out.println(history.size()); // 3

        // 场景二：倒序遍历
        for (String name : history) {
            System.out.println(name);
        }

        // 京东
        // 淘宝
        // 百度

        // 场景三：两个独立的迭代器
        Iterator<String> it1 = history.iterator();
        Iterator<String> it2 = history.iterator();

        System.out.println(it1.next()); // 京东
        System.out.println(it1.next()); // 淘宝
        System.out.println(it2.next()); // 京东

        // 场景四：验证泛型
        History<Integer> numbers = new History<>();

        numbers.add(10);
        numbers.add(20);

        for (Integer number : numbers) {
            System.out.println(number); // 20、10
        }

        // 场景五：空集合
        History<String> empty = new History<>();

        System.out.println(empty.iterator().hasNext()); // false

        // empty.iterator().next(); // NoSuchElementException
    }
}
