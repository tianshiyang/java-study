package org.example.chapter08_collection.section09_set;

import java.util.*;

public class PermissionService {
    private final HashMap<String, Role> roleMap = new HashMap<>();

    public PermissionService(List<Role> roles) {
        for (Role role : roles) {
            roleMap.putIfAbsent(role.code(), role);
        }
    }

    public List<String> getPermissions(List<String> codes) {
        Set<String> results = new HashSet<>();
        for (String code : codes) {
            Role cur = roleMap.get(code);
            if (cur != null) {
                results.addAll(cur.permissions());
            }
        }
        return new ArrayList<String>(results);
    }

    public boolean hasPermission(List<String> roleCodes, String permission) {
        Set<String> permissions = new HashSet<String>();
        for (String roleCode : roleCodes) {
            Role cur = roleMap.get(roleCode);
            if (cur == null) {
                continue;
            }
            permissions.addAll(cur.permissions());
        }
        return permissions.contains(permission);
    }

    public Map<String, List<String>> groupRolesByPermission() {
        HashMap<String, List<String>> results = new HashMap<>();
        for (HashMap.Entry<String, Role> entrySet : roleMap.entrySet()) {
            for (String permission : entrySet.getValue().permissions()) {
                results.computeIfAbsent(permission, key -> new ArrayList<String>()).add(entrySet.getKey());
            }
        }
        return results;
    }

    public PermissionDiff calculateDiff(List<String> oldValue, List<String> newValue) {
        Set<String> old1 = new HashSet<>(getPermissions(oldValue));
        Set<String> old2 = new HashSet<>(getPermissions(oldValue));
        Set<String> old3 = new HashSet<>(getPermissions(oldValue));
        Set<String> new1 = new HashSet<>(getPermissions(newValue));
        Set<String> new2 = new HashSet<>(getPermissions(newValue));
        Set<String> new3 = new HashSet<>(getPermissions(newValue));
        new1.removeAll(old1);
        old2.removeAll(new2);
        old3.retainAll(new3);

        return new PermissionDiff(new1,old2,old3);
    }

}
