-- =======================================
-- 校园博客数据库SQL文件 - 简化版
-- 创建时间: 2024-01-01
-- 数据库: campus_blog
-- =======================================

-- 创建数据库
CREATE DATABASE IF NOT EXISTS campus_blog DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE campus_blog;

-- =======================================
-- 1. 用户表
-- =======================================
DROP TABLE IF EXISTS `user`;
CREATE TABLE `user` (
    `id` BIGINT NOT NULL COMMENT '用户ID',
    `username` VARCHAR(50) NOT NULL COMMENT '用户名',
    `password` VARCHAR(255) NOT NULL COMMENT '密码',
    `nickname` VARCHAR(50) DEFAULT NULL COMMENT '昵称',
    `avatar` VARCHAR(500) DEFAULT NULL COMMENT '头像',
    `email` VARCHAR(100) DEFAULT NULL COMMENT '邮箱',
    `phone` VARCHAR(20) DEFAULT NULL COMMENT '手机号',
    `bio` VARCHAR(500) DEFAULT NULL COMMENT '个人简介',
    `role` INT DEFAULT 1 COMMENT '角色: 1-普通用户, 2-管理员',
    `status` INT DEFAULT 1 COMMENT '状态: 0-禁用, 1-启用',
    `article_count` INT DEFAULT 0 COMMENT '文章数',
    `follower_count` INT DEFAULT 0 COMMENT '粉丝数',
    `following_count` INT DEFAULT 0 COMMENT '关注数',
    `like_count` INT DEFAULT 0 COMMENT '获赞数',
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_username` (`username`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户表';

-- =======================================
-- 2. 分类表
-- =======================================
DROP TABLE IF EXISTS `category`;
CREATE TABLE `category` (
    `id` BIGINT NOT NULL COMMENT '分类ID',
    `name` VARCHAR(50) NOT NULL COMMENT '分类名称',
    `code` VARCHAR(50) DEFAULT NULL COMMENT '分类编码',
    `description` VARCHAR(200) DEFAULT NULL COMMENT '分类描述',
    `sort` INT DEFAULT 0 COMMENT '排序',
    `status` INT DEFAULT 1 COMMENT '状态: 0-禁用, 1-启用',
    `article_count` INT DEFAULT 0 COMMENT '文章数',
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='分类表';

-- =======================================
-- 3. 标签表
-- =======================================
DROP TABLE IF EXISTS `tag`;
CREATE TABLE `tag` (
    `id` BIGINT NOT NULL COMMENT '标签ID',
    `name` VARCHAR(50) NOT NULL COMMENT '标签名称',
    `description` VARCHAR(200) DEFAULT NULL COMMENT '标签描述',
    `use_count` INT DEFAULT 0 COMMENT '使用次数',
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_name` (`name`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='标签表';

-- =======================================
-- 4. 文章表
-- =======================================
DROP TABLE IF EXISTS `article`;
CREATE TABLE `article` (
    `id` BIGINT NOT NULL COMMENT '文章ID',
    `user_id` BIGINT NOT NULL COMMENT '用户ID',
    `category_id` BIGINT DEFAULT NULL COMMENT '分类ID',
    `title` VARCHAR(200) NOT NULL COMMENT '文章标题',
    `summary` VARCHAR(500) DEFAULT NULL COMMENT '文章摘要',
    `content` TEXT NOT NULL COMMENT '文章内容',
    `content_type` INT DEFAULT 1 COMMENT '内容类型: 1-富文本, 2-Markdown',
    `cover` VARCHAR(500) DEFAULT NULL COMMENT '封面图',
    `status` INT DEFAULT 0 COMMENT '状态: 0-草稿, 1-已发布, 2-已下架',
    `is_top` INT DEFAULT 0 COMMENT '是否置顶: 0-否, 1-是',
    `view_count` BIGINT DEFAULT 0 COMMENT '浏览数',
    `like_count` BIGINT DEFAULT 0 COMMENT '点赞数',
    `comment_count` BIGINT DEFAULT 0 COMMENT '评论数',
    `publish_time` DATETIME DEFAULT NULL COMMENT '发布时间',
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`id`),
    KEY `idx_user_id` (`user_id`),
    KEY `idx_category_id` (`category_id`),
    KEY `idx_status` (`status`),
    KEY `idx_publish_time` (`publish_time`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='文章表';

-- =======================================
-- 5. 文章标签关联表
-- =======================================
DROP TABLE IF EXISTS `article_tag`;
CREATE TABLE `article_tag` (
    `id` BIGINT NOT NULL COMMENT '主键ID',
    `article_id` BIGINT NOT NULL COMMENT '文章ID',
    `tag_id` BIGINT NOT NULL COMMENT '标签ID',
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_article_tag` (`article_id`, `tag_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='文章标签关联表';

-- =======================================
-- 测试数据
-- =======================================

-- 插入用户数据
INSERT INTO `user` (`id`, `username`, `password`, `nickname`, `avatar`, `bio`, `role`, `status`, `article_count`, `follower_count`, `following_count`, `like_count`) VALUES
(1, 'admin', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iAt6Z5EH', '管理员', 'https://picsum.photos/100/100?random=1', '热爱技术，分享知识', 2, 1, 5, 100, 10, 500),
(2, 'user1', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iAt6Z5EH', '张三', 'https://picsum.photos/100/100?random=2', '前端开发工程师', 1, 1, 3, 50, 20, 200);

-- 插入分类数据
INSERT INTO `category` (`id`, `name`, `code`, `description`, `sort`, `status`, `article_count`) VALUES
(1, '学习笔记', 'study-notes', '记录学习过程和心得', 1, 1, 5),
(2, '校园活动', 'campus-activities', '分享校园活动经历', 2, 1, 3),
(3, '技术分享', 'tech-share', '技术教程和经验', 3, 1, 8);

-- 插入标签数据
INSERT INTO `tag` (`id`, `name`, `description`, `use_count`) VALUES
(1, 'Java', 'Java编程语言', 10),
(2, '前端', '前端开发', 8),
(3, 'Vue', 'Vue.js框架', 7),
(4, 'Spring Boot', 'Spring Boot框架', 6),
(5, '算法', '算法与数据结构', 5);

-- 插入文章数据
INSERT INTO `article` (`id`, `user_id`, `category_id`, `title`, `summary`, `content`, `cover`, `status`, `is_top`, `view_count`, `like_count`, `comment_count`, `publish_time`) VALUES
(1, 1, 3, 'Spring Boot 入门教程', '从零开始学习 Spring Boot，适合初学者', '# Spring Boot 入门教程\n\n## 1. 什么是 Spring Boot\n\nSpring Boot 是一个快速开发框架...', 'https://picsum.photos/400/200?random=201', 1, 1, 1000, 100, 20, '2024-01-01 10:00:00'),
(2, 1, 3, 'Vue 3 实战指南', 'Vue 3 最新特性详解和项目实战', '# Vue 3 实战指南\n\n## 1. Vue 3 新特性\n\nVue 3 带来了许多新特性...', 'https://picsum.photos/400/200?random=202', 1, 0, 800, 80, 15, '2024-01-02 11:00:00'),
(3, 2, 1, '数据结构学习笔记', '数据结构学习笔记分享', '# 数据结构学习笔记\n\n## 1. 数组\n\n数组是最基本的数据结构...', 'https://picsum.photos/400/200?random=203', 1, 0, 600, 60, 10, '2024-01-03 12:00:00'),
(4, 2, 3, 'JavaScript 基础', 'JavaScript 核心知识点', '# JavaScript 基础\n\n## 1. 变量\n\nlet 和 const 的使用...', 'https://picsum.photos/400/200?random=204', 1, 0, 500, 50, 8, '2024-01-04 13:00:00');

-- 插入文章标签关联数据
INSERT INTO `article_tag` (`id`, `article_id`, `tag_id`) VALUES
(1, 1, 1), (2, 1, 4),
(3, 2, 2), (4, 2, 3),
(5, 3, 5), (6, 4, 2);

-- =======================================
-- 完成
-- =======================================
