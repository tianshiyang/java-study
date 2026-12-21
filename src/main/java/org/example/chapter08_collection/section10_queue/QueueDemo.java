package org.example.chapter08_collection.section10_queue;

import java.util.ArrayDeque;
import java.util.Queue;

public class QueueDemo {
    static void main() {
        Queue<String> queue = new ArrayDeque<>();

        // 添加排队用户
        queue.offer("张三");
        queue.offer("李四");
        queue.offer("王五");
        System.out.println(queue);

        // 查看队首不删除
        System.out.println(queue.peek());
        System.out.println(queue.peek());

        // 获取队首删除
        System.out.println(queue.poll());
        System.out.println(queue.poll());
    }
}
