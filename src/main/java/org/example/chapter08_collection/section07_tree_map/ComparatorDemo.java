package org.example.chapter08_collection.section07_tree_map;


import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class ComparatorDemo {
    static void main() {

        List<User> users = new ArrayList<>(List.of(
                new User(1001L, "张三", 25, 90),
                new User(1002L, "李四", 20, 85),
                new User(1003L, "王五", 22, 90),
                new User(1004L, "赵六", 20, 95)
        ));

        // users.sort((a, b) -> Integer.compare(a.age(), b.age()));
        users.sort(Comparator.comparingInt(User::age));
        System.out.println(users);
    }
}

class UserAgeComparator implements Comparator<User> {
    @Override
    public int compare(User o1, User o2) {
        return Integer.compare(o1.age(), o2.age());
    }
}

record User(Long id, String name, int age, int score) implements Comparable<User> {
    @Override
    public int compareTo(User o) {
        return Long.compare(this.id, o.id);
    }
}
