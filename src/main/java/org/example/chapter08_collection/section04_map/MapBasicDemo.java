package org.example.chapter08_collection.section04_map;

import java.util.HashMap;
import java.util.Map;

public class MapBasicDemo {
    static void main() {
        Map<Long, String> users = new HashMap<>();

        // 添加数据
        users.put(1001L, "张三");
        users.put(1002L, "李四");
        users.put(1003L, "王五");

        // 查询数据
        System.out.println(users.get(1001L));
        System.out.println(users.get(9999L));

        // 修改数据
        String oldName = users.put(1001L, "李三峰");
        System.out.println(oldName);
        System.out.println(users.get(1001L));

        // 删除数据
        String removed = users.remove(1003L);
        System.out.println(removed);
        System.out.println(users.size());
        System.out.println(users.isEmpty());

        // Map的遍历方式
        // 获取所有key
        for (Long userId : users.keySet()) {
            System.out.println(userId);
        }

        // 获取所有value
        for (String name : users.values()) {
            System.out.println(name);
        }

        // 同时获取key和value
        for (Map.Entry<Long, String> entry : users.entrySet()) {
            Long key = entry.getKey();
            String value = entry.getValue();
            System.out.println(key + "===" + value);
        }
        users.forEach((key, value) -> {
            System.out.println(key + "===" + value);
        });
    }
}
