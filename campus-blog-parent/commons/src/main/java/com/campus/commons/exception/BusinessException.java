package com.campus.commons.exception;

import com.campus.commons.result.ResultCode;
import lombok.Getter;

/**
 * 自定义业务异常类
 * 用于处理业务逻辑中的异常情况
 */
@Getter
public class BusinessException extends RuntimeException {

    /**
     * 异常状态码
     */
    private final Integer code;

    /**
     * 构造函数 - 仅传入异常消息
     * 状态码默认为 FAIL(500)
     *
     * @param message 异常消息
     */
    public BusinessException(String message) {
        super(message);
        this.code = ResultCode.FAIL.getCode();
    }

    /**
     * 构造函数 - 传入状态码和异常消息
     *
     * @param code    状态码
     * @param message 异常消息
     */
    public BusinessException(Integer code, String message) {
        super(message);
        this.code = code;
    }

    /**
     * 构造函数 - 通过响应状态码枚举创建异常
     *
     * @param resultCode 响应状态码枚举
     */
    public BusinessException(ResultCode resultCode) {
        super(resultCode.getMessage());
        this.code = resultCode.getCode();
    }

}
