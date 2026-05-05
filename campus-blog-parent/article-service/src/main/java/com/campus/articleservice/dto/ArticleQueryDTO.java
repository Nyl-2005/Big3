package com.campus.articleservice.dto;

import lombok.Data;

/**
 * 文章查询DTO
 */
@Data
public class ArticleQueryDTO {

    /**
     * 关键词（标题或内容搜索）
     */
    private String keyword;

    /**
     * 分类ID
     */
    private Long categoryId;

    /**
     * 标签ID
     */
    private Long tagId;

    /**
     * 作者用户ID
     */
    private Long userId;

    /**
     * 状态：0-草稿，1-已发布，2-已下架
     */
    private Integer status;

    /**
     * 是否只查询自己的文章
     */
    private Boolean onlyMy = false;

    /**
     * 页码
     */
    private Integer pageNum = 1;

    /**
     * 每页数量
     */
    private Integer pageSize = 10;
}
