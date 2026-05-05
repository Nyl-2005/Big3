package com.campus.articleservice.vo;

import lombok.Data;

/**
 * 热门文章VO（用于排行榜）
 */
@Data
public class HotArticleVO {

    /**
     * 文章ID
     */
    private Long articleId;

    /**
     * 文章标题
     */
    private String title;

    /**
     * 文章摘要
     */
    private String summary;

    /**
     * 封面图
     */
    private String cover;

    /**
     * 发布者用户ID
     */
    private Long userId;

    /**
     * 发布者昵称
     */
    private String nickname;

    /**
     * 发布者头像
     */
    private String avatar;

    /**
     * 浏览量
     */
    private Integer viewCount;

    /**
     * 点赞数
     */
    private Integer likeCount;

    /**
     * 评论数
     */
    private Integer commentCount;

    /**
     * 发布时间（格式化）
     */
    private String publishTime;

    /**
     * 排名（1-10）
     */
    private Integer rank;

    /**
     * 热度分数
     */
    private Long hotScore;
}
