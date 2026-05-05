package com.campus.searchservice.service.impl;

import co.elastic.clients.elasticsearch._types.query_dsl.Query;
import co.elastic.clients.elasticsearch.core.SearchResponse;
import com.campus.searchservice.dto.AddArticleDTO;
import com.campus.searchservice.entity.ArticleDoc;
import com.campus.searchservice.repository.ArticleRepository;
import com.campus.searchservice.service.SearchService;
import com.campus.searchservice.vo.ArticleSearchVO;
import com.campus.searchservice.vo.PageResultVO;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.elasticsearch.client.elc.ElasticsearchTemplate;
import org.springframework.data.elasticsearch.core.SearchHit;
import org.springframework.data.elasticsearch.core.SearchHits;
import org.springframework.data.elasticsearch.core.query.Criteria;
import org.springframework.data.elasticsearch.core.query.CriteriaQuery;
import org.springframework.data.elasticsearch.core.query.HighlightQuery;
import org.springframework.data.elasticsearch.core.query.highlight.Highlight;
import org.springframework.data.elasticsearch.core.query.highlight.HighlightField;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 搜索服务实现类
 */
@Service
@RequiredArgsConstructor
public class SearchServiceImpl implements SearchService {

    private final ArticleRepository articleRepository;
    private final ElasticsearchTemplate elasticsearchTemplate;

    @Override
    public void addArticle(AddArticleDTO addArticleDTO) {
        ArticleDoc articleDoc = new ArticleDoc();
        BeanUtils.copyProperties(addArticleDTO, articleDoc);
        if (articleDoc.getCreateTime() == null) {
            articleDoc.setCreateTime(LocalDateTime.now());
        }
        articleRepository.save(articleDoc);
    }

    @Override
    public void deleteArticle(Long id) {
        articleRepository.deleteById(id);
    }

    @Override
    public PageResultVO<ArticleSearchVO> searchByKeyword(String keyword, int current, int size) {
        // 构建查询条件：标题或内容匹配
        Criteria criteria = new Criteria("title").contains(keyword)
                .or(new Criteria("content").contains(keyword));
        CriteriaQuery query = new CriteriaQuery(criteria);

        // 设置分页
        PageRequest pageRequest = PageRequest.of(current - 1, size);
        query.setPageable(pageRequest);

        // 暂时注释掉高亮，先让项目能跑
        // Highlight highlight = new Highlight(new String[]{"title", "content"});
        // HighlightQuery highlightQuery = new HighlightQuery(highlight, ArticleDoc.class);
        // query.setHighlightQuery(highlightQuery);

        // 执行搜索
        SearchHits<ArticleDoc> searchHits = elasticsearchTemplate.search(query, ArticleDoc.class);

        // 构建结果
        List<ArticleSearchVO> records = new ArrayList<>();
        for (SearchHit<ArticleDoc> searchHit : searchHits) {
            ArticleDoc articleDoc = searchHit.getContent();
            ArticleSearchVO vo = new ArticleSearchVO();
            BeanUtils.copyProperties(articleDoc, vo);

            // 暂时注释掉高亮获取
            // List<String> titleHighlights = searchHit.getHighlightField("title");
            // if (titleHighlights != null && !titleHighlights.isEmpty()) {
            //     vo.setTitle(titleHighlights.get(0));
            // }
            // List<String> contentHighlights = searchHit.getHighlightField("content");
            // if (contentHighlights != null && !contentHighlights.isEmpty()) {
            //     vo.setContent(contentHighlights.get(0));
            // }
            records.add(vo);
        }

        return PageResultVO.<ArticleSearchVO>builder()
                .records(records)
                .total(searchHits.getTotalHits())
                .current((long) current)
                .size((long) size)
                .build();
    }

    @Override
    public PageResultVO<ArticleSearchVO> searchByCategory(String category, int current, int size) {
        // 构建查询条件：分类匹配
        Criteria criteria = new Criteria("category").is(category);
        CriteriaQuery query = new CriteriaQuery(criteria);

        // 设置分页
        PageRequest pageRequest = PageRequest.of(current - 1, size);
        query.setPageable(pageRequest);

        // 执行搜索
        SearchHits<ArticleDoc> searchHits = elasticsearchTemplate.search(query, ArticleDoc.class);

        // 构建结果
        List<ArticleSearchVO> records = searchHits.getSearchHits().stream()
                .map(searchHit -> {
                    ArticleDoc articleDoc = searchHit.getContent();
                    ArticleSearchVO vo = new ArticleSearchVO();
                    BeanUtils.copyProperties(articleDoc, vo);
                    return vo;
                })
                .collect(Collectors.toList());

        return PageResultVO.<ArticleSearchVO>builder()
                .records(records)
                .total(searchHits.getTotalHits())
                .current((long) current)
                .size((long) size)
                .build();
    }

}
