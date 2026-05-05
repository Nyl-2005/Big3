package com.campus.interactservice.vo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 互动文章VO
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InteractArticleVO {

    /**
     * ID
     */
    private Long id;

    /**
     * 文章ID
     */
    private Long articleId;

    /**
     * 用户ID
     */
    private Long userId;

}
