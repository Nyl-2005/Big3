package com.campus.articleservice.vo;

import lombok.Data;

/**
 * 热门作者VO
 */
@Data
public class HotAuthorVO {

    /**
     * 用户ID
     */
    private Long userId;

    /**
     * 用户名
     */
    private String username;

    /**
     * 昵称
     */
    private String nickname;

    /**
     * 头像
     */
    private String avatar;

    /**
     * 文章数量
     */
    private Integer articleCount;

    /**
     * 粉丝数量
     */
    private Integer followerCount;

    /**
     * 被点赞总数
     */
    private Integer likeCount;

    /**
     * 个人简介
     */
    private String bio;

    /**
     * 排名（1-5）
     */
    private Integer rank;
}
