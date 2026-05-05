package com.campus.articleservice.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

/**
 * 修改文章请求DTO
 */
@Data
public class UpdateArticleDTO {

    /**
     * 文章ID
     */
    @NotNull(message = "文章ID不能为空")
    private Long id;

    /**
     * 文章标题
     */
    @NotBlank(message = "文章标题不能为空")
    private String title;

    /**
     * 文章内容
     */
    @NotBlank(message = "文章内容不能为空")
    private String content;

    /**
     * 文章分类
     */
    @NotBlank(message = "文章分类不能为空")
    private String category;

    /**
     * 当前用户ID（用于校验权限）
     */
    @NotNull(message = "用户ID不能为空")
    private Long userId;

}
