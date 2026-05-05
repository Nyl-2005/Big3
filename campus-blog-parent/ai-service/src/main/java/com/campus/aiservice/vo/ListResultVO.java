package com.campus.aiservice.vo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * 列表结果 VO
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ListResultVO {

    /**
     * 结果列表
     */
    private List<String> results;

}
