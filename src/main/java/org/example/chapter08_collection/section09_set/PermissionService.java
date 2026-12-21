package org.example.chapter08_collection.section09_set;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class PermissionService {
    private final Map<String, Role> rolesByCode = new LinkedHashMap<>();

    public PermissionService(List<Role> roles) {
        for (Role role : roles) {
            rolesByCode.putIfAbsent(role.code(), role);
        }
    }

    // 返回可独立修改的权限列表
    public List<String> getPermissions(List<String> roleCodes) {
        return new ArrayList<>(collectPermissions(roleCodes));
    }

    // 按传入的角色顺序合并权限，保留每项权限第一次出现的位置
    private Set<String> collectPermissions(List<String> roleCodes) {
        Set<String> permissions = new LinkedHashSet<>();
        for (String roleCode : roleCodes) {
            Role role = rolesByCode.get(roleCode);
            if (role != null) {
                permissions.addAll(role.permissions());
            }
        }
        return permissions;
    }

    // 判断任一角色是否拥有指定权限
    public boolean hasPermission(List<String> roleCodes, String permission) {
        for (String roleCode : roleCodes) {
            Role role = rolesByCode.get(roleCode);
            if (role != null && role.permissions().contains(permission)) {
                return true;
            }
        }
        return false;
    }

    // 按权限分组，组内角色保持初始化顺序
    public Map<String, List<String>> groupRolesByPermission() {
        Map<String, List<String>> rolesByPermission = new LinkedHashMap<>();
        for (Role role : rolesByCode.values()) {
            Set<String> uniquePermissions = new LinkedHashSet<>(role.permissions());
            for (String permission : uniquePermissions) {
                rolesByPermission.computeIfAbsent(permission, key -> new ArrayList<>())
                        .add(role.code());
            }
        }
        return rolesByPermission;
    }

    // 计算角色变更前后的权限差异
    public PermissionDiff calculateDiff(List<String> oldRoleCodes, List<String> newRoleCodes) {
        Set<String> oldPermissions = collectPermissions(oldRoleCodes);
        Set<String> newPermissions = collectPermissions(newRoleCodes);

        Set<String> unchanged = new LinkedHashSet<>(oldPermissions);
        unchanged.retainAll(newPermissions);

        // 两份权限集合都是本次新建的，移除交集后分别剩下删除项和新增项
        oldPermissions.removeAll(unchanged);
        newPermissions.removeAll(unchanged);
        return new PermissionDiff(newPermissions, oldPermissions, unchanged);
    }
}
