package com.campus.articleservice.controller;

import com.campus.articleservice.dto.ArticleQueryDTO;
import com.campus.articleservice.dto.PublishArticleDTO;
import com.campus.articleservice.dto.UpdateArticleStatusDTO;
import com.campus.articleservice.service.ArticleService;
import com.campus.articleservice.vo.ArticleVO;
import com.campus.articleservice.vo.CategoryVO;
import com.campus.articleservice.vo.HotArticleVO;
import com.campus.articleservice.vo.HotAuthorVO;
import com.campus.articleservice.vo.PageResult;
import com.campus.commons.result.R;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 文章控制器
 */
@RestController
@RequestMapping("/article")
@RequiredArgsConstructor
public class ArticleController {

    private final ArticleService articleService;

    /**
     * 发布/保存文章
     */
    @PostMapping("/publish")
    public R<Map<String, Long>> publish(@Valid @RequestBody PublishArticleDTO dto,
                                        @RequestHeader(required = false) Long userId) {
        Long articleId = articleService.publish(dto, userId);
        Map<String, Long> result = new HashMap<>();
        result.put("articleId", articleId);
        return R.ok(result);
    }

    /**
     * 更新文章状态（上下架）
     */
    @PutMapping("/status")
    public R<Void> updateStatus(@Valid @RequestBody UpdateArticleStatusDTO dto,
                                 @RequestHeader(required = false) Long userId) {
        articleService.updateStatus(dto, userId);
        return R.ok();
    }

    /**
     * 删除文章
     */
    @DeleteMapping("/delete/{id}")
    public R<Void> delete(@PathVariable Long id,
                          @RequestHeader(required = false) Long userId) {
        articleService.delete(id, userId);
        return R.ok();
    }

    /**
     * 获取文章详情
     */
    @GetMapping("/detail/{id}")
    public R<ArticleVO> getDetail(@PathVariable Long id,
                                  @RequestHeader(required = false) Long userId) {
        ArticleVO vo = articleService.getDetail(id, userId);
        return R.ok(vo);
    }

    /**
     * 文章列表（分页）
     */
    @GetMapping("/list")
    public R<PageResult<ArticleVO>> list(ArticleQueryDTO query,
                                         @RequestHeader(required = false) Long userId) {
        PageResult<ArticleVO> pageResult = articleService.list(query, userId);
        return R.ok(pageResult);
    }

    /**
     * 获取分类列表
     */
    @GetMapping("/categories")
    public R<List<CategoryVO>> getCategories() {
        List<CategoryVO> list = articleService.getCategoryList();
        return R.ok(list);
    }

    /**
     * 获取热门标签
     */
    @GetMapping("/hot-tags")
    public R<List<String>> getHotTags(@RequestParam(defaultValue = "20") Integer limit) {
        List<String> tags = articleService.getHotTags(limit);
        return R.ok(tags);
    }

    /**
     * 增加浏览量
     */
    @PostMapping("/view/{id}")
    public R<Void> incrementViewCount(@PathVariable Long id) {
        articleService.incrementViewCount(id);
        return R.ok();
    }

    // ==================== 首页相关接口 ====================

    /**
     * 获取推荐文章
     */
    @GetMapping("/home/recommend")
    public R<List<ArticleVO>> getRecommendArticles(@RequestParam(defaultValue = "10") Integer limit) {
        List<ArticleVO> articles = articleService.getRecommendArticles(limit);
        return R.ok(articles);
    }

    /**
     * 获取热门作者榜
     */
    @GetMapping("/home/hot-authors")
    public R<List<HotAuthorVO>> getHotAuthors(@RequestParam(defaultValue = "5") Integer limit) {
        List<HotAuthorVO> authors = articleService.getHotAuthors(limit);
        return R.ok(authors);
    }

    /**
     * 获取热门文章排行
     */
    @GetMapping("/home/hot-articles")
    public R<List<HotArticleVO>> getHotArticles(@RequestParam(defaultValue = "10") Integer limit) {
        List<HotArticleVO> articles = articleService.getHotArticles(limit);
        return R.ok(articles);
    }
}
