package com.campus.commons.constant;

/**
 * Redis 常量接口
 * 定义系统中所有 Redis Key 的前缀和过期时间
 */
public interface RedisConstant {

    /**
     * 用户 Token 缓存 Key 前缀
     * 完整 Key 格式：user:token:{userId}
     */
    String USER_TOKEN_KEY = "user:token:";

    /**
     * 用户 Token 过期时间（秒）
     * 默认 7 天
     */
    Long USER_TOKEN_EXPIRE = 7 * 24 * 60 * 60L;

    /**
     * 文章阅读量 Key 前缀
     * 完整 Key 格式：article:view:{articleId}
     */
    String ARTICLE_VIEW_KEY = "article:view:";

    /**
     * 文章点赞 Key 前缀
     * 完整 Key 格式：article:like:{articleId}
     */
    String ARTICLE_LIKE_KEY = "article:like:";

    /**
     * 文章收藏 Key 前缀
     * 完整 Key 格式：article:collect:{articleId}
     */
    String ARTICLE_COLLECT_KEY = "article:collect:";

    /**
     * 热门文章 Key
     */
    String HOT_ARTICLE_KEY = "hot:article";

    /**
     * 文章详情缓存 Key 前缀
     */
    String ARTICLE_DETAIL_KEY = "article:detail:";

    /**
     * 文章详情缓存过期时间（秒）
     * 1 小时
     */
    Long ARTICLE_DETAIL_EXPIRE = 60 * 60L;

    /**
     * 分布式锁 Key 前缀
     */
    String LOCK_KEY = "lock:";

    /**
     * 协同编辑锁 Key 前缀
     */
    String COLLABORATE_EDIT_LOCK_KEY = "lock:collaborate:edit:";

    /**
     * 协同编辑锁过期时间（秒）
     * 5 分钟
     */
    Long COLLABORATE_EDIT_LOCK_EXPIRE = 5 * 60L;

    /**
     * 用户信息缓存 Key 前缀
     */
    String USER_INFO_KEY = "user:info:";

    /**
     * 用户信息缓存过期时间（秒）
     * 30 分钟
     */
    Long USER_INFO_EXPIRE = 30 * 60L;

}
