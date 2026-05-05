package com.campus.commentservice.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.campus.commentservice.dto.PublishCommentDTO;
import com.campus.commentservice.entity.Comment;
import com.campus.commentservice.mapper.CommentMapper;
import com.campus.commentservice.service.CommentService;
import com.campus.commentservice.vo.CommentVO;
import com.campus.commons.exception.BusinessException;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 评论服务实现类
 */
@Service
public class CommentServiceImpl extends ServiceImpl<CommentMapper, Comment> implements CommentService {

    @Override
    public void publish(PublishCommentDTO publishCommentDTO) {
        Comment comment = new Comment();
        BeanUtils.copyProperties(publishCommentDTO, comment);
        comment.setCreateTime(LocalDateTime.now());
        save(comment);
    }

    @Override
    public void delete(Long id, Long userId) {
        // 1. 查询评论
        Comment comment = getById(id);
        if (comment == null) {
            throw new BusinessException("评论不存在");
        }

        // 2. 校验是否是自己的评论
        if (!comment.getUserId().equals(userId)) {
            throw new BusinessException("只能删除自己的评论");
        }

        // 3. 删除评论
        removeById(id);
    }

    @Override
    public List<CommentVO> listByArticleId(Long articleId) {
        // 1. 查询该文章所有评论
        LambdaQueryWrapper<Comment> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Comment::getArticleId, articleId);
        wrapper.orderByDesc(Comment::getCreateTime);
        List<Comment> allComments = list(wrapper);

        // 2. 转换为VO
        List<CommentVO> allVOList = allComments.stream()
                .map(this::convertToVO)
                .collect(Collectors.toList());

        // 3. 构建树形结构：只保留一级评论（parentId为null），并将子评论添加到对应的一级评论下
        List<CommentVO> rootList = new ArrayList<>();
        for (CommentVO vo : allVOList) {
            if (vo.getParentId() == null) {
                // 一级评论
                rootList.add(vo);
            } else {
                // 二级回复，查找父评论并添加到其children中
                for (CommentVO parent : rootList) {
                    if (parent.getId().equals(vo.getParentId())) {
                        if (parent.getChildren() == null) {
                            parent.setChildren(new ArrayList<>());
                        }
                        parent.getChildren().add(vo);
                        break;
                    }
                }
            }
        }

        return rootList;
    }

    @Override
    public List<CommentVO> myComments(Long userId) {
        LambdaQueryWrapper<Comment> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Comment::getUserId, userId);
        wrapper.orderByDesc(Comment::getCreateTime);
        List<Comment> list = list(wrapper);
        return list.stream().map(this::convertToVO).collect(Collectors.toList());
    }

    /**
     * 实体类转换为VO
     *
     * @param comment 评论实体
     * @return 评论VO
     */
    private CommentVO convertToVO(Comment comment) {
        CommentVO vo = new CommentVO();
        BeanUtils.copyProperties(comment, vo);
        return vo;
    }

}
