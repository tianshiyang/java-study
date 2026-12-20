package org.example.chapter08_collection.section02_list;

import java.util.ArrayList;
import java.util.List;

public class ListBasicDemo {
    static void main() {
        // 添加元素
        List<String> names = new ArrayList<>();

        names.add("张三"); // 尾部添加
        names.add("李四");
        names.add("张三"); // 允许重复

        names.add(1, "王五");
        System.out.println(names);

        names.addAll(List.of("小明", "小红"));

        System.out.println(names);

        // 查询元素
        System.out.println(names.get(0));
        System.out.println(names.size());
        System.out.println(names.isEmpty());
        System.out.println(names.contains("王五"));
        System.out.println(names.indexOf("张三"));
        System.out.println(names.lastIndexOf("张三"));
        System.out.println(names.indexOf("赵六"));
//        System.out.println(names.get(100)); // IndexOutOfBoundsException

        // 修改元素
        String oldName = names.set(1, "赵六");
        System.out.println(oldName);
        System.out.println(names);

        // 删除元素
        String removed = names.remove(1);
        System.out.println(removed);
        boolean success = names.remove("赵六");
        System.out.println(success);

        System.out.println(names+ "ada");
        names.remove("张三");
        System.out.println(names);
        names.clear();
        System.out.println(names.isEmpty());

        // 集合的批量操作
        List<Integer> departmentA = new ArrayList<>(List.of(1, 2, 3, 4));
        List<Integer> departmentB = new ArrayList<>(List.of(3, 4, 5, 6));

        // 合并数据
        List<Integer> list1 = new ArrayList<>(departmentA);
        list1.addAll(departmentB);
        System.out.println(list1);

        // 差集
        List<Integer> list2 = new ArrayList<>(departmentA);
        list2.removeAll(departmentB);
        System.out.println(list2);

        // 交集
        List<Integer> list3 = new ArrayList<>(departmentA);
        list3.retainAll(departmentB);
        System.out.println(list3 + "afhjjfkafkh");

        // 包含关系
        List<String> userPermissions = List.of("READ", "CREATE", "UPDATE");
        List<String> requiredPermissions = List.of("READ", "UPDATE");
        boolean allowed = userPermissions.containsAll(requiredPermissions);
        System.out.println(allowed);

        List<String> names2 = new ArrayList<>(List.of("B", "C"));
        names2.addFirst("A");
        names2.addLast("D");
        System.out.println(names2);
        System.out.println(names2.getFirst());
        System.out.println(names2.getLast());
        System.out.println(names2.reversed());
        System.out.println(names2);
        names2.removeFirst();
        names2.removeLast();
        System.out.println(names2);
    }
}
