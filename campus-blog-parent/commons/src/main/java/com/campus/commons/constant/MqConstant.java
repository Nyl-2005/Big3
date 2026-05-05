package com.campus.commons.constant;

/**
 * RocketMQ 主题常量接口
 * 定义消息队列的主题
 */
public interface MqConstant {

    /**
     * 评论消息主题
     */
    String TOPIC_COMMENT = "campus-comment-topic";

    /**
     * 文章统计更新主题
     */
    String TOPIC_ARTICLE_STATISTIC = "campus-article-statistic-topic";

    /**
     * 协同编辑记录主题
     */
    String TOPIC_COLLABORATE_EDIT = "campus-collaborate-edit-topic";

    /**
     * AI 辅助结果主题
     */
    String TOPIC_AI_RESULT = "campus-ai-result-topic";

    /**
     * 搜索同步主题
     */
    String TOPIC_SEARCH_SYNC = "campus-search-sync-topic";

}
