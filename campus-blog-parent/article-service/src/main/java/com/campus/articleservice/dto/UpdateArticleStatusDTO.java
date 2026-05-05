package com.campus.articleservice.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

/**
 * 更新文章状态DTO
 */
@Data
public class UpdateArticleStatusDTO {

    /**
     * 文章ID
     */
    @NotNull(message = "文章ID不能为空")
    private Long articleId;

    /**
     * 状态：0-草稿，1-已发布，2-已下架
     */
    @NotNull(message = "状态不能为空")
    private Integer status;

    /**
     * 操作说明
     */
    private String remark;
}
