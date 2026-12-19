package org.example.chapter08_collection.section01_quick_start;

import java.util.*;

public class CollectionInterfaceDemo {
    static void main() {
        LinkedList<String> data = new LinkedList<>();

        // 使用不同接口接收同一个对象
        Collection<String> collection = data;
        List<String> list = data;
        Queue<String> queue = data;
        Deque<String> deque = data;

        // 体验collection的通用能力
        collection.add("张三");
        collection.add("李四");
        collection.add("王五");

        System.out.println(collection.size());

        // 体验list的索引访问能力
        System.out.println(list.get(1));

        // 体验queue的队列能力
        System.out.println(queue.poll());

        // 体验deque的双端操作能力
        deque.offerFirst("赵六");
        deque.offerLast("小明");

        System.out.println(data);
    }
}
