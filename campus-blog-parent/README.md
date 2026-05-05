# 校园博客微服务系统

基于 Spring Cloud Alibaba 的校园博客微服务系统，支持师生协同创作、AI 辅助写作等功能。

## 技术栈

- **Spring Boot 3.1.5**
- **Spring Cloud 2022.0.4**
- **Spring Cloud Alibaba 2022.0.0.0**
- **Nacos**：服务注册与发现、配置中心
- **Spring Cloud Gateway**：网关
- **Sentinel**：流量控制与熔断降级
- **Seata**：分布式事务
- **RocketMQ**：消息队列
- **ElasticSearch**：搜索服务
- **Redis**：缓存、分布式锁、高并发计数
- **MyBatis-Plus**：ORM 框架
- **MySQL 8**：数据库
- **Knife4j/SpringDoc**：API 文档

## 项目结构

```
campus-blog-parent
├── commons                 # 公共模块（统一返回结果、异常处理、JWT工具、常量等）
├── gateway-server          # 网关服务（统一入口、路由转发、跨域、鉴权、限流）
├── user-service            # 用户服务（注册登录、用户信息、关注粉丝、协同权限）
├── article-service         # 文章服务（发布编辑、分类标签、协同创作、编辑记录）
├── comment-service         # 评论服务（多级评论、点赞、异步处理）
├── interact-service        # 互动服务（点赞、收藏、阅读计数）
├── search-service          # 搜索服务（ES搜索、数据同步）
├── ai-service              # AI辅助服务（文本润色、关键词提取、标题优化）
└── sql                     # 数据库脚本
```

## 核心功能

### 1. 网关服务（gateway-server）
- 统一入口，路由转发
- 跨域处理
- JWT 鉴权（支持师生角色）
- Sentinel 限流（适配校园高峰访问）

### 2. 用户服务（user-service）
- 用户注册/登录（支持学生、教师、管理员角色）
- 用户信息管理
- 关注/粉丝功能
- 协同者权限管理
- 个人主页展示

### 3. 文章服务（article-service）
- 文章发布/编辑/上下架
- 分类管理（学习笔记、校园活动、学术交流、生活分享）
- 标签系统
- Redis 多级缓存
- 分布式锁控制协同编辑冲突
- 协同创作管理
- 编辑记录管理与版本回溯

### 4. 评论服务（comment-service）
- 多级评论
- 评论点赞
- RocketMQ 异步处理

### 5. 互动服务（interact-service）
- 文章点赞/收藏
- 阅读计数
- Redis 高并发计数

### 6. 搜索服务（search-service）
- ElasticSearch 全文搜索
- 高亮显示
- 数据同步

### 7. AI 辅助服务（ai-service）
- 文本润色
- 关键词提取与标签推荐
- 标题优化与摘要生成
- OpenFeign 远程调用
- 异常处理与降级兜底

## 数据库表设计

| 表名 | 说明 |
|------|------|
| user | 用户表 |
| user_follow | 用户关注表 |
| category | 分类表 |
| tag | 标签表 |
| article | 文章表 |
| article_tag | 文章标签关联表 |
| collaborate_article | 协同创作关联表 |
| edit_history | 编辑历史表 |
| comment | 评论表 |
| comment_like | 评论点赞表 |
| interact_like | 文章点赞表 |
| interact_collect | 文章收藏表 |
| user_behavior | 用户行为日志表 |

## 快速开始

### 环境要求
- JDK 17+
- MySQL 8.0+
- Redis 6.0+
- Nacos 2.0+
- RocketMQ 4.9+
- ElasticSearch 8.0+

### 启动步骤

1. **初始化数据库**
   ```bash
   # 执行 sql/campus_blog.sql
   ```

2. **启动 Nacos**
   ```bash
   # 单机启动
   sh startup.sh -m standalone
   ```

3. **启动 Redis**
   ```bash
   redis-server
   ```

4. **启动各微服务**
   按以下顺序启动：
   - gateway-server
   - user-service
   - article-service
   - comment-service
   - interact-service
   - search-service
   - ai-service

5. **访问 API 文档**
   - 网关地址：http://localhost:8888
   - 各服务 API 文档：http://localhost:{port}/doc.html

## 端口分配

| 服务 | 端口 |
|------|------|
| gateway-server | 8888 |
| user-service | 8001 |
| article-service | 8002 |
| comment-service | 8003 |
| interact-service | 8004 |
| search-service | 8005 |
| ai-service | 8006 |
| Nacos | 8848 |
| Sentinel Dashboard | 8858 |

## 配置说明

### Nacos 配置
各服务从 Nacos 拉取配置，配置文件格式：`{service-name}.yaml`

### Sentinel 规则
Sentinel 限流规则配置在 Nacos 中，Data ID：`gateway-server-flow-rules`

## 核心技术实现

### 分布式事务（Seata）
- AT 模式保证一致性
- 文章发布流程：发布 → 更新统计 → 同步搜索
- 协同创作流程：发起 → 关联协同者 → 分配权限

### 流量控制（Sentinel）
- 网关层限流
- 热点参数限流
- 系统保护规则
- 熔断降级

### 消息队列（RocketMQ）
- 异步解耦
- 高并发削峰
- 协同编辑记录同步
- AI 辅助结果异步返回

### 缓存与分布式锁（Redis）
- 多级缓存（本地缓存 + Redis）
- 分布式锁控制协同编辑冲突
- 高并发计数（点赞、阅读、收藏）
- 缓存雪崩/击穿/穿透解决方案

### AI 辅助与协同创作
- 接入百度/阿里云 AI 接口
- 封装为独立服务
- Redis 分布式锁控制编辑冲突
- RocketMQ 异步同步编辑记录
- 支持版本回溯
- 细粒度权限控制（发起者、编辑者、只读）

## 开发规范

### 代码规范
- 使用 Lombok 简化代码
- 使用 MyBatis-Plus 简化 CRUD
- 使用 OpenFeign 进行服务间调用
- 统一使用 R 作为返回结果

### Git 提交规范
- feat：新功能
- fix：修复 bug
- docs：文档更新
- style：代码格式调整
- refactor：重构
- test：测试相关
- chore：构建/工具相关

## 许可证

MIT License
