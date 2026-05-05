package com.campus.commentservice.controller;

import com.campus.commentservice.dto.PublishCommentDTO;
import com.campus.commentservice.service.CommentService;
import com.campus.commentservice.vo.CommentVO;
import com.campus.commons.result.R;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 评论控制器
 */
@Tag(name = "评论管理", description = "发表评论、删除评论、查询评论")
@RestController
@RequestMapping("/comment")
@RequiredArgsConstructor
public class CommentController {

    private final CommentService commentService;

    /**
     * 发表评论
     *
     * @param publishCommentDTO 评论信息
     * @return 发表结果
     */
    @Operation(summary = "发表评论/回复")
    @PostMapping("/publish")
    public R<Void> publish(@Valid @RequestBody PublishCommentDTO publishCommentDTO) {
        commentService.publish(publishCommentDTO);
        return R.ok();
    }

    /**
     * 删除评论
     *
     * @param id 评论ID
     * @param userId 用户ID（校验权限）
     * @return 删除结果
     */
    @Operation(summary = "删除评论")
    @DeleteMapping("/delete/{id}")
    public R<Void> delete(@PathVariable Long id, @RequestParam Long userId) {
        commentService.delete(id, userId);
        return R.ok();
    }

    /**
     * 根据文章ID查询评论列表（树形结构）
     *
     * @param articleId 文章ID
     * @return 评论列表
     */
    @Operation(summary = "根据文章ID查询评论列表")
    @GetMapping("/list/{articleId}")
    public R<List<CommentVO>> listByArticleId(@PathVariable Long articleId) {
        List<CommentVO> list = commentService.listByArticleId(articleId);
        return R.ok(list);
    }

    /**
     * 我的评论列表
     *
     * @param userId 用户ID
     * @return 评论列表
     */
    @Operation(summary = "我的评论列表")
    @GetMapping("/my/{userId}")
    public R<List<CommentVO>> myComments(@PathVariable Long userId) {
        List<CommentVO> list = commentService.myComments(userId);
        return R.ok(list);
    }

}
