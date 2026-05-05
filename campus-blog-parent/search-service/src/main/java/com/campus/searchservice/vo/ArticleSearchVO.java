package com.campus.searchservice.vo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * 文章搜索结果VO
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ArticleSearchVO {

    /**
     * 文章ID
     */
    private Long id;

    /**
     * 文章标题（高亮）
     */
    private String title;

    /**
     * 文章内容（高亮）
     */
    private String content;

    /**
     * 文章分类
     */
    private String category;

    /**
     * 用户ID
     */
    private Long userId;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

}
