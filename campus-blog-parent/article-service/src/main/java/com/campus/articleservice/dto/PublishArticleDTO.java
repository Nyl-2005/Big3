package com.campus.articleservice.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.util.List;

/**
 * 发布文章DTO
 */
@Data
public class PublishArticleDTO {

    /**
     * 文章ID（编辑时传）
     */
    private Long id;

    /**
     * 文章标题
     */
    @NotBlank(message = "文章标题不能为空")
    @Size(max = 200, message = "文章标题不能超过200个字符")
    private String title;

    /**
     * 文章摘要
     */
    @Size(max = 500, message = "文章摘要不能超过500个字符")
    private String summary;

    /**
     * 文章内容
     */
    @NotBlank(message = "文章内容不能为空")
    private String content;

    /**
     * 内容类型：HTML-Markdown
     */
    private String contentType = "HTML";

    /**
     * 封面图
     */
    private String cover;

    /**
     * 分类ID
     */
    @NotNull(message = "分类不能为空")
    private Long categoryId;

    /**
     * 标签ID列表
     */
    private List<Long> tagIds;

    /**
     * 是否立即发布：0-保存草稿，1-立即发布
     */
    @NotNull(message = "发布状态不能为空")
    private Integer publishNow = 0;

    /**
     * 编辑说明
     */
    @Size(max = 200, message = "编辑说明不能超过200个字符")
    private String editMessage;
}
