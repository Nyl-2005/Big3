package com.campus.searchservice.controller;

import com.campus.commons.result.R;
import com.campus.searchservice.dto.AddArticleDTO;
import com.campus.searchservice.service.SearchService;
import com.campus.searchservice.vo.ArticleSearchVO;
import com.campus.searchservice.vo.PageResultVO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

/**
 * 搜索控制器
 */
@Tag(name = "搜索管理", description = "文章搜索、索引管理")
@RestController
@RequestMapping("/search")
@RequiredArgsConstructor
public class SearchController {

    private final SearchService searchService;

    /**
     * 添加文章索引
     */
    @Operation(summary = "添加文章索引")
    @PostMapping("/add")
    public R<Void> addArticle(@Valid @RequestBody AddArticleDTO addArticleDTO) {
        searchService.addArticle(addArticleDTO);
        return R.ok();
    }

    /**
     * 删除文章索引
     */
    @Operation(summary = "删除文章索引")
    @DeleteMapping("/delete/{id}")
    public R<Void> deleteArticle(@PathVariable Long id) {
        searchService.deleteArticle(id);
        return R.ok();
    }

    /**
     * 关键词搜索（标题+内容）
     */
    @Operation(summary = "关键词搜索（标题+内容）")
    @GetMapping("/search")
    public R<PageResultVO<ArticleSearchVO>> searchByKeyword(
            @RequestParam String keyword,
            @RequestParam(defaultValue = "1") int current,
            @RequestParam(defaultValue = "10") int size) {
        PageResultVO<ArticleSearchVO> result = searchService.searchByKeyword(keyword, current, size);
        return R.ok(result);
    }

    /**
     * 按分类搜索
     */
    @Operation(summary = "按分类搜索")
    @GetMapping("/category")
    public R<PageResultVO<ArticleSearchVO>> searchByCategory(
            @RequestParam String category,
            @RequestParam(defaultValue = "1") int current,
            @RequestParam(defaultValue = "10") int size) {
        PageResultVO<ArticleSearchVO> result = searchService.searchByCategory(category, current, size);
        return R.ok(result);
    }

}
