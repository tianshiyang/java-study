package org.example.chapter08_collection.section09_set;

import java.util.*;


public class SetBasicDemo {
    static void main() {
        Set<String> permissions = new HashSet<>();

        // 添加权限
        System.out.println(permissions.add("READ"));
        System.out.println(permissions.add("CRATE"));
        System.out.println(permissions.add("READ"));

        // 查询权限
        System.out.println(permissions.contains("READ"));
        System.out.println(permissions.contains("DELETE"));

        // 获取数量
        System.out.println(permissions.size());

        // 删除权限
        System.out.println(permissions.remove("READ"));
        System.out.println(permissions.remove("READ"));

        // 遍历
        for (String permission : permissions) {
            System.out.println(permission);
        }

        permissions.clear();
        System.out.println(permissions.isEmpty());

        List<String> keywords = List.of(
                "Java", "Spring", "MySQL", "Java", "Redis", "Spring"
        );

        Set<String> keywordsSet = new HashSet<>(keywords);
        System.out.println(keywordsSet);

        Set<String> keywordsSet2 = new LinkedHashSet<>();
        System.out.println(keywordsSet2);


        // List和Set相互转化
        List<Long> userIds = List.of(3L, 1L, 2L, 3L, 1L);
        // List转Set并去重保存
        Set<Long> uniqueIds = new LinkedHashSet<>(userIds);
        // Set转List
        List<Long> result = new ArrayList<>(uniqueIds);
        System.out.println(result);

    }
}
