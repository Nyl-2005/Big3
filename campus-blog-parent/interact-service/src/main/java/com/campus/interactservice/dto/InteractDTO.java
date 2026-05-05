package com.campus.interactservice.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

/**
 * 互动请求DTO
 */
@Data
public class InteractDTO {

    /**
     * 文章ID
     */
    @NotNull(message = "文章ID不能为空")
    private Long articleId;

    /**
     * 用户ID
     */
    @NotNull(message = "用户ID不能为空")
    private Long userId;

}
