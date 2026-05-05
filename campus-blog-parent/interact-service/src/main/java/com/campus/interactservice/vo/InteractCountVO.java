package com.campus.interactservice.vo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 互动数量VO
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InteractCountVO {

    /**
     * 数量
     */
    private Long count;

}
