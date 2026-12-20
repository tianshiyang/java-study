package org.example.chapter08_collection.section09_set;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class MessageDemo {
    static void main() {
        List<Message> messages = List.of(
                new Message(1, "你好"),
                new Message(2, "吃饭了吗"),
                new Message(1, "你好（重发）"),
                new Message(3, "去哪吃饭"),
                new Message(2, "吃饭了吗")
        );

        Set<Integer> seenSequences = new HashSet<>();
        List<Message> result = new ArrayList<>();

        for (Message message : messages) {
            // 第一次出现添加成功，重复出现返回false
            if (seenSequences.add(message.sequence())) {
                result.add(message);
            }
        }

        for (Message message : result) {
            System.out.println(message);
        }
    }
}

record Message(int sequence, String text) {
}
