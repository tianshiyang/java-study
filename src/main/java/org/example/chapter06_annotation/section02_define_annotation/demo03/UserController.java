package org.example.chapter06_annotation.section02_define_annotation.demo03;

public class UserController {

    @Get("/users/list")
    public void getUsers() {
        System.out.println("获取用户列表");
    }

    @Get("/users/detail")
    public void getUserDetail() {
        System.out.println("获取用户详情");
    }

    @Get("/user/count")
    public void getUserCount() {
        System.out.println("用户总数：100");
    }

    public void otherMethod() {
        System.out.println("普通方法");
    }
}
