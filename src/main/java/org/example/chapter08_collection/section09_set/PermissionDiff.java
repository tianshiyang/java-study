package org.example.chapter08_collection.section09_set;

import java.util.Set;

public record PermissionDiff(
        Set<String> added, // 新增权限
        Set<String> removed, // 删除权限
        Set<String> unchanged // 保持不变的权限
) {
}
