package org.example.chapter14_threading.section01_basic;

class MyThread extends Thread {
    @Override
    public void run() {
        System.out.println("当前线程" + Thread.currentThread().getName());
    }
}

public class ThreadDemo {
    static void main() throws InterruptedException {
        // // 1. 获取正在执行代码的线程
        // Thread current = Thread.currentThread();
        //
        // // 2. 获取线程名称
        // System.out.println(current.getName());
        //
        // // 3. 获取线程id
        // System.out.println(current.threadId());
        //
        // // 4. 获取线程状态
        // System.out.println(current.getState());
        //
        // // 5. 创建线程对象
        // MyThread thread = new MyThread();
        // // 6. 设置线程名称
        // thread.setName("my-thread");
        // // 7. 启动线程
        // thread.start();
        //
        // // 8.定义一个发送短信的任务
        // // Runnable task = () -> {
        // //     System.out.println("发送短信" + Thread.currentThread().getName());
        // // };
        // // Thread smsThread = new Thread(task, "sms-thread");
        //
        // // 9. 创建线程，并指定任务和线程名称
        // Thread smsThread = new Thread(() -> {
        //     System.out.println("发送短信" + Thread.currentThread().getName());
        // }, "sms-thread");
        //
        // // 10.启动线程
        // smsThread.start();

        // Runnable task = () -> {
        //     System.out.println("发送通知" + Thread.currentThread().getName());
        // };
        // Thread worker = new Thread(task, "notify-1");
        // System.out.println("订单已保存：" + Thread.currentThread().getName());
        //
        // worker.run();
        // // worker.start();
        //
        // System.out.println("返回订单号：" + Thread.currentThread().getName());

        // 15. sleep
        // System.out.println("开始执行" + Thread.currentThread().getName());
        // Thread.sleep(2000);
        // System.out.println("执行结束" + Thread.currentThread().getName());

        // 16/模拟异步发短信
        Thread smsThread = new Thread(() -> {
            System.out.println("开始发送短信" + Thread.currentThread().getName());
            try {
                Thread.sleep(3000); // 暂停当前正在执行这行代码的线程，在这里是sms-thread
                System.out.println("当前线程" + Thread.currentThread().getName());
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
            System.out.println("短信发送成功");
        }, "sms-thread");


        System.out.println("订单保存成功");

        smsThread.start();
        smsThread.join();  // 当前线程（main）等待 smsThread 执行结束

        System.out.println("返回订单号");
    }
}
