package com.campus.commons.constant;

/**
 * 通用常量接口
 * 定义系统中通用的常量值
 */
public interface CommonConstant {

    /**
     * HTTP 请求头中 Token 的字段名
     */
    String AUTHORIZATION_HEADER = "Authorization";

    /**
     * Token 前缀
     * 完整格式：Bearer {token}
     */
    String TOKEN_PREFIX = "Bearer ";

    /**
     * 默认分页大小
     */
    Integer DEFAULT_PAGE_SIZE = 10;

    /**
     * 最大分页大小
     */
    Integer MAX_PAGE_SIZE = 100;

    /**
     * 是/true 的整数值
     */
    Integer YES = 1;

    /**
     * 否/false 的整数值
     */
    Integer NO = 0;

    /**
     * 逗号分隔符
     */
    String COMMA = ",";

    /**
     * 冒号分隔符
     */
    String COLON = ":";

}
