package com.campus.interactservice.service;

import com.campus.interactservice.dto.InteractDTO;
import com.campus.interactservice.vo.InteractArticleVO;
import com.campus.interactservice.vo.InteractCountVO;
import com.campus.interactservice.vo.InteractStatusVO;

import java.util.List;

/**
 * 互动服务接口
 */
public interface InteractService {

    /**
     * 文章点赞/取消点赞
     *
     * @param interactDTO 互动信息
     */
    void like(InteractDTO interactDTO);

    /**
     * 文章收藏/取消收藏
     *
     * @param interactDTO 互动信息
     */
    void collect(InteractDTO interactDTO);

    /**
     * 获取文章点赞数量
     *
     * @param articleId 文章ID
     * @return 点赞数量
     */
    InteractCountVO getLikeCount(Long articleId);

    /**
     * 获取文章收藏数量
     *
     * @param articleId 文章ID
     * @return 收藏数量
     */
    InteractCountVO getCollectCount(Long articleId);

    /**
     * 判断当前用户是否点赞
     *
     * @param articleId 文章ID
     * @param userId    用户ID
     * @return 点赞状态
     */
    InteractStatusVO isLike(Long articleId, Long userId);

    /**
     * 判断当前用户是否收藏
     *
     * @param articleId 文章ID
     * @param userId    用户ID
     * @return 收藏状态
     */
    InteractStatusVO isCollect(Long articleId, Long userId);

    /**
     * 我的点赞列表
     *
     * @param userId 用户ID
     * @return 点赞列表
     */
    List<InteractArticleVO> getMyLikes(Long userId);

    /**
     * 我的收藏列表
     *
     * @param userId 用户ID
     * @return 收藏列表
     */
    List<InteractArticleVO> getMyCollects(Long userId);

}
