package com.campus.commons.result;

import lombok.Data;

import java.io.Serializable;

/**
 * 统一响应结果封装类
 * 用于封装后端返回给前端的统一数据格式
 *
 * @param <T> 返回数据的类型
 */
@Data
public class R<T> implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 响应状态码
     */
    private Integer code;

    /**
     * 响应消息
     */
    private String message;

    /**
     * 响应数据
     */
    private T data;

    /**
     * 成功响应（无数据）
     *
     * @param <T> 数据类型
     * @return 统一响应结果
     */
    public static <T> R<T> ok() {
        return restResult(null, ResultCode.SUCCESS.getCode(), ResultCode.SUCCESS.getMessage());
    }

    /**
     * 成功响应（带数据）
     *
     * @param data 返回的数据
     * @param <T>  数据类型
     * @return 统一响应结果
     */
    public static <T> R<T> ok(T data) {
        return restResult(data, ResultCode.SUCCESS.getCode(), ResultCode.SUCCESS.getMessage());
    }

    /**
     * 成功响应（自定义消息+数据）
     *
     * @param message 自定义消息
     * @param data    返回的数据
     * @param <T>     数据类型
     * @return 统一响应结果
     */
    public static <T> R<T> ok(String message, T data) {
        return restResult(data, ResultCode.SUCCESS.getCode(), message);
    }

    /**
     * 失败响应（默认消息）
     *
     * @param <T> 数据类型
     * @return 统一响应结果
     */
    public static <T> R<T> fail() {
        return restResult(null, ResultCode.FAIL.getCode(), ResultCode.FAIL.getMessage());
    }

    /**
     * 失败响应（自定义消息）
     *
     * @param message 失败消息
     * @param <T>     数据类型
     * @return 统一响应结果
     */
    public static <T> R<T> fail(String message) {
        return restResult(null, ResultCode.FAIL.getCode(), message);
    }

    /**
     * 失败响应（自定义状态码+消息）
     *
     * @param code    状态码
     * @param message 失败消息
     * @param <T>     数据类型
     * @return 统一响应结果
     */
    public static <T> R<T> fail(Integer code, String message) {
        return restResult(null, code, message);
    }

    /**
     * 失败响应（通过枚举）
     *
     * @param resultCode 响应状态码枚举
     * @param <T>        数据类型
     * @return 统一响应结果
     */
    public static <T> R<T> fail(ResultCode resultCode) {
        return restResult(null, resultCode.getCode(), resultCode.getMessage());
    }

    /**
     * 构建响应结果的私有方法
     *
     * @param data    数据
     * @param code    状态码
     * @param message 消息
     * @param <T>     数据类型
     * @return 统一响应结果
     */
    private static <T> R<T> restResult(T data, Integer code, String message) {
        R<T> r = new R<>();
        r.setCode(code);
        r.setData(data);
        r.setMessage(message);
        return r;
    }

}
