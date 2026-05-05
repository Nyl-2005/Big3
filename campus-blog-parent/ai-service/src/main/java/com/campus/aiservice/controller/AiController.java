package com.campus.aiservice.controller;

import com.campus.aiservice.dto.AiRequestDTO;
import com.campus.aiservice.service.AiService;
import com.campus.aiservice.vo.ListResultVO;
import com.campus.aiservice.vo.TextResultVO;
import com.campus.commons.result.R;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

/**
 * AI 控制器
 */
@Tag(name = "AI 辅助创作", description = "文本润色、关键词提取、摘要生成、标题优化")
@RestController
@RequestMapping("/ai")
@RequiredArgsConstructor
public class AiController {

    private final AiService aiService;

    /**
     * AI 文本润色
     */
    @Operation(summary = "文本润色")
    @PostMapping("/rewrite")
    public R<TextResultVO> rewrite(@Valid @RequestBody AiRequestDTO request) {
        TextResultVO result = aiService.rewrite(request.getContent());
        return R.ok(result);
    }

    /**
     * 关键词提取
     */
    @Operation(summary = "关键词提取")
    @PostMapping("/keywords")
    public R<ListResultVO> extractKeywords(@Valid @RequestBody AiRequestDTO request) {
        ListResultVO result = aiService.extractKeywords(request.getContent());
        return R.ok(result);
    }

    /**
     * 文章摘要生成
     */
    @Operation(summary = "文章摘要生成")
    @PostMapping("/summary")
    public R<TextResultVO> generateSummary(@Valid @RequestBody AiRequestDTO request) {
        TextResultVO result = aiService.generateSummary(request.getContent());
        return R.ok(result);
    }

    /**
     * 标题优化建议
     */
    @Operation(summary = "标题优化建议")
    @PostMapping("/title")
    public R<ListResultVO> suggestTitle(@Valid @RequestBody AiRequestDTO request) {
        ListResultVO result = aiService.suggestTitle(request.getContent());
        return R.ok(result);
    }

}
