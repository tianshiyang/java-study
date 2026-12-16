package org.example.chapter07_generics.section03_write_generics;
public class Result<T> {

    private final int code;
    private final T data;
    private final String message;

    private Result(int code, T data, String message) {
        this.code = code;
        this.data = data;
        this.message = message;
    }

    public int getCode() {
        return code;
    }

    public T getData() {
        return data;
    }

    public String getMessage() {
        return message;
    }

    public static <T> Result<T> success(T data) {
        return new Result<>(200, data, "操作成功");
    }

    public static <T> Result<T> fail(String message) {
        return new Result<>(500, null, message);
    }
}