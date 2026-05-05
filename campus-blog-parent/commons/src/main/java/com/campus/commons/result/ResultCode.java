package com.campus.commons.result;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 响应状态码枚举
 * 定义系统中所有的响应状态码和对应的消息
 */
@Getter
@AllArgsConstructor
public enum ResultCode {

    /**
     * 通用状态码
     */
    SUCCESS(200, "操作成功"),
    FAIL(500, "操作失败"),

    /**
     * HTTP状态码
     */
    PARAM_ERROR(400, "参数错误"),
    UNAUTHORIZED(401, "未授权"),
    FORBIDDEN(403, "禁止访问"),
    NOT_FOUND(404, "资源不存在"),

    /**
     * 业务状态码 - 用户相关 (1000-1999)
     */
    USER_NOT_EXIST(1001, "用户不存在"),
    USER_ALREADY_EXIST(1002, "用户已存在"),
    PASSWORD_ERROR(1003, "密码错误"),
    TOKEN_INVALID(1004, "Token无效"),
    TOKEN_EXPIRED(1005, "Token已过期"),
    USER_ACCOUNT_DISABLED(1006, "账号已被禁用"),
    ;

    /**
     * 状态码
     */
    private final Integer code;

    /**
     * 状态消息
     */
    private final String message;

}
