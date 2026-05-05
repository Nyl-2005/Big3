package com.campus.articleservice.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.campus.articleservice.entity.Article;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

/**
 * 文章Mapper接口
 */
@Mapper
public interface ArticleMapper extends BaseMapper<Article> {

    /**
     * 增加浏览量
     */
    @Update("UPDATE article SET view_count = view_count + 1 WHERE id = #{articleId}")
    int incrementViewCount(@Param("articleId") Long articleId);

    /**
     * 增加点赞数
     */
    @Update("UPDATE article SET like_count = like_count + 1 WHERE id = #{articleId}")
    int incrementLikeCount(@Param("articleId") Long articleId);

    /**
     * 减少点赞数
     */
    @Update("UPDATE article SET like_count = like_count - 1 WHERE id = #{articleId}")
    int decrementLikeCount(@Param("articleId") Long articleId);

    /**
     * 增加评论数
     */
    @Update("UPDATE article SET comment_count = comment_count + 1 WHERE id = #{articleId}")
    int incrementCommentCount(@Param("articleId") Long articleId);

    /**
     * 减少评论数
     */
    @Update("UPDATE article SET comment_count = comment_count - 1 WHERE id = #{articleId}")
    int decrementCommentCount(@Param("articleId") Long articleId);
}
