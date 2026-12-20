package org.example.chapter08_collection.section03_equals;

import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

public class UserEqualsDemo {
    static void main() {
        User user1 = new User(1001L, "张三");
        User user2 = new User(1001L, "张三");

        // 场景一：比较对象
        System.out.println(user1 == user2);
        System.out.println(user1.equals(user2));

        // 场景2：通过List查询用户
        List<User> users = List.of(user1);

        System.out.println(users.contains(user2));
        System.out.println(users.indexOf(user2));

        // 场景3：通过HashSet去重
        Set<User> userSet = new HashSet<>();
        userSet.add(user1);
        userSet.add(user2);

        System.out.println(userSet.size());
    }
}

final class User {
    private final Long id;
    private final String name;

    public User(Long id, String name) {
        this.id = id;
        this.name = name;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (!(obj instanceof User other)) {
            return false;
        }

        return Objects.equals(this.id, other.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}