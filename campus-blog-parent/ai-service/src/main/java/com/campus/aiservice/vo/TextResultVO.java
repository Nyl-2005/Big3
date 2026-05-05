package com.campus.aiservice.vo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 文本结果 VO（单条返回）
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TextResultVO {

    /**
     * 结果文本
     */
    private String result;

}
