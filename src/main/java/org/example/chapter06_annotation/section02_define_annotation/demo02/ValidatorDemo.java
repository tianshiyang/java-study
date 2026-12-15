package org.example.chapter06_annotation.section02_define_annotation.demo02;

public class ValidatorDemo {
    static void main() throws IllegalAccessException {
        RegisterRequest request = new RegisterRequest();
        request.username = "Tom";
        request.password = "123456";
        request.age = 20;

        try {
            Validator.validate(request);
            System.out.println("参数校验通过，可以注册");
        } catch (IllegalArgumentException e) {
            System.out.println("注册失败：" + e.getMessage());
        }
    }
}
