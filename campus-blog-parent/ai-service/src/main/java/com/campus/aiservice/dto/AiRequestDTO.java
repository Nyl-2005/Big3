package com.campus.aiservice.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

/**
 * AI 请求 DTO
 */
@Data
public class AiRequestDTO {

    /**
     * 文本内容
     */
    @NotBlank(message = "内容不能为空")
    private String content;

}
