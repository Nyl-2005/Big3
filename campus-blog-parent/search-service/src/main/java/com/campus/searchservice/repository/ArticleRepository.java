package com.campus.searchservice.repository;

import com.campus.searchservice.entity.ArticleDoc;
import org.springframework.data.elasticsearch.repository.ElasticsearchRepository;
import org.springframework.stereotype.Repository;

/**
 * 文章文档Repository接口
 */
@Repository
public interface ArticleRepository extends ElasticsearchRepository<ArticleDoc, Long> {

}
