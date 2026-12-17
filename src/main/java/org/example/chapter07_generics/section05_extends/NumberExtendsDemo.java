package org.example.chapter07_generics.section05_extends;

import java.util.ArrayList;
import java.util.List;

public class NumberExtendsDemo {
    static void main() {
        List<Number> numbers = new ArrayList<>();
        List<Integer> integers = new ArrayList<>();
        List<Double> doubles = new ArrayList<>();

        numbers.add(100);
        integers.add(200);
        doubles.add(3.14);
// 实验1固定泛型列表
        List<Number> a = numbers; // 接收自身泛型列表
//        List<Number> b = integers; // 泛型不变性，无法接收子类泛型列表

        // extends通配符
        List<? extends Number> c = numbers; // 接收自身泛型列表
        List<? extends Number> d = integers; // 接收子类泛型列表
        List<? extends Number> e = doubles; // 接收子类泛型列表
//        List<? extends Number> f = new ArrayList<Object>(); // 无法接收父类泛型列表

        // 实验2添加元素
        List<? extends Number> list = integers;
        integers.add(300); // 明确知道元素类型是Integer
//        list.add(300); // 未知元素类型可能是Double
//        list.add(3.14) // 未知元素可能是Integer

        System.out.println(integers == list);
        System.out.println(list);

        // 实验3获取元素
        List<? extends Number> data = integers;
        Number n1 = data.get(0); // 使用泛型上界类型接收
        Object n2 = data.get(0); // 使用泛型上界的付类型接收
//        Integer n3 = data.get(0); // 无法保证元素一定是Integer
//        Double n4 = data.get(0); // 无法保证元素一定是Double
        System.out.println(n1.getClass());
        System.out.println(n2.getClass());
        System.out.println(n1.intValue()); // 调用Number提供的方法
        System.out.println(n1.doubleValue()); // 调用Number提供的方法

        data = doubles; // 切换为Double列表
        Number n5 = data.get(0); // 依然可以用Number接收
        System.out.println(n5.getClass());
        System.out.println(n5.intValue());
        System.out.println(n5.doubleValue());

        // 实验4：实际业务场景
        List<Integer> scores = List.of(80, 90, 100);

        List<Double> weights = List.of(60.5, 70.5);

        System.out.println(sum(scores));  // 270.0，传入 Integer 列表
        System.out.println(sum(weights)); // 131.0，传入 Double 列表
//        sum(List.of("张三", "李四"));

        // 使用? extends Number
        Number result1 = getFirst(integers);

//        Integer result2 = getFirst(integers); // 返回类型为Number
        // 使用T extends Number
        Integer result3 = getFirstValue(integers); // ✅ T 推断为 Integer

        Double result4 = getFirstValue(doubles); // ✅ T 推断为 Double

        Number result5 = getFirstValue(numbers); // ✅ T 推断为 Number

    }
    // 使用通配符，返回上界类型Number
    static Number getFirst(List<? extends Number> list) {
        return list.get(0);
    }
    // 使用泛型参数，保留具体的元素类型T
    static <T extends Number> T getFirstValue(List<T> list) {
        return list.get(0);
    }
    static double sum(List<? extends Number> list) {
        double total = 0;
        for (Number item : list) {
            total += item.doubleValue();
        }
//        list.add(100); // 防止破坏调用者的列表类型
        return total;
    }
}
