package com.yhj.user_center.utils;

import java.io.Serializable;

/**
 * 通用返回对象
 */
public class Result<T> implements Serializable {
    private static final long serialVersionUID = 1L;

    // 状态码
    private long code;
    // 提示信息
    private String message;
    // 封装数据
    private T data;

    // 私有化构造方法，强制使用提供的静态工厂方法
    private Result() {
    }

    private Result(long code, String message, T data) {
        this.code = code;
        this.message = message;
        this.data = data;
    }

    // ================= 成功返回的静态方法 =================

    /**
     * 成功返回结果 (带数据)
     */
    public static <T> Result<T> success(T data) {
        return new Result<>(ResultCode.SUCCESS.getCode(), ResultCode.SUCCESS.getMessage(), data);
    }

    /**
     * 成功返回结果 (带数据和自定义提示)
     */
    public static <T> Result<T> success(T data, String message) {
        return new Result<>(ResultCode.SUCCESS.getCode(), message, data);
    }

    // ================= 失败返回的静态方法 =================

    /**
     * 失败返回结果 (使用默认失败枚举)
     */
    public static <T> Result<T> error() {
        return new Result<>(ResultCode.FAILED.getCode(), ResultCode.FAILED.getMessage(), null);
    }

    /**
     * 失败返回结果 (自定义错误提示)
     */
    public static <T> Result<T> error(String message) {
        return new Result<>(ResultCode.FAILED.getCode(), message, null);
    }

    /**
     * 失败返回结果 (使用特定错误码和提示)
     */
    public static <T> Result<T> error(long code, String message) {
        return new Result<>(code, message, null);
    }

    // 省略 getter 和 setter 方法 (实际开发中建议加上 @Data 注解由 Lombok 自动生成)
    public long getCode() { return code; }
    public void setCode(long code) { this.code = code; }
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
    public T getData() { return data; }
    public void setData(T data) { this.data = data; }
}