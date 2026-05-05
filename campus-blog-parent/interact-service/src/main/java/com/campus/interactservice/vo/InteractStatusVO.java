package com.campus.interactservice.vo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 互动状态VO
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InteractStatusVO {

    /**
     * 是否点赞/收藏
     */
    private Boolean isInteract;

}
