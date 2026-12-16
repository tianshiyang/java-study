package org.example.chapter07_generics.section03_write_generics;

public class ResultDemo<T> {
    static void main() {
        Result<String> username = Result.success("张三");

        Result<Integer> count = Result.success(100);

        Result<String> error = Result.fail("用户不存在");

        System.out.println(username.getData());
        System.out.println(count.getData() + 1);

        System.out.println(error.getCode());
        System.out.println(error.getMessage());
        System.out.println(error.getData());
    }
}
