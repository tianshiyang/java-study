package org.example.chapter08_collection.section02_list;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class ListMutabilityDemo {
    static void main() {
        // List的几种创建方式
        // new ArrayList<>() -- 可变集合
        List<String> list1 = new ArrayList<>(List.of("A", "B", "C"));
        list1.add("D");
        list1.remove("A");
        list1.set(0, "x");
        list1.add(null);

        // 3.2Arrays.asList -- 固定长度集合
        String[] arr = {"A", "B", "C"};
        List<String> list2 = Arrays.asList(arr);
        list2.set(0, "x");

        list2.add("D");
        list2.remove("B");
//        System.out.println(list2); // UnsupportedOperationException
//        System.out.println(Arrays.toString(arr));  // UnsupportedOperationException

        // 3.3 List.of() 不可修改集合
        List<String> list3 = List.of("A", "B", "C");
//        list3.add("D");
//        list3.remove("A");
//        list3.set(0, "X");


        // 4. List.copyOf与Collections.unmodifiableList 限制调用者修改返回的集合
        List<String> permissions = new ArrayList<>();
        permissions.add("READ");
        permissions.add("CREATE");

        // 4.1 Collections.unmodifiableList
        List<String> view = Collections.unmodifiableList(permissions);
        // view.add("111");
        permissions.add("UPDATE"); // 通过元集合添加权限
        System.out.println(view);

        // 4.2 List.copyOf
        List<String> snapshot = List.copyOf(permissions);
        permissions.add("EXPORT");
        System.out.println(snapshot);
        System.out.println(permissions);

    }
}
