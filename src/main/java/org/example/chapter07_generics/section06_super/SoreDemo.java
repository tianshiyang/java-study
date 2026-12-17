package org.example.chapter07_generics.section06_super;


import java.util.ArrayList;
import java.util.List;

public class SoreDemo {
    static void main() {
        List<Integer> scores = new ArrayList<>();
        scores.add(80);
        scores.add(90);
        scores.add(100);

        List<Number> results = new ArrayList<>();

        calculate(scores, results);
        System.out.println(results);

        List<Double> doubleScores = List.of(80.5, 90.5, 99.0);
        results.clear();

        calculate(doubleScores, results);
        System.out.println(results);

        List<Object> report = new ArrayList<>();
        report.add("数学成绩统计");
        calculate(scores, report);
        System.out.println(report);


        List<Integer> integers = new ArrayList<>(List.of(10, 20));
        List<Double> doubles = new ArrayList<>(List.of(1.5, 2.5));
        List<Number> numbers = new ArrayList<>(List.of(10, 2.5));
        List<Object> objects = new ArrayList<>();
        calculate(integers, numbers);
        calculate(doubles, objects);
        calculate(numbers, objects);

//        calculate(objects, numbers);
//        calculate(integers, integers);
//        calculate(doubles, doubles);
    }

    // 统计总分和平均分
    static void calculate(List<? extends Number> source, List<? super Number> target) {
        double total = 0;
        for (Number score : source) {
            total += score.doubleValue();
        }

        double average = total / source.size();

        target.add(total);
        target.add(average);

//        target.add("Hello"); // target 可能是 Number 列表
//        Number n = target.get(0); // ❌ target 可能是 Object 列表，里面可能有字符串
    }
}
