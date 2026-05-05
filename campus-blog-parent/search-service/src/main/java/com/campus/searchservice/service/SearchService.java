package com.campus.searchservice.service;

import com.campus.searchservice.dto.AddArticleDTO;
import com.campus.searchservice.vo.ArticleSearchVO;
import com.campus.searchservice.vo.PageResultVO;

/**
 * 搜索服务接口
 */
public interface SearchService {

    /**
     * 添加文章索引
     *
     * @param addArticleDTO 文章信息
     */
    void addArticle(AddArticleDTO addArticleDTO);

    /**
     * 删除文章索引
     *
     * @param id 文章ID
     */
    void deleteArticle(Long id);

    /**
     * 关键词搜索（标题+内容）
     *
     * @param keyword 关键词
     * @param current 当前页
     * @param size    每页大小
     * @return 搜索结果
     */
    PageResultVO<ArticleSearchVO> searchByKeyword(String keyword, int current, int size);

    /**
     * 按分类搜索
     *
     * @param category 分类
     * @param current  当前页
     * @param size     每页大小
     * @return 搜索结果
     */
    PageResultVO<ArticleSearchVO> searchByCategory(String category, int current, int size);

}
