package org.example.chapter06_annotation.section02_define_annotation.demo03;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public class Router {
    public static void dispatch(Object controller, String path)
        throws InvocationTargetException, IllegalAccessException {
        // 获取当前控制器所属的类
        Class<?> clazz = controller.getClass();
        // 获取当前类声明的所有方法
        Method[] methods = clazz.getDeclaredMethods();

        for (Method method : methods) {
            // 获取方法上的Get注解
            Get get = method.getAnnotation(Get.class);

            // 跳过没有配置路由的方法
            if (get == null) {
                continue;
            }

            // 判断请求路径是否匹配
            if (get.value().equals(path)) {
                method.invoke(controller);
                return;
            }
        }
        System.out.println("404,路由不存在");
    }
}
