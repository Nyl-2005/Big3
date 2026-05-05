<script setup>
/**
 * CSDN风格文章列表页
 * 包含左侧分类、中间文章列表、右侧侧边栏
 */
import { ref, computed, onMounted } from 'vue'
import { useRouter, useRoute } from 'vue-router'

const router = useRouter()
const route = useRoute()

// 搜索关键词
const searchKeyword = computed(() => route.query.keyword || '')
const activeCategory = ref(route.query.category || 'all')

// 文章数据
const articles = ref([
  {
    id: 1,
    title: '深入理解Vue3组合式API：从原理到实战开发',
    desc: '本文将从原理出发，详细讲解Vue3组合式API的设计理念，并通过丰富的示例帮助读者掌握其使用方法，让你在项目中能够灵活运用...',
    author: '前端小张',
    avatar: 'https://picsum.photos/32/32?random=101',
    date: '2024-01-15',
    views: 25890,
    likes: 856,
    comments: 128,
    cover: 'https://picsum.photos/200/140?random=101',
    tags: ['Vue', '前端', 'JavaScript'],
    isOriginal: true,
    isTop: true
  },
  {
    id: 2,
    title: '微服务架构设计：从单体到分布式的演进之路',
    desc: '微服务架构已成为现代软件开发的主流，本文将带你深入了解微服务架构的核心概念和设计原则，以及如何在实际项目中落地...',
    author: '架构师老王',
    avatar: 'https://picsum.photos/32/32?random=102',
    date: '2024-01-14',
    views: 18456,
    likes: 623,
    comments: 89,
    cover: 'https://picsum.photos/200/140?random=102',
    tags: ['微服务', '架构', '后端'],
    isOriginal: true,
    isTop: false
  },
  {
    id: 3,
    title: 'TypeScript高级技巧：提升代码质量的10个实用方法',
    desc: 'TypeScript在大型项目中扮演着越来越重要的角色，本文将分享10个实用的高级技巧，帮助你写出更加健壮、可维护的代码...',
    author: 'TS达人',
    avatar: 'https://picsum.photos/32/32?random=103',
    date: '2024-01-13',
    views: 12789,
    likes: 456,
    comments: 56,
    cover: 'https://picsum.photos/200/140?random=103',
    tags: ['TypeScript', 'JavaScript', '前端'],
    isOriginal: false,
    isTop: false
  },
  {
    id: 4,
    title: 'React Hooks完全指南：从useState到自定义Hook开发',
    desc: 'React Hooks彻底改变了我们编写React组件的方式，本文将全面介绍各种Hooks的使用场景，从基础到高级，助你成为React高手...',
    author: 'React爱好者',
    avatar: 'https://picsum.photos/32/32?random=104',
    date: '2024-01-12',
    views: 21345,
    likes: 789,
    comments: 102,
    cover: 'https://picsum.photos/200/140?random=104',
    tags: ['React', '前端', 'JavaScript'],
    isOriginal: true,
    isTop: false
  },
  {
    id: 5,
    title: 'Kubernetes入门到实践：云原生应用部署完全指南',
    desc: 'K8s已经成为容器编排的事实标准，本文将从基础概念开始，一步步带你掌握Kubernetes，让你能够独立完成云原生应用的部署...',
    author: '云原生专家',
    avatar: 'https://picsum.photos/32/32?random=105',
    date: '2024-01-11',
    views: 32567,
    likes: 1024,
    comments: 167,
    cover: 'https://picsum.photos/200/140?random=105',
    tags: ['Kubernetes', '云原生', 'Docker'],
    isOriginal: true,
    isTop: false
  },
  {
    id: 6,
    title: 'Java并发编程实战：深入理解线程池原理与优化',
    desc: '线程池是Java并发编程中最常用的工具之一，本文将深入分析线程池的实现原理，以及如何根据业务场景进行优化配置...',
    author: 'Java老兵',
    avatar: 'https://picsum.photos/32/32?random=106',
    date: '2024-01-10',
    views: 45678,
    likes: 1567,
    comments: 234,
    cover: 'https://picsum.photos/200/140?random=106',
    tags: ['Java', '后端', '并发'],
    isOriginal: true,
    isTop: false
  }
])

// 分类列表
const categories = ref([
  { id: 'all', name: '全部', icon: '📚' },
  { id: 'frontend', name: '前端', icon: '🌐' },
  { id: 'backend', name: '后端', icon: '⚙️' },
  { id: 'mobile', name: '移动开发', icon: '📱' },
  { id: 'cloud', name: '云原生', icon: '☁️' },
  { id: 'ai', name: '人工智能', icon: '🤖' },
  { id: 'bigdata', name: '大数据', icon: '📊' },
  { id: 'blockchain', name: '区块链', icon: '🔗' }
])

// 排序选项
const sortOptions = [
  { id: 'new', name: '最新' },
  { id: 'hot', name: '最热' },
  { id: 'recommend', name: '推荐' }
]

const activeSort = ref('new')

// 分页
const currentPage = ref(1)
const pageSize = 15
const total = ref(150)

// 切换分类
const changeCategory = (catId) => {
  activeCategory.value = catId
  currentPage.value = 1
  router.push({ path: '/article-list', query: { category: catId } })
}

// 切换排序
const changeSort = (sortId) => {
  activeSort.value = sortId
}

// 跳转文章详情
const goToArticle = (id) => {
  router.push(`/article/${id}`)
}

// 分页变化
const handlePageChange = (page) => {
  currentPage.value = page
  window.scrollTo({ top: 0, behavior: 'smooth' })
}
</script>

<template>
  <div class="article-list-page">
    <div class="page-container">
      <!-- 左侧分类导航 -->
      <div class="left-sidebar">
        <div class="category-card">
          <div class="category-card-header">
            <h4 class="category-card-title">文章分类</h4>
          </div>
          <div class="category-list-sidebar">
            <div 
              v-for="cat in categories" 
              :key="cat.id"
              class="category-item-sidebar"
              :class="{ active: activeCategory === cat.id }"
              @click="changeCategory(cat.id)"
            >
              <span class="category-icon-sidebar">{{ cat.icon }}</span>
              <span class="category-name-sidebar">{{ cat.name }}</span>
            </div>
          </div>
        </div>

        <!-- 标签云 -->
        <div class="tag-cloud-card">
          <div class="tag-cloud-header">
            <h4 class="tag-cloud-title">热门标签</h4>
          </div>
          <div class="tag-cloud-list">
            <span class="tag-cloud-item hot">Vue</span>
            <span class="tag-cloud-item">React</span>
            <span class="tag-cloud-item hot">Java</span>
            <span class="tag-cloud-item">Python</span>
            <span class="tag-cloud-item">TypeScript</span>
            <span class="tag-cloud-item">SpringBoot</span>
            <span class="tag-cloud-item">MySQL</span>
            <span class="tag-cloud-item">Redis</span>
            <span class="tag-cloud-item">Docker</span>
          </div>
        </div>
      </div>

      <!-- 中间主内容区 -->
      <div class="main-content-area">
        <!-- 搜索和筛选栏 -->
        <div class="filter-bar">
          <div class="filter-left">
            <span v-if="searchKeyword" class="search-tip">
              搜索 " {{ searchKeyword }} " 的结果
            </span>
          </div>
          <div class="filter-right">
            <div class="sort-options">
              <span 
                v-for="sort in sortOptions" 
                :key="sort.id"
                class="sort-option"
                :class="{ active: activeSort === sort.id }"
                @click="changeSort(sort.id)"
              >
                {{ sort.name }}
              </span>
            </div>
          </div>
        </div>

        <!-- 文章列表 -->
        <div class="articles-list-container">
          <article 
            v-for="article in articles" 
            :key="article.id"
            class="article-item"
            @click="goToArticle(article.id)"
          >
            <!-- 置顶标识 -->
            <div v-if="article.isTop" class="top-badge">
              <svg viewBox="0 0 24 24" width="14" height="14" fill="currentColor">
                <path d="M12 2L1 21h22L12 2zm0 3.83L19.13 19H4.87L12 5.83zM11 10v4h2v-4h-2zm0 6v2h2v-2h-2z"></path>
              </svg>
              置顶
            </div>
            
            <div class="article-cover-area">
              <img :src="article.cover" :alt="article.title" class="article-cover-img" />
            </div>
            
            <div class="article-info-area">
              <div class="article-title-row">
                <h3 class="article-title">
                  <span v-if="article.isOriginal" class="original-tag">原创</span>
                  {{ article.title }}
                </h3>
              </div>
              
              <p class="article-desc">{{ article.desc }}</p>
              
              <div class="article-tags">
                <span v-for="tag in article.tags" :key="tag" class="article-tag">
                  {{ tag }}
                </span>
              </div>
              
              <div class="article-bottom">
                <div class="article-author">
                  <img :src="article.avatar" :alt="article.author" class="article-author-avatar" />
                  <span class="article-author-name">{{ article.author }}</span>
                  <span class="article-time">{{ article.date }}</span>
                </div>
                <div class="article-stats">
                  <span class="stat-item">
                    <svg viewBox="0 0 24 24" width="14" height="14" fill="currentColor">
                      <path d="M1 12s4-8 11-8 11 8 11 8-4 8-11 8-11-8-11-8z"></path>
                      <circle cx="12" cy="12" r="3"></circle>
                    </svg>
                    {{ article.views }}
                  </span>
                  <span class="stat-item">
                    <svg viewBox="0 0 24 24" width="14" height="14" fill="currentColor">
                      <path d="M20.84 4.61a5.5 5.5 0 0 0-7.78 0L12 5.67l-1.06-1.06a5.5 5.5 0 0 0-7.78 7.78l1.06 1.06L12 21.23l7.78-7.78 1.06-1.06a5.5 5.5 0 0 0 0-7.78z"></path>
                    </svg>
                    {{ article.likes }}
                  </span>
                  <span class="stat-item">
                    <svg viewBox="0 0 24 24" width="14" height="14" fill="currentColor">
                      <path d="M21 15a2 2 0 0 1-2 2H7l-4 4V5a2 2 0 0 1 2-2h14a2 2 0 0 1 2 2z"></path>
                    </svg>
                    {{ article.comments }}
                  </span>
                </div>
              </div>
            </div>
          </article>
        </div>

        <!-- 分页 -->
        <div class="pagination-container">
          <div class="pagination">
            <button 
              class="page-btn"
              :disabled="currentPage === 1"
              @click="handlePageChange(currentPage - 1)"
            >
              上一页
            </button>
            <button 
              v-for="page in 5" 
              :key="page"
              class="page-btn"
              :class="{ active: currentPage === page }"
              @click="handlePageChange(page)"
            >
              {{ page }}
            </button>
            <span class="page-more">...</span>
            <button 
              class="page-btn"
              @click="handlePageChange(10)"
            >
              10
            </button>
            <button 
              class="page-btn"
              @click="handlePageChange(currentPage + 1)"
            >
              下一页
            </button>
          </div>
        </div>
      </div>

      <!-- 右侧侧边栏 -->
      <div class="right-sidebar">
        <!-- 推荐作者 -->
        <div class="side-card">
          <div class="side-card-header">
            <h4 class="side-card-title">推荐作者</h4>
            <span class="side-card-more">换一批</span>
          </div>
          <div class="recommend-author-list">
            <div v-for="i in 5" :key="i" class="recommend-author-item">
              <img :src="`https://picsum.photos/40/40?random=${110 + i}`" :alt="`作者${i}`" class="recommend-author-avatar" />
              <div class="recommend-author-info">
                <span class="recommend-author-name">技术大牛{{ i }}号</span>
                <span class="recommend-author-stats">{{ 1000 + i * 100 }}粉丝 · {{ 50 + i * 10 }}篇</span>
              </div>
              <button class="follow-btn">+ 关注</button>
            </div>
          </div>
        </div>

        <!-- 热门文章 -->
        <div class="side-card">
          <div class="side-card-header">
            <h4 class="side-card-title">热门文章</h4>
          </div>
          <div class="hot-article-list">
            <div v-for="i in 6" :key="i" class="hot-article-item">
              <span class="hot-article-rank" :class="{ top: i <= 3 }">{{ i }}</span>
              <div class="hot-article-info">
                <span class="hot-article-title">技术文章标题示例{{ i }}：这是一篇关于技术分享的文章</span>
                <span class="hot-article-views">{{ 10000 - i * 1000 }}阅读</span>
              </div>
            </div>
          </div>
        </div>

        <!-- 公告 -->
        <div class="side-card notice-card">
          <div class="notice-content">
            <div class="notice-title">📢 社区公告</div>
            <div class="notice-text">欢迎来到C博客！创作优质内容，分享技术心得，让我们一起成长。</div>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<style scoped>
.article-list-page {
  width: 100%;
  padding-top: 24px;
}

.page-container {
  width: 1400px;
  margin: 0 auto;
  display: flex;
  gap: 24px;
}

/* 左侧分类导航 */
.left-sidebar {
  width: 220px;
  flex-shrink: 0;
}

.category-card {
  background: #fff;
  border-radius: 8px;
  padding: 20px 0;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.06);
  margin-bottom: 16px;
}

.category-card-header {
  padding: 0 20px 12px;
  border-bottom: 1px solid #f0f0f0;
  margin-bottom: 8px;
}

.category-card-title {
  font-size: 15px;
  font-weight: 600;
  color: #1d2129;
  margin: 0;
}

.category-list-sidebar {
  display: flex;
  flex-direction: column;
}

.category-item-sidebar {
  display: flex;
  align-items: center;
  gap: 10px;
  padding: 10px 20px;
  cursor: pointer;
  transition: all 0.2s;
}

.category-item-sidebar:hover {
  background: #f7f8fa;
}

.category-item-sidebar.active {
  background: #eff4ff;
}

.category-item-sidebar.active .category-name-sidebar {
  color: #213d76;
  font-weight: 500;
}

.category-icon-sidebar {
  font-size: 16px;
}

.category-name-sidebar {
  font-size: 14px;
  color: #4e5969;
}

/* 标签云 */
.tag-cloud-card {
  background: #fff;
  border-radius: 8px;
  padding: 20px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.06);
}

.tag-cloud-header {
  margin-bottom: 16px;
}

.tag-cloud-title {
  font-size: 15px;
  font-weight: 600;
  color: #1d2129;
  margin: 0;
}

.tag-cloud-list {
  display: flex;
  flex-wrap: wrap;
  gap: 8px;
}

.tag-cloud-item {
  padding: 5px 12px;
  background: #f7f8fa;
  border-radius: 4px;
  font-size: 13px;
  color: #4e5969;
  cursor: pointer;
  transition: all 0.2s;
}

.tag-cloud-item:hover {
  background: #eff4ff;
  color: #213d76;
}

.tag-cloud-item.hot {
  background: #fff7e6;
  color: #ff7d00;
}

/* 中间主内容区 */
.main-content-area {
  flex: 1;
  min-width: 0;
}

/* 筛选栏 */
.filter-bar {
  background: #fff;
  border-radius: 8px;
  padding: 16px 20px;
  margin-bottom: 16px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.06);
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.search-tip {
  font-size: 14px;
  color: #213d76;
}

.sort-options {
  display: flex;
  gap: 24px;
}

.sort-option {
  font-size: 14px;
  color: #86909c;
  cursor: pointer;
  transition: color 0.2s;
}

.sort-option:hover {
  color: #213d76;
}

.sort-option.active {
  color: #213d76;
  font-weight: 500;
}

/* 文章列表容器 */
.articles-list-container {
  background: #fff;
  border-radius: 8px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.06);
}

/* 文章列表项 */
.article-item {
  display: flex;
  gap: 20px;
  padding: 20px;
  border-bottom: 1px solid #f0f0f0;
  cursor: pointer;
  position: relative;
  transition: background 0.2s;
}

.article-item:last-child {
  border-bottom: none;
}

.article-item:hover {
  background: #f7f8fa;
}

.top-badge {
  position: absolute;
  top: 20px;
  left: 20px;
  display: flex;
  align-items: center;
  gap: 4px;
  padding: 3px 8px;
  background: #f53f3f;
  color: #fff;
  font-size: 12px;
  border-radius: 2px;
}

.article-cover-area {
  width: 200px;
  height: 140px;
  flex-shrink: 0;
  border-radius: 6px;
  overflow: hidden;
}

.article-cover-img {
  width: 100%;
  height: 100%;
  object-fit: cover;
}

.article-info-area {
  flex: 1;
  display: flex;
  flex-direction: column;
  min-width: 0;
}

.article-title-row {
  margin-bottom: 8px;
}

.article-title {
  font-size: 17px;
  font-weight: 600;
  color: #1d2129;
  margin: 0;
  line-height: 1.5;
  display: -webkit-box;
  -webkit-line-clamp: 2;
  -webkit-box-orient: vertical;
  overflow: hidden;
}

.article-item:hover .article-title {
  color: #213d76;
}

.original-tag {
  display: inline-block;
  padding: 2px 6px;
  background: #e8f3ff;
  color: #213d76;
  font-size: 12px;
  border-radius: 2px;
  margin-right: 6px;
  font-weight: 500;
}

.article-desc {
  font-size: 13px;
  color: #86909c;
  margin: 0 0 12px;
  line-height: 1.6;
  display: -webkit-box;
  -webkit-line-clamp: 2;
  -webkit-box-orient: vertical;
  overflow: hidden;
}

.article-tags {
  display: flex;
  gap: 8px;
  margin-bottom: 12px;
}

.article-tag {
  padding: 3px 10px;
  background: #f7f8fa;
  color: #4e5969;
  font-size: 12px;
  border-radius: 2px;
}

.article-bottom {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-top: auto;
}

.article-author {
  display: flex;
  align-items: center;
  gap: 8px;
}

.article-author-avatar {
  width: 24px;
  height: 24px;
  border-radius: 50%;
  object-fit: cover;
}

.article-author-name {
  font-size: 13px;
  color: #4e5969;
}

.article-time {
  font-size: 12px;
  color: #86909c;
}

.article-stats {
  display: flex;
  align-items: center;
  gap: 18px;
}

.stat-item {
  display: flex;
  align-items: center;
  gap: 4px;
  font-size: 12px;
  color: #86909c;
}

/* 分页 */
.pagination-container {
  background: #fff;
  border-radius: 8px;
  padding: 24px 20px;
  margin-top: 16px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.06);
  display: flex;
  justify-content: center;
}

.pagination {
  display: flex;
  align-items: center;
  gap: 8px;
}

.page-btn {
  min-width: 36px;
  height: 36px;
  padding: 0 12px;
  border: 1px solid #e5e6eb;
  background: #fff;
  border-radius: 4px;
  font-size: 14px;
  color: #4e5969;
  cursor: pointer;
  transition: all 0.2s;
  display: flex;
  align-items: center;
  justify-content: center;
}

.page-btn:hover:not(:disabled) {
  border-color: #213d76;
  color: #213d76;
}

.page-btn.active {
  background: #213d76;
  border-color: #213d76;
  color: #fff;
}

.page-btn:disabled {
  opacity: 0.5;
  cursor: not-allowed;
}

.page-more {
  color: #86909c;
  padding: 0 8px;
}

/* 右侧侧边栏 */
.right-sidebar {
  width: 280px;
  flex-shrink: 0;
  display: flex;
  flex-direction: column;
  gap: 16px;
}

.side-card {
  background: #fff;
  border-radius: 8px;
  padding: 20px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.06);
}

.side-card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 16px;
}

.side-card-title {
  font-size: 15px;
  font-weight: 600;
  color: #1d2129;
  margin: 0;
}

.side-card-more {
  font-size: 13px;
  color: #86909c;
  cursor: pointer;
  transition: color 0.2s;
}

.side-card-more:hover {
  color: #213d76;
}

/* 推荐作者 */
.recommend-author-list {
  display: flex;
  flex-direction: column;
  gap: 14px;
}

.recommend-author-item {
  display: flex;
  align-items: center;
  gap: 12px;
}

.recommend-author-avatar {
  width: 40px;
  height: 40px;
  border-radius: 50%;
  object-fit: cover;
}

.recommend-author-info {
  flex: 1;
  display: flex;
  flex-direction: column;
  gap: 2px;
  min-width: 0;
}

.recommend-author-name {
  font-size: 14px;
  color: #1d2129;
  font-weight: 500;
}

.recommend-author-stats {
  font-size: 12px;
  color: #86909c;
}

.follow-btn {
  padding: 5px 14px;
  background: #eff4ff;
  border: none;
  border-radius: 14px;
  font-size: 12px;
  color: #213d76;
  cursor: pointer;
  transition: all 0.2s;
  white-space: nowrap;
}

.follow-btn:hover {
  background: #213d76;
  color: #fff;
}

/* 热门文章 */
.hot-article-list {
  display: flex;
  flex-direction: column;
  gap: 14px;
}

.hot-article-item {
  display: flex;
  gap: 12px;
  cursor: pointer;
}

.hot-article-item:hover .hot-article-title {
  color: #213d76;
}

.hot-article-rank {
  width: 20px;
  font-size: 14px;
  font-weight: 600;
  color: #86909c;
  flex-shrink: 0;
}

.hot-article-rank.top {
  color: #ff7d00;
}

.hot-article-info {
  flex: 1;
  display: flex;
  flex-direction: column;
  gap: 4px;
  min-width: 0;
}

.hot-article-title {
  font-size: 13px;
  color: #1d2129;
  line-height: 1.5;
  display: -webkit-box;
  -webkit-line-clamp: 2;
  -webkit-box-orient: vertical;
  overflow: hidden;
  transition: color 0.2s;
}

.hot-article-views {
  font-size: 12px;
  color: #86909c;
}

/* 公告卡片 */
.notice-card {
  background: linear-gradient(135deg, #e8f3ff, #f0f7ff);
}

.notice-content {
  text-align: center;
}

.notice-title {
  font-size: 14px;
  font-weight: 600;
  color: #213d76;
  margin-bottom: 8px;
}

.notice-text {
  font-size: 13px;
  color: #4e5969;
  line-height: 1.6;
}
</style>
