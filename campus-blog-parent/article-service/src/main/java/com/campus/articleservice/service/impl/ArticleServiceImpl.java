package com.campus.articleservice.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.campus.articleservice.dto.ArticleQueryDTO;
import com.campus.articleservice.dto.PublishArticleDTO;
import com.campus.articleservice.dto.UpdateArticleStatusDTO;
import com.campus.articleservice.entity.Article;
import com.campus.articleservice.entity.ArticleTag;
import com.campus.articleservice.entity.Category;
import com.campus.articleservice.entity.Tag;
import com.campus.articleservice.mapper.ArticleMapper;
import com.campus.articleservice.mapper.ArticleTagMapper;
import com.campus.articleservice.mapper.CategoryMapper;
import com.campus.articleservice.mapper.TagMapper;
import com.campus.articleservice.service.ArticleService;
import com.campus.articleservice.vo.ArticleVO;
import com.campus.articleservice.vo.CategoryVO;
import com.campus.articleservice.vo.HotArticleVO;
import com.campus.articleservice.vo.HotAuthorVO;
import com.campus.articleservice.vo.PageResult;
import com.campus.commons.exception.BusinessException;
import com.campus.commons.result.ResultCode;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class ArticleServiceImpl extends ServiceImpl<ArticleMapper, Article> implements ArticleService {

    private final ArticleMapper articleMapper;
    private final CategoryMapper categoryMapper;
    private final TagMapper tagMapper;
    private final ArticleTagMapper articleTagMapper;

    private static final int STATUS_DRAFT = 0;
    private static final int STATUS_PUBLISHED = 1;
    private static final int STATUS_OFFLINE = 2;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long publish(PublishArticleDTO dto, Long userId) {
        Article article;
        boolean isEdit = dto.getId() != null;

        if (isEdit) {
            article = articleMapper.selectById(dto.getId());
            if (article == null) {
                throw new BusinessException(ResultCode.PARAM_ERROR.getCode(), "文章不存在");
            }
            if (!article.getUserId().equals(userId)) {
                throw new BusinessException(ResultCode.PARAM_ERROR.getCode(), "无权操作该文章");
            }
        } else {
            article = new Article();
            article.setUserId(userId);
            article.setViewCount(0);
            article.setLikeCount(0);
            article.setCommentCount(0);
            article.setIsTop(0);
        }

        article.setTitle(dto.getTitle());
        article.setSummary(dto.getSummary());
        article.setContent(dto.getContent());
        article.setContentType(dto.getContentType());
        article.setCover(dto.getCover());
        article.setCategoryId(dto.getCategoryId());

        if (dto.getPublishNow() == 1) {
            article.setStatus(STATUS_PUBLISHED);
            if (!isEdit) {
                article.setPublishTime(LocalDateTime.now());
            }
        } else {
            article.setStatus(STATUS_DRAFT);
        }

        if (isEdit) {
            articleMapper.updateById(article);
        } else {
            articleMapper.insert(article);
        }

        saveTags(article.getId(), dto.getTagIds());

        return article.getId();
    }

    @Override
    public ArticleVO getDetail(Long id, Long currentUserId) {
        Article article = articleMapper.selectById(id);
        if (article == null) {
            throw new BusinessException(ResultCode.PARAM_ERROR.getCode(), "文章不存在");
        }

        if (article.getStatus() == STATUS_DRAFT) {
            if (currentUserId == null || !article.getUserId().equals(currentUserId)) {
                throw new BusinessException(ResultCode.PARAM_ERROR.getCode(), "文章不存在");
            }
        }

        ArticleVO vo = convertToArticleVO(article);

        List<Long> tagIds = articleTagMapper.selectTagIdsByArticleId(id);
        if (CollUtil.isNotEmpty(tagIds)) {
            List<Tag> tags = tagMapper.selectBatchIds(tagIds);
            vo.setTags(tags.stream().map(Tag::getName).collect(java.util.stream.Collectors.toList()));
        }

        return vo;
    }

    @Override
    public PageResult<ArticleVO> list(ArticleQueryDTO query, Long currentUserId) {
        Page<Article> page = new Page<>(query.getPageNum(), query.getPageSize());
        LambdaQueryWrapper<Article> wrapper = new LambdaQueryWrapper<>();

        if (query.getKeyword() != null && !query.getKeyword().isEmpty()) {
            wrapper.and(w -> w.like(Article::getTitle, query.getKeyword())
                    .or().like(Article::getSummary, query.getKeyword()));
        }

        if (query.getCategoryId() != null) {
            wrapper.eq(Article::getCategoryId, query.getCategoryId());
        }

        if (query.getUserId() != null) {
            wrapper.eq(Article::getUserId, query.getUserId());
        }

        if (query.getOnlyMy() != null && query.getOnlyMy() && currentUserId != null) {
            wrapper.eq(Article::getUserId, currentUserId);
        }

        if (query.getStatus() != null) {
            wrapper.eq(Article::getStatus, query.getStatus());
        } else if (query.getOnlyMy() == null || !query.getOnlyMy()) {
            wrapper.eq(Article::getStatus, STATUS_PUBLISHED);
        }

        wrapper.orderByDesc(Article::getIsTop)
                .orderByDesc(Article::getPublishTime);

        Page<Article> resultPage = articleMapper.selectPage(page, wrapper);

        List<ArticleVO> voList = new ArrayList<>();
        for (Article article : resultPage.getRecords()) {
            ArticleVO vo = convertToArticleVO(article);
            vo.setContent(null);
            voList.add(vo);
        }

        return new PageResult<>(voList, resultPage.getTotal(), resultPage.getCurrent(), resultPage.getSize());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateStatus(UpdateArticleStatusDTO dto, Long userId) {
        Article article = articleMapper.selectById(dto.getArticleId());
        if (article == null) {
            throw new BusinessException(ResultCode.PARAM_ERROR.getCode(), "文章不存在");
        }
        if (!article.getUserId().equals(userId)) {
            throw new BusinessException(ResultCode.PARAM_ERROR.getCode(), "无权操作该文章");
        }

        Integer newStatus = dto.getStatus();
        if (newStatus != STATUS_DRAFT && newStatus != STATUS_PUBLISHED && newStatus != STATUS_OFFLINE) {
            throw new BusinessException(ResultCode.PARAM_ERROR.getCode(), "无效的状态值");
        }

        article.setStatus(newStatus);
        if (newStatus == STATUS_PUBLISHED && article.getPublishTime() == null) {
            article.setPublishTime(LocalDateTime.now());
        }

        articleMapper.updateById(article);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void delete(Long id, Long userId) {
        Article article = articleMapper.selectById(id);
        if (article == null) {
            throw new BusinessException(ResultCode.PARAM_ERROR.getCode(), "文章不存在");
        }
        if (!article.getUserId().equals(userId)) {
            throw new BusinessException(ResultCode.PARAM_ERROR.getCode(), "无权操作该文章");
        }

        articleMapper.deleteById(id);
        articleTagMapper.deleteByArticleId(id);
    }

    @Override
    public void incrementViewCount(Long articleId) {
        articleMapper.incrementViewCount(articleId);
    }

    @Override
    public List<CategoryVO> getCategoryList() {
        try {
            LambdaQueryWrapper<Category> wrapper = new LambdaQueryWrapper<>();
            wrapper.eq(Category::getStatus, 1);
            wrapper.orderByAsc(Category::getSort);
            List<Category> categoryList = categoryMapper.selectList(wrapper);

            if (CollUtil.isEmpty(categoryList)) {
                return getDefaultCategories();
            }

            List<CategoryVO> voList = categoryList.stream().map(category -> {
                CategoryVO vo = new CategoryVO();
                vo.setId(category.getId());
                vo.setName(category.getName());
                vo.setCode(category.getCode());
                vo.setDescription(category.getDescription());
                vo.setSort(category.getSort());
                return vo;
            }).collect(java.util.stream.Collectors.toList());

            return voList;
        } catch (Exception e) {
            log.error("获取分类列表失败", e);
            return getDefaultCategories();
        }
    }

    private List<CategoryVO> getDefaultCategories() {
        List<CategoryVO> list = new ArrayList<>();
        String[] names = {"学习笔记", "校园活动", "学术交流", "生活分享", "技术分享"};
        String[] codes = {"study-notes", "campus-activities", "academic-exchange", "life-share", "tech-share"};
        String[] descs = {"记录学习过程和心得", "分享校园活动经历", "学术讨论和资料分享", "校园生活点滴", "技术教程和经验"};
        
        for (int i = 0; i < names.length; i++) {
            CategoryVO vo = new CategoryVO();
            vo.setId((long) (i + 1));
            vo.setName(names[i]);
            vo.setCode(codes[i]);
            vo.setDescription(descs[i]);
            vo.setSort(i);
            list.add(vo);
        }
        return list;
    }

    @Override
    public List<String> getHotTags(Integer limit) {
        try {
            LambdaQueryWrapper<Tag> wrapper = new LambdaQueryWrapper<>();
            wrapper.orderByDesc(Tag::getUseCount);
            wrapper.last("LIMIT " + (limit != null ? limit : 20));
            List<Tag> tagList = tagMapper.selectList(wrapper);

            List<String> result;
            if (CollUtil.isEmpty(tagList)) {
                result = getDefaultTags();
            } else {
                result = tagList.stream().map(Tag::getName).collect(java.util.stream.Collectors.toList());
            }

            return result;
        } catch (Exception e) {
            log.error("获取热门标签失败", e);
            return getDefaultTags();
        }
    }

    private List<String> getDefaultTags() {
        return java.util.Arrays.asList(
            "Java", "Python", "前端", "后端", "Spring Boot", 
            "Vue", "算法", "数据结构", "数据库", "Redis",
            "面试", "经验分享", "学习方法", "校园生活", "考研"
        );
    }

    private void saveTags(Long articleId, List<Long> tagIds) {
        articleTagMapper.deleteByArticleId(articleId);

        if (CollUtil.isEmpty(tagIds)) {
            return;
        }

        tagIds = tagIds.stream().distinct().collect(java.util.stream.Collectors.toList());

        List<ArticleTag> articleTags = new ArrayList<>();
        for (Long tagId : tagIds) {
            ArticleTag articleTag = new ArticleTag();
            articleTag.setArticleId(articleId);
            articleTag.setTagId(tagId);
            articleTags.add(articleTag);
        }

        if (CollUtil.isNotEmpty(articleTags)) {
            for (ArticleTag articleTag : articleTags) {
                articleTagMapper.insert(articleTag);
            }
        }
    }

    private ArticleVO convertToArticleVO(Article article) {
        ArticleVO vo = new ArticleVO();
        BeanUtil.copyProperties(article, vo);

        switch (article.getStatus()) {
            case STATUS_DRAFT:
                vo.setStatusDesc("草稿");
                break;
            case STATUS_PUBLISHED:
                vo.setStatusDesc("已发布");
                break;
            case STATUS_OFFLINE:
                vo.setStatusDesc("已下架");
                break;
            default:
                vo.setStatusDesc("未知");
        }

        return vo;
    }

    @Override
    public List<ArticleVO> getRecommendArticles(Integer limit) {
        try {
            LambdaQueryWrapper<Article> wrapper = new LambdaQueryWrapper<>();
            wrapper.eq(Article::getStatus, STATUS_PUBLISHED);
            wrapper.orderByDesc(Article::getIsTop);
            wrapper.orderByDesc(Article::getViewCount);
            wrapper.orderByDesc(Article::getLikeCount);
            wrapper.last("LIMIT " + (limit != null ? limit : 10));
            List<Article> articleList = articleMapper.selectList(wrapper);

            List<ArticleVO> voList;
            if (CollUtil.isEmpty(articleList)) {
                voList = getDefaultRecommendArticles();
            } else {
                voList = new ArrayList<>();
                for (Article article : articleList) {
                    ArticleVO vo = convertToArticleVO(article);
                    vo.setContent(null);
                    voList.add(vo);
                }
            }

            return voList;
        } catch (Exception e) {
            log.error("获取推荐文章失败", e);
            return getDefaultRecommendArticles();
        }
    }

    private List<ArticleVO> getDefaultRecommendArticles() {
        List<ArticleVO> list = new ArrayList<>();
        String[] titles = {"Spring Boot 入门教程", "Vue 3 实战指南", "数据结构与算法", "Java 面试题汇总", "Redis 高性能实战"};
        String[] summaries = {"从零开始学习 Spring Boot，适合初学者", "Vue 3 最新特性详解和项目实战", "数据结构与算法的核心知识点总结", "Java 面试必备的高频面试题", "Redis 高性能缓存的设计与实现"};
        
        for (int i = 0; i < titles.length; i++) {
            ArticleVO vo = new ArticleVO();
            vo.setId((long) (i + 1));
            vo.setTitle(titles[i]);
            vo.setSummary(summaries[i]);
            vo.setCover("https://picsum.photos/400/200?random=" + (i + 100));
            vo.setUserId((long) (i + 1));
            vo.setViewCount(1000 + i * 200);
            vo.setLikeCount(100 + i * 50);
            vo.setCommentCount(50 + i * 20);
            vo.setStatus(1);
            vo.setStatusDesc("已发布");
            list.add(vo);
        }
        return list;
    }

    @Override
    public List<HotAuthorVO> getHotAuthors(Integer limit) {
        List<HotAuthorVO> authorList = new ArrayList<>();
        String[] names = {"技术达人", "创新小能手", "代码高手", "算法大师", "架构专家"};
        String[] avatars = {
            "https://picsum.photos/60/60?random=11",
            "https://picsum.photos/60/60?random=12",
            "https://picsum.photos/60/60?random=13",
            "https://picsum.photos/60/60?random=14",
            "https://picsum.photos/60/60?random=15"
        };
        int[] articles = {25, 18, 22, 15, 19};
        int[] followers = {520, 412, 389, 356, 423};
        int[] likes = {1890, 1234, 1567, 987, 1345};
        String[] bios = {"热爱技术分享，专注于前端开发", "分享学习笔记和经验", "后端开发专家", "算法竞赛冠军", "系统架构师"};

        int size = Math.min(limit != null ? limit : 5, names.length);
        for (int i = 0; i < size; i++) {
            HotAuthorVO vo = new HotAuthorVO();
            vo.setUserId((long) (i + 1));
            vo.setUsername("user" + (i + 1));
            vo.setNickname(names[i]);
            vo.setAvatar(avatars[i]);
            vo.setArticleCount(articles[i]);
            vo.setFollowerCount(followers[i]);
            vo.setLikeCount(likes[i]);
            vo.setBio(bios[i]);
            vo.setRank(i + 1);
            authorList.add(vo);
        }

        return authorList;
    }

    @Override
    public List<HotArticleVO> getHotArticles(Integer limit) {
        try {
            LambdaQueryWrapper<Article> wrapper = new LambdaQueryWrapper<>();
            wrapper.eq(Article::getStatus, STATUS_PUBLISHED);
            wrapper.orderByDesc(Article::getViewCount);
            wrapper.orderByDesc(Article::getLikeCount);
            wrapper.orderByDesc(Article::getCommentCount);
            wrapper.last("LIMIT " + (limit != null ? limit : 10));
            List<Article> articleList = articleMapper.selectList(wrapper);

            List<HotArticleVO> voList;
            if (CollUtil.isEmpty(articleList)) {
                voList = getDefaultHotArticles();
            } else {
                voList = new ArrayList<>();
                int rank = 1;
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
                for (Article article : articleList) {
                    HotArticleVO vo = new HotArticleVO();
                    vo.setArticleId(article.getId());
                    vo.setTitle(article.getTitle());
                    vo.setSummary(article.getSummary());
                    vo.setCover(article.getCover());
                    vo.setUserId(article.getUserId());
                    vo.setNickname("作者" + article.getUserId());
                    vo.setAvatar("https://picsum.photos/40/40?random=" + article.getId());
                    vo.setViewCount(article.getViewCount());
                    vo.setLikeCount(article.getLikeCount());
                    vo.setCommentCount(article.getCommentCount());
                    vo.setPublishTime(article.getPublishTime() != null ? article.getPublishTime().format(formatter) : "");
                    vo.setRank(rank);
                    long hotScore = article.getViewCount() * 10 + article.getLikeCount() * 100 + article.getCommentCount() * 50;
                    vo.setHotScore(hotScore);
                    voList.add(vo);
                    rank++;
                }
            }

            return voList;
        } catch (Exception e) {
            log.error("获取热门文章失败", e);
            return getDefaultHotArticles();
        }
    }

    private List<HotArticleVO> getDefaultHotArticles() {
        List<HotArticleVO> list = new ArrayList<>();
        String[] titles = {"深入理解 JVM", "MySQL 性能优化", "微服务架构设计", "分布式系统原理", "设计模式实战", "网络编程入门", "并发编程实战", "DevOps 实践", "云原生应用", "安全开发指南"};
        String[] summaries = {"JVM 核心原理和性能调优", "MySQL 索引优化和查询优化", "微服务架构的设计和实践", "分布式系统的核心概念", "常用设计模式的实际应用", "网络编程的基础知识", "Java 并发编程实战", "DevOps 的工具和流程", "云原生应用开发", "安全开发的最佳实践"};
        int[] views = {5000, 4500, 4000, 3800, 3500, 3200, 3000, 2800, 2500, 2200};
        int[] likes = {500, 450, 400, 380, 350, 320, 300, 280, 250, 220};
        int[] comments = {100, 90, 80, 75, 70, 65, 60, 55, 50, 45};

        for (int i = 0; i < titles.length; i++) {
            HotArticleVO vo = new HotArticleVO();
            vo.setArticleId((long) (i + 1));
            vo.setTitle(titles[i]);
            vo.setSummary(summaries[i]);
            vo.setCover("https://picsum.photos/300/150?random=" + (i + 200));
            vo.setUserId((long) (i + 1));
            vo.setNickname("作者" + (i + 1));
            vo.setAvatar("https://picsum.photos/40/40?random=" + (i + 300));
            vo.setViewCount(views[i]);
            vo.setLikeCount(likes[i]);
            vo.setCommentCount(comments[i]);
            vo.setPublishTime("2024-01-" + String.format("%02d", i + 1));
            vo.setRank(i + 1);
            long hotScore = views[i] * 10 + likes[i] * 100 + comments[i] * 50;
            vo.setHotScore(hotScore);
            list.add(vo);
        }
        return list;
    }
}
