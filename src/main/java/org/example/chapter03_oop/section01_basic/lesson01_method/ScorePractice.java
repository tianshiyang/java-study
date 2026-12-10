package org.example.chapter03_oop.section01_basic.lesson01_method;

import java.util.Arrays;

public class ScorePractice {
    public static void main(String[] args) {
        StudentScore studentScore = new StudentScore();
        System.out.println("初始成绩：" + Arrays.toString(studentScore.getNumbers()));

        try {
            System.out.println("录入 0、59、60、100：" + studentScore.replaceScores(0, 59, 60, 100));
            System.out.println("当前成绩：" + Arrays.toString(studentScore.getNumbers()));
            System.out.println("及格次数：" + studentScore.getPassingCount());
        } catch (IndexOutOfBoundsException e) {
            System.out.println("录入四个成绩时抛出异常：" + e);
        }

        int[] input = {59, 60, 100};
        System.out.println("录入 59、60、100：" + studentScore.replaceScores(input));
        System.out.println("及格次数：" + studentScore.getPassingCount());

        input[0] = -1;
        System.out.println("修改输入数组后：" + Arrays.toString(studentScore.getNumbers()));

        int[] result = studentScore.getNumbers();
        result[0] = -1;
        System.out.println("修改查询结果后：" + Arrays.toString(studentScore.getNumbers()));

        studentScore.replaceScores(59, 60, 100);
        System.out.println("提交 80、-1：" + studentScore.replaceScores(80, -1));
        System.out.println("当前成绩：" + Arrays.toString(studentScore.getNumbers()));

        studentScore.replaceScores(59, 60, 100);
        System.out.println("提交 80、101：" + studentScore.replaceScores(80, 101));
        System.out.println("当前成绩：" + Arrays.toString(studentScore.getNumbers()));

        studentScore.replaceScores(59, 60, 100);
        try {
            System.out.println("提交 null：" + studentScore.replaceScores((int[]) null));
        } catch (NullPointerException e) {
            System.out.println("提交 null 时抛出异常：" + e);
        }
        System.out.println("当前成绩：" + Arrays.toString(studentScore.getNumbers()));

        System.out.println("录入 70、50：" + studentScore.replaceScores(70, 50));
        System.out.println("当前成绩：" + Arrays.toString(studentScore.getNumbers()));
        System.out.println("及格次数：" + studentScore.getPassingCount());

        System.out.println("清空成绩：" + studentScore.replaceScores());
        System.out.println("当前成绩：" + Arrays.toString(studentScore.getNumbers()));
        System.out.println("及格次数：" + studentScore.getPassingCount());
    }
}
