package com.campus.interactservice.controller;

import com.campus.interactservice.dto.InteractDTO;
import com.campus.interactservice.service.InteractService;
import com.campus.interactservice.vo.InteractArticleVO;
import com.campus.interactservice.vo.InteractCountVO;
import com.campus.interactservice.vo.InteractStatusVO;
import com.campus.commons.result.R;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 互动控制器
 */
@Tag(name = "互动管理", description = "点赞、收藏、查看互动信息")
@RestController
@RequestMapping("/interact")
@RequiredArgsConstructor
public class InteractController {

    private final InteractService interactService;

    /**
     * 文章点赞/取消点赞
     */
    @Operation(summary = "文章点赞/取消点赞")
    @PostMapping("/like")
    public R<Void> like(@Valid @RequestBody InteractDTO interactDTO) {
        interactService.like(interactDTO);
        return R.ok();
    }

    /**
     * 文章收藏/取消收藏
     */
    @Operation(summary = "文章收藏/取消收藏")
    @PostMapping("/collect")
    public R<Void> collect(@Valid @RequestBody InteractDTO interactDTO) {
        interactService.collect(interactDTO);
        return R.ok();
    }

    /**
     * 获取文章点赞数量
     */
    @Operation(summary = "获取文章点赞数量")
    @GetMapping("/like/count/{articleId}")
    public R<InteractCountVO> getLikeCount(@PathVariable Long articleId) {
        InteractCountVO countVO = interactService.getLikeCount(articleId);
        return R.ok(countVO);
    }

    /**
     * 获取文章收藏数量
     */
    @Operation(summary = "获取文章收藏数量")
    @GetMapping("/collect/count/{articleId}")
    public R<InteractCountVO> getCollectCount(@PathVariable Long articleId) {
        InteractCountVO countVO = interactService.getCollectCount(articleId);
        return R.ok(countVO);
    }

    /**
     * 判断当前用户是否点赞
     */
    @Operation(summary = "判断当前用户是否点赞")
    @GetMapping("/like/isLike")
    public R<InteractStatusVO> isLike(@RequestParam Long articleId, @RequestParam Long userId) {
        InteractStatusVO statusVO = interactService.isLike(articleId, userId);
        return R.ok(statusVO);
    }

    /**
     * 判断当前用户是否收藏
     */
    @Operation(summary = "判断当前用户是否收藏")
    @GetMapping("/collect/isCollect")
    public R<InteractStatusVO> isCollect(@RequestParam Long articleId, @RequestParam Long userId) {
        InteractStatusVO statusVO = interactService.isCollect(articleId, userId);
        return R.ok(statusVO);
    }

    /**
     * 我的点赞列表
     */
    @Operation(summary = "我的点赞列表")
    @GetMapping("/like/my/{userId}")
    public R<List<InteractArticleVO>> getMyLikes(@PathVariable Long userId) {
        List<InteractArticleVO> list = interactService.getMyLikes(userId);
        return R.ok(list);
    }

    /**
     * 我的收藏列表
     */
    @Operation(summary = "我的收藏列表")
    @GetMapping("/collect/my/{userId}")
    public R<List<InteractArticleVO>> getMyCollects(@PathVariable Long userId) {
        List<InteractArticleVO> list = interactService.getMyCollects(userId);
        return R.ok(list);
    }

}
