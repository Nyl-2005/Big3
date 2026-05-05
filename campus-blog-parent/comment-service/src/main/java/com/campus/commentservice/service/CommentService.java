package com.campus.commentservice.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.campus.commentservice.dto.PublishCommentDTO;
import com.campus.commentservice.entity.Comment;
import com.campus.commentservice.vo.CommentVO;

import java.util.List;

/**
 * 评论服务接口
 */
public interface CommentService extends IService<Comment> {

    /**
     * 发表评论
     *
     * @param publishCommentDTO 评论信息
     */
    void publish(PublishCommentDTO publishCommentDTO);

    /**
     * 删除评论
     *
     * @param id 评论ID
     * @param userId 用户ID
     */
    void delete(Long id, Long userId);

    /**
     * 根据文章ID查询评论列表（树形结构）
     *
     * @param articleId 文章ID
     * @return 评论列表
     */
    List<CommentVO> listByArticleId(Long articleId);

    /**
     * 我的评论列表
     *
     * @param userId 用户ID
     * @return 评论列表
     */
    List<CommentVO> myComments(Long userId);

}
