package org.example.chapter06_annotation.section02_define_annotation.demo03;

public class RouterDemo {

    static void main() throws ReflectiveOperationException {

        UserController controller = new UserController();

        Router.dispatch(controller, "/users/list");

        Router.dispatch(controller, "/users/detail");

        Router.dispatch(controller, "/users/count");

        Router.dispatch(controller, "/xxx");
    }
}
