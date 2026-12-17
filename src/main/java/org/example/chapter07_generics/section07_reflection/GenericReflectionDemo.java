package org.example.chapter07_generics.section07_reflection;

public class GenericReflectionDemo {
    static void main() throws ReflectiveOperationException {
        User user = createInstance(User.class);
        user.login();

        Order order = createInstance(Order.class);
        order.pay();
    }

    static <T> T createInstance(Class<T> clazz) throws ReflectiveOperationException {
        return clazz.getDeclaredConstructor().newInstance();
    }

    static void println(Class<?> clazz) {
        System.out.println(clazz.getSimpleName());
    }
}

class User {
    public void login() {
        System.out.println("用户登录");
    }
}

class Order {
    public void pay() {
        System.out.println("订单支付");
    }
}