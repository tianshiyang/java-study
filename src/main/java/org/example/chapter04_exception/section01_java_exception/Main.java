package org.example.chapter04_exception.section01_java_exception;

import java.io.UnsupportedEncodingException;

public class Main {
    static void main() {
        byte[] sb = toGBK("中文");
    }

    static byte[] toGBK(String s) {
        try {
            return s.getBytes("GBK");
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
            return s.getBytes(); // 尝试使用默认编码
        }
    }
}
