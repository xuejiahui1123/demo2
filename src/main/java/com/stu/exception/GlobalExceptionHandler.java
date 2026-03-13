package com.stu.exception;

import com.stu.common.Result;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

// 全局异常处理器，拦截所有@RestController的异常
@RestControllerAdvice
public class GlobalExceptionHandler {

    // 拦截算术异常（例如1/0）
    @ExceptionHandler(ArithmeticException.class)
    public Result<Object> handleArithmeticException(ArithmeticException e) {
        // 返回错误码+异常信息，不暴露堆栈
        return Result.error(500, "算术异常：" + e.getMessage());
    }

    // 拦截空指针异常
    @ExceptionHandler(NullPointerException.class)
    public Result<Object> handleNullPointerException(NullPointerException e) {
        return Result.error(500, "空指针异常：" + e.getMessage());
    }

    // 拦截所有全局异常（兜底，上面没拦截的都走这里）
    @ExceptionHandler(Exception.class)
    public Result<Object> handleGlobalException(Exception e) {
        return Result.error(500, "服务器内部错误：" + e.getMessage());
    }
}
