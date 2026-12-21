package org.example.chapter08_collection.section15_collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class CollectionsDemo {
    static void main() {
        List<Integer> scores = new ArrayList<>(List.of(85, 90, 70, 90, 100, 60));

        // 查询与统计
        // 获取最大值
        System.out.println(Collections.max(scores));
        // 获取最小值
        System.out.println(Collections.min(scores));
        // 统计90分出现的次数
        System.out.println(Collections.frequency(scores, 90));
        // 判断两个集合是否没有交集
        System.out.println(Collections.disjoint(scores, List.of(10, 20)));
        System.out.println(Collections.disjoint(scores, List.of(60, 70)));

        // 排序与元素操作
        Collections.sort(scores); // 自然升序
        System.out.println(scores);
        // 反转
        Collections.reverse(scores);
        System.out.println(scores);
        // 交换索引为0，1的元素
        Collections.swap(scores, 0, 1);
        System.out.println(scores);
        // 将所有90替换为95
        Collections.replaceAll(scores, 90, 95);
        System.out.println(scores);
        // 追加元素
        Collections.addAll(scores, 88, 99, 77);
        System.out.println(scores);

        List<String> users = List.of(
                "张三", "李四", "王五", "赵六", "小明"
        );
        List<String> candidates = new ArrayList<>(users);
        // 随机打乱
        Collections.shuffle(candidates);
        int count = Math.min(3, candidates.size());
        List<String> winners = new ArrayList<>(
                candidates.subList(0, count)
        );

        System.out.println(winners);

        // 二分查找
        List<Integer> numbers = List.of(10, 20, 30, 40, 50);
        int index = Collections.binarySearch(numbers, 30);
        System.out.println(index);

        // 创建空集合和不可修改集合

    }
}
