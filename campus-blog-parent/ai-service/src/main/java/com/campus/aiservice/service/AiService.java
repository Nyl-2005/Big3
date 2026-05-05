package com.campus.aiservice.service;

import com.campus.aiservice.vo.ListResultVO;
import com.campus.aiservice.vo.TextResultVO;

/**
 * AI 服务接口
 */
public interface AiService {

    /**
     * 文本润色
     *
     * @param content 原始文本
     * @return 优化后的文本
     */
    TextResultVO rewrite(String content);

    /**
     * 关键词提取
     *
     * @param content 原始文本
     * @return 关键词列表
     */
    ListResultVO extractKeywords(String content);

    /**
     * 文章摘要生成
     *
     * @param content 原始文本
     * @return 摘要
     */
    TextResultVO generateSummary(String content);

    /**
     * 标题优化建议
     *
     * @param content 原始文本
     * @return 标题建议列表
     */
    ListResultVO suggestTitle(String content);

}
