package com.campus.aiservice.service.impl;

import com.campus.aiservice.service.AiService;
import com.campus.aiservice.vo.ListResultVO;
import com.campus.aiservice.vo.TextResultVO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;

/**
 * AI 服务实现（模拟实现）
 */
@Slf4j
@Service
public class AiServiceImpl implements AiService {

    @Override
    public TextResultVO rewrite(String content) {
        log.info("AI 文本润色请求，内容长度：{}", content.length());
        // 模拟润色：添加优化标记
        String rewritten = "【优化版】" + content
                .replace("我觉得", "笔者认为")
                .replace("挺好的", "非常出色")
                .replace("很喜欢", "十分欣赏");
        return TextResultVO.builder().result(rewritten).build();
    }

    @Override
    public ListResultVO extractKeywords(String content) {
        log.info("AI 关键词提取请求，内容长度：{}", content.length());
        // 模拟关键词提取：取前几个词或常用词
        List<String> keywords = Arrays.asList(
                "校园", "博客", "技术", "分享", "学习", "教程"
        );
        return ListResultVO.builder().results(keywords).build();
    }

    @Override
    public TextResultVO generateSummary(String content) {
        log.info("AI 摘要生成请求，内容长度：{}", content.length());
        // 模拟摘要生成：截取前100字 + "..."
        String summary;
        if (content.length() > 100) {
            summary = content.substring(0, 100) + "...";
        } else {
            summary = content;
        }
        summary = "【文章摘要】" + summary;
        return TextResultVO.builder().result(summary).build();
    }

    @Override
    public ListResultVO suggestTitle(String content) {
        log.info("AI 标题优化请求，内容长度：{}", content.length());
        // 模拟标题建议
        List<String> titles = Arrays.asList(
                "校园博客入门指南",
                "如何打造高质量校园博客",
                "校园博客写作技巧分享",
                "校园博客从零开始学",
                "校园博客创作实战"
        );
        return ListResultVO.builder().results(titles).build();
    }

}
