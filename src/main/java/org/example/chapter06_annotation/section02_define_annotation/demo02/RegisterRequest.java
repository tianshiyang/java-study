package org.example.chapter06_annotation.section02_define_annotation.demo02;

public class RegisterRequest {
    @Range(min=3, max=10, message="用户名长度必须在3到10之间")
    public String username;

    @Range(
            min = 6,
            max = 20,
            message = "密码长度必须在6到20之间"
    )
    public String password;

    @Range(
            min = 18,
            max = 60,
            message = "年龄必须在18到60之间"
    )
    public int age;

    public String remark;
}
