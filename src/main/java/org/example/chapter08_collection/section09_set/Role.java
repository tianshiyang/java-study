package org.example.chapter08_collection.section09_set;

import java.util.List;

public record Role(
        String code, // 角色编码
        String name, // 角色名称
        List<String> permissions // 角色权限
) {
}