package org.example.chapter08_collection.section09_set;

import java.util.HashSet;
import java.util.Set;

public class PermissionSetDemo {
    static void main() {
        Set<String> oldPermissions = Set.of("READ", "CREATE", "UPDATE");
        Set<String> newPermissions = Set.of("READ", "UPDATE", "DELETE");

        // 差集
        Set<String> added = new HashSet<>(newPermissions);
        added.removeAll(oldPermissions);
        System.out.println(added);

        // 交集
        Set<String> unchanged = new HashSet<>(oldPermissions);
        unchanged.retainAll(newPermissions);
        System.out.println(unchanged);

        // 并集
        Set<String> allPermissions = new HashSet<>(oldPermissions);
        allPermissions.addAll(newPermissions);
        System.out.println(allPermissions);
    }
}
