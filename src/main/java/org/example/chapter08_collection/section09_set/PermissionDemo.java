package org.example.chapter08_collection.section09_set;

import java.util.List;
import java.util.Map;

public class PermissionDemo {

    static void main() {

        List<Role> roles = List.of(
                new Role(
                        "ADMIN",
                        "管理员",
                        List.of("READ", "CREATE", "UPDATE", "DELETE")
                ),
                new Role(
                        "EDITOR",
                        "编辑",
                        List.of("READ", "CREATE", "UPDATE")
                ),
                new Role(
                        "VIEWER",
                        "访客",
                        List.of("READ")
                ),
                new Role(
                        "AUDITOR",
                        "审计员",
                        List.of("READ", "EXPORT")
                ),
                new Role(
                        "EDITOR",
                        "重复的编辑角色",
                        List.of("DELETE")
                )
        );

        PermissionService service = new PermissionService(roles);

        // 场景一：合并多个角色的权限
        List<String> userRoles = List.of("EDITOR", "AUDITOR");

        System.out.println(service.getPermissions(userRoles));
        // [READ, CREATE, UPDATE, EXPORT]

        // 场景二：重复角色和不存在的角色
        System.out.println(
                service.getPermissions(
                        List.of("VIEWER", "VIEWER", "UNKNOWN")
                )
        );
        // [READ]

        // 场景三：验证重复角色编码保留第一条
        System.out.println(
                service.getPermissions(List.of("EDITOR"))
        );
        // [READ, CREATE, UPDATE]

        // 场景四：权限判断
        System.out.println(
                service.hasPermission(userRoles, "EXPORT")
        ); // true

        System.out.println(
                service.hasPermission(userRoles, "DELETE")
        ); // false

        // 场景五：角色变更
        PermissionDiff diff = service.calculateDiff(
                List.of("EDITOR"),
                List.of("AUDITOR")
        );

        System.out.println(diff.added() + "----");
        // 包含 EXPORT

        System.out.println(diff.removed());
        // 包含 CREATE、UPDATE

        System.out.println(diff.unchanged());
        // 包含 READ

        // 场景六：按照权限对角色分组
        Map<String, List<String>> groups =
                service.groupRolesByPermission();

        System.out.println(groups.get("READ"));
        // [ADMIN, EDITOR, VIEWER, AUDITOR]

        System.out.println(groups.get("DELETE"));
        // [ADMIN]

        System.out.println(groups.get("EXPORT"));
        // [AUDITOR]

        // 场景七：验证返回集合的独立性
        List<String> permissions = service.getPermissions(userRoles);

        permissions.clear();

        System.out.println(service.getPermissions(userRoles));
        // [READ, CREATE, UPDATE, EXPORT]

        // 场景八：空集合
        System.out.println(service.getPermissions(List.of()));
        // []

        System.out.println(service.hasPermission(List.of(), "READ"));
        // false
    }
}
