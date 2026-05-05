package com.campus.interactservice.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.campus.interactservice.dto.InteractDTO;
import com.campus.interactservice.entity.InteractCollect;
import com.campus.interactservice.entity.InteractLike;
import com.campus.interactservice.mapper.InteractCollectMapper;
import com.campus.interactservice.mapper.InteractLikeMapper;
import com.campus.interactservice.service.InteractService;
import com.campus.interactservice.vo.InteractArticleVO;
import com.campus.interactservice.vo.InteractCountVO;
import com.campus.interactservice.vo.InteractStatusVO;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 互动服务实现类
 */
@Service
@RequiredArgsConstructor
public class InteractServiceImpl implements InteractService {

    private final InteractLikeMapper likeMapper;
    private final InteractCollectMapper collectMapper;

    @Override
    public void like(InteractDTO interactDTO) {
        // 查询是否已点赞
        LambdaQueryWrapper<InteractLike> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(InteractLike::getArticleId, interactDTO.getArticleId())
                .eq(InteractLike::getUserId, interactDTO.getUserId());
        InteractLike existLike = likeMapper.selectOne(wrapper);

        if (existLike != null) {
            // 已点赞，则取消点赞
            likeMapper.deleteById(existLike.getId());
        } else {
            // 未点赞，则点赞
            InteractLike like = new InteractLike();
            like.setArticleId(interactDTO.getArticleId());
            like.setUserId(interactDTO.getUserId());
            likeMapper.insert(like);
        }
    }

    @Override
    public void collect(InteractDTO interactDTO) {
        // 查询是否已收藏
        LambdaQueryWrapper<InteractCollect> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(InteractCollect::getArticleId, interactDTO.getArticleId())
                .eq(InteractCollect::getUserId, interactDTO.getUserId());
        InteractCollect existCollect = collectMapper.selectOne(wrapper);

        if (existCollect != null) {
            // 已收藏，则取消收藏
            collectMapper.deleteById(existCollect.getId());
        } else {
            // 未收藏，则收藏
            InteractCollect collect = new InteractCollect();
            collect.setArticleId(interactDTO.getArticleId());
            collect.setUserId(interactDTO.getUserId());
            collectMapper.insert(collect);
        }
    }

    @Override
    public InteractCountVO getLikeCount(Long articleId) {
        LambdaQueryWrapper<InteractLike> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(InteractLike::getArticleId, articleId);
        Long count = likeMapper.selectCount(wrapper);
        return InteractCountVO.builder().count(count).build();
    }

    @Override
    public InteractCountVO getCollectCount(Long articleId) {
        LambdaQueryWrapper<InteractCollect> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(InteractCollect::getArticleId, articleId);
        Long count = collectMapper.selectCount(wrapper);
        return InteractCountVO.builder().count(count).build();
    }

    @Override
    public InteractStatusVO isLike(Long articleId, Long userId) {
        LambdaQueryWrapper<InteractLike> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(InteractLike::getArticleId, articleId)
                .eq(InteractLike::getUserId, userId);
        Long count = likeMapper.selectCount(wrapper);
        return InteractStatusVO.builder().isInteract(count > 0).build();
    }

    @Override
    public InteractStatusVO isCollect(Long articleId, Long userId) {
        LambdaQueryWrapper<InteractCollect> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(InteractCollect::getArticleId, articleId)
                .eq(InteractCollect::getUserId, userId);
        Long count = collectMapper.selectCount(wrapper);
        return InteractStatusVO.builder().isInteract(count > 0).build();
    }

    @Override
    public List<InteractArticleVO> getMyLikes(Long userId) {
        LambdaQueryWrapper<InteractLike> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(InteractLike::getUserId, userId);
        wrapper.orderByDesc(InteractLike::getId);
        List<InteractLike> list = likeMapper.selectList(wrapper);
        return list.stream().map(this::convertToLikeVO).collect(Collectors.toList());
    }

    @Override
    public List<InteractArticleVO> getMyCollects(Long userId) {
        LambdaQueryWrapper<InteractCollect> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(InteractCollect::getUserId, userId);
        wrapper.orderByDesc(InteractCollect::getId);
        List<InteractCollect> list = collectMapper.selectList(wrapper);
        return list.stream().map(this::convertToCollectVO).collect(Collectors.toList());
    }

    /**
     * 点赞实体转VO
     */
    private InteractArticleVO convertToLikeVO(InteractLike like) {
        InteractArticleVO vo = new InteractArticleVO();
        BeanUtils.copyProperties(like, vo);
        return vo;
    }

    /**
     * 收藏实体转VO
     */
    private InteractArticleVO convertToCollectVO(InteractCollect collect) {
        InteractArticleVO vo = new InteractArticleVO();
        BeanUtils.copyProperties(collect, vo);
        return vo;
    }

}
