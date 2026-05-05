package com.campus.articleservice.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.campus.articleservice.dto.ArticleQueryDTO;
import com.campus.articleservice.dto.PublishArticleDTO;
import com.campus.articleservice.dto.UpdateArticleStatusDTO;
import com.campus.articleservice.entity.Article;
import com.campus.articleservice.vo.ArticleVO;
import com.campus.articleservice.vo.CategoryVO;
import com.campus.articleservice.vo.HotArticleVO;
import com.campus.articleservice.vo.HotAuthorVO;
import com.campus.articleservice.vo.PageResult;

import java.util.List;

/**
 * 文章服务接口
 */
public interface ArticleService extends IService<Article> {

    /**
     * 发布/保存文章
     *
     * @param dto 发布信息
     * @param userId 用户ID
     * @return 文章ID
     */
    Long publish(PublishArticleDTO dto, Long userId);

    /**
     * 获取文章详情
     *
     * @param id 文章ID
     * @param currentUserId 当前用户ID（可选）
     * @return 文章详情
     */
    ArticleVO getDetail(Long id, Long currentUserId);

    /**
     * 文章列表（分页）
     *
     * @param query 查询条件
     * @param currentUserId 当前用户ID（可选）
     * @return 分页结果
     */
    PageResult<ArticleVO> list(ArticleQueryDTO query, Long currentUserId);

    /**
     * 更新文章状态（上下架）
     *
     * @param dto 状态更新信息
     * @param userId 用户ID
     */
    void updateStatus(UpdateArticleStatusDTO dto, Long userId);

    /**
     * 删除文章
     *
     * @param id 文章ID
     * @param userId 用户ID
     */
    void delete(Long id, Long userId);

    /**
     * 增加浏览量
     *
     * @param articleId 文章ID
     */
    void incrementViewCount(Long articleId);

    /**
     * 获取分类列表
     *
     * @return 分类列表
     */
    List<CategoryVO> getCategoryList();

    /**
     * 获取热门标签
     *
     * @param limit 数量限制
     * @return 标签列表
     */
    List<String> getHotTags(Integer limit);

    // ==================== 首页相关接口 ====================

    /**
     * 获取推荐文章
     *
     * @param limit 数量限制
     * @return 文章列表
     */
    List<ArticleVO> getRecommendArticles(Integer limit);

    /**
     * 获取热门作者榜
     *
     * @param limit 数量限制
     * @return 作者列表
     */
    List<HotAuthorVO> getHotAuthors(Integer limit);

    /**
     * 获取热门文章排行
     *
     * @param limit 数量限制
     * @return 文章列表
     */
    List<HotArticleVO> getHotArticles(Integer limit);
}
