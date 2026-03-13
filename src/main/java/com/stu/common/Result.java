package com.stu.common;

// 泛型类，T表示data的任意数据类型
public class Result<T> {
    // 状态码：200=成功，500=服务器错误，400=参数错误等
    private Integer code;
    // 提示信息
    private String msg;
    // 核心返回数据
    private T data;

    // 私有构造，避免外部直接new，只通过静态方法调用
    private Result() {}
    private Result(Integer code, String msg, T data) {
        this.code = code;
        this.msg = msg;
        this.data = data;
    }

    // 成功响应：无数据返回
    public static <T> Result<T> success() {
        return new Result<>(200, "操作成功", null);
    }

    // 成功响应：有数据返回
    public static <T> Result<T> success(T data) {
        return new Result<>(200, "操作成功", data);
    }

    // 成功响应：自定义提示信息+数据
    public static <T> Result<T> success(String msg, T data) {
        return new Result<>(200, msg, data);
    }

    // 错误响应：自定义状态码+提示信息
    public static <T> Result<T> error(Integer code, String msg) {
        return new Result<>(code, msg, null);
    }

    // 错误响应：默认500服务器错误
    public static <T> Result<T> error(String msg) {
        return new Result<>(500, msg, null);
    }

    // 生成getter/setter（必须，否则JSON序列化失败）
    public Integer getCode() {
        return code;
    }

    public void setCode(Integer code) {
        this.code = code;
    }

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }
}
