<script setup>
/**
 * CSDN风格首页
 * 包含轮播图、推荐文章、分类侧边栏、热门排行等
 */
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { getRecommendArticles, getHotAuthors, getHotArticles } from '../../api/article'

const router = useRouter()

// 轮播图数据
const banners = ref([
  { id: 1, title: '2024技术趋势报告', image: 'https://picsum.photos/870/300?random=1', link: '/article/1' },
  { id: 2, title: 'Vue3实战开发指南', image: 'https://picsum.photos/870/300?random=2', link: '/article/2' },
  { id: 3, title: '云原生架构最佳实践', image: 'https://picsum.photos/870/300?random=3', link: '/article/3' }
])

// 当前轮播索引
const currentBanner = ref(0)

// 推荐文章数据
const recommendArticles = ref([])

// 热门作者榜
const hotAuthors = ref([])

// 热门文章排行
const hotArticles = ref([])

// 分类数据
const categories = ref([
  { id: 1, name: '前端', icon: '🌐', count: 12580 },
  { id: 2, name: '后端', icon: '⚙️', count: 9870 },
  { id: 3, name: '移动开发', icon: '📱', count: 5430 },
  { id: 4, name: '云原生', icon: '☁️', count: 4560 },
  { id: 5, name: '人工智能', icon: '🤖', count: 3450 },
  { id: 6, name: '大数据', icon: '📊', count: 2890 },
  { id: 7, name: '区块链', icon: '🔗', count: 1560 },
  { id: 8, name: '运维', icon: '🔧', count: 3240 }
])

// 轮播图定时器
let bannerTimer = null

// 切换轮播图
const changeBanner = (index) => {
  currentBanner.value = index
}

// 自动轮播
const startBannerAuto = () => {
  bannerTimer = setInterval(() => {
    currentBanner.value = (currentBanner.value + 1) % banners.value.length
  }, 4000)
}

// 跳转文章详情
const goToArticle = (id) => {
  router.push(`/article/${id}`)
}

// 跳转文章列表
const goToArticleList = (category) => {
  router.push({ path: '/article-list', query: { category } })
}

// 加载首页数据
const loadHomeData = async () => {
  try {
    // 加载推荐文章
    const recommendRes = await getRecommendArticles(10)
    if (recommendRes.code === 200 && recommendRes.data) {
      recommendArticles.value = recommendRes.data.map(item => ({
        id: item.id,
        title: item.title,
        desc: item.summary,
        author: item.userId ? '作者' + item.userId : '技术达人',
        avatar: `https://picsum.photos/32/32?random=${item.id}`,
        date: item.publishTime || '2024-01-01',
        views: item.viewCount || 0,
        likes: item.likeCount || 0,
        comments: item.commentCount || 0,
        cover: item.cover || `https://picsum.photos/180/120?random=${item.id}`
      }))
    }
    
    // 加载热门作者
    const authorsRes = await getHotAuthors(5)
    if (authorsRes.code === 200 && authorsRes.data) {
      hotAuthors.value = authorsRes.data
    }
    
    // 加载热门文章排行
    const articlesRes = await getHotArticles(10)
    if (articlesRes.code === 200 && articlesRes.data) {
      hotArticles.value = articlesRes.data
    }
  } catch (error) {
    console.error('加载首页数据失败:', error)
    // 如果失败，加载默认数据
    loadDefaultData()
  }
}

// 加载默认数据
const loadDefaultData = () => {
  // 默认推荐文章
  recommendArticles.value = [
    {
      id: 1,
      title: '深入理解Vue3组合式API：从原理到实战',
      desc: '本文将从原理出发，详细讲解Vue3组合式API的设计理念，并通过丰富的示例帮助读者掌握其使用方法...',
      author: '前端小张',
      avatar: 'https://picsum.photos/32/32?random=10',
      date: '2024-01-15',
      views: 25890,
      likes: 856,
      comments: 128,
      cover: 'https://picsum.photos/180/120?random=4'
    },
    {
      id: 2,
      title: '微服务架构设计：从单体到分布式的演进之路',
      desc: '微服务架构已成为现代软件开发的主流，本文将带你深入了解微服务架构的核心概念和设计原则...',
      author: '架构师老王',
      avatar: 'https://picsum.photos/32/32?random=11',
      date: '2024-01-14',
      views: 18456,
      likes: 623,
      comments: 89,
      cover: 'https://picsum.photos/180/120?random=5'
    },
    {
      id: 3,
      title: 'TypeScript高级技巧：提升代码质量的10个方法',
      desc: 'TypeScript在大型项目中扮演着越来越重要的角色，本文将分享10个实用的高级技巧...',
      author: 'TS达人',
      avatar: 'https://picsum.photos/32/32?random=12',
      date: '2024-01-13',
      views: 12789,
      likes: 456,
      comments: 56,
      cover: 'https://picsum.photos/180/120?random=6'
    },
    {
      id: 4,
      title: 'React Hooks完全指南：从useState到自定义Hook',
      desc: 'React Hooks彻底改变了我们编写React组件的方式，本文将全面介绍各种Hooks的使用场景...',
      author: 'React爱好者',
      avatar: 'https://picsum.photos/32/32?random=13',
      date: '2024-01-12',
      views: 21345,
      likes: 789,
      comments: 102,
      cover: 'https://picsum.photos/180/120?random=7'
    },
    {
      id: 5,
      title: 'Kubernetes入门到实践：云原生应用部署指南',
      desc: 'K8s已经成为容器编排的事实标准，本文将从基础概念开始，一步步带你掌握Kubernetes...',
      author: '云原生专家',
      avatar: 'https://picsum.photos/32/32?random=14',
      date: '2024-01-11',
      views: 32567,
      likes: 1024,
      comments: 167,
      cover: 'https://picsum.photos/180/120?random=8'
    }
  ]
  
  // 默认热门作者
  hotAuthors.value = [
    { rank: 1, userId: 1, nickname: '技术达人', avatar: 'https://picsum.photos/32/32?random=21', articleCount: 25, followerCount: 520, likeCount: 1890, bio: '热爱技术分享，专注于前端开发' },
    { rank: 2, userId: 2, nickname: '创新小能手', avatar: 'https://picsum.photos/32/32?random=22', articleCount: 18, followerCount: 412, likeCount: 1234, bio: '分享学习笔记和经验' },
    { rank: 3, userId: 3, nickname: '代码高手', avatar: 'https://picsum.photos/32/32?random=23', articleCount: 22, followerCount: 389, likeCount: 1567, bio: '后端开发专家' },
    { rank: 4, userId: 4, nickname: '算法大师', avatar: 'https://picsum.photos/32/32?random=24', articleCount: 15, followerCount: 356, likeCount: 987, bio: '算法竞赛冠军' },
    { rank: 5, userId: 5, nickname: '架构专家', avatar: 'https://picsum.photos/32/32?random=25', articleCount: 19, followerCount: 423, likeCount: 1345, bio: '系统架构师' }
  ]
  
  // 默认热门文章
  hotArticles.value = [
    { rank: 1, articleId: 1, title: '2024年Web开发技术栈趋势分析', views: 98765, isHot: true },
    { rank: 2, articleId: 2, title: 'Java面试必问：HashMap源码深入解析', views: 87654, isHot: true },
    { rank: 3, articleId: 3, title: 'Python数据分析实战：从入门到精通', views: 76543, isHot: false },
    { rank: 4, articleId: 4, title: '微服务架构落地实践完整指南', views: 65432, isHot: false },
    { rank: 5, articleId: 5, title: 'Docker容器化部署最佳实践', views: 54321, isHot: false },
    { rank: 6, articleId: 6, title: 'Git高级技巧：提升团队协作效率', views: 43210, isHot: false },
    { rank: 7, articleId: 7, title: 'MySQL索引优化完全指南', views: 32109, isHot: false }
  ]
}

onMounted(() => {
  startBannerAuto()
  loadHomeData()
})
</script>

<template>
  <div class="home-page">
    <div class="page-container">
      <!-- 左侧主内容区 70% -->
      <div class="main-section">
        <!-- 轮播图区域 -->
        <div class="banner-section">
          <div class="banner-wrapper">
            <div 
              v-for="(banner, index) in banners" 
              :key="banner.id"
              class="banner-slide"
              :class="{ active: index === currentBanner }"
            >
              <img :src="banner.image" :alt="banner.title" class="banner-image" />
              <div class="banner-info">
                <div class="banner-title">{{ banner.title }}</div>
              </div>
            </div>
            <div class="banner-dots">
              <span 
                v-for="(banner, index) in banners"
                :key="banner.id"
                class="dot"
                :class="{ active: index === currentBanner }"
                @click="changeBanner(index)"
              ></span>
            </div>
          </div>
        </div>

        <!-- 分类导航 -->
        <div class="category-nav">
          <div class="category-list">
            <div 
              v-for="cat in categories" 
              :key="cat.id"
              class="category-item"
              @click="goToArticleList(cat.name)"
            >
              <span class="category-icon">{{ cat.icon }}</span>
              <span class="category-name">{{ cat.name }}</span>
              <span class="category-count">{{ cat.count }}篇</span>
            </div>
          </div>
        </div>

        <!-- 推荐文章区域 -->
        <div class="articles-section">
          <div class="section-header">
            <h3 class="section-title">推荐文章</h3>
            <div class="section-tabs">
              <span class="tab-item active">精选</span>
              <span class="tab-item">最新</span>
              <span class="tab-item">热门</span>
            </div>
          </div>

          <div class="articles-list">
            <article 
              v-for="article in recommendArticles" 
              :key="article.id"
              class="article-card"
              @click="goToArticle(article.id)"
            >
              <div class="article-cover">
                <img :src="article.cover" :alt="article.title" class="cover-image" />
              </div>
              <div class="article-content">
                <h4 class="article-title">{{ article.title }}</h4>
                <p class="article-desc">{{ article.desc }}</p>
                <div class="article-meta">
                  <div class="author-info">
                    <img :src="article.avatar" :alt="article.author" class="author-avatar" />
                    <span class="author-name">{{ article.author }}</span>
                    <span class="article-date">{{ article.date }}</span>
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

          <!-- 加载更多 -->
          <div class="load-more">
            <button class="load-more-btn">查看更多文章</button>
          </div>
        </div>
      </div>

      <!-- 右侧侧边栏 30% -->
      <div class="side-section">
        <!-- 热门作者榜 -->
        <div class="side-card">
          <div class="side-card-header">
            <h4 class="side-card-title">
              <svg viewBox="0 0 24 24" width="16" height="16" fill="#213d76">
                <path d="M12 12c2.21 0 4-1.79 4-4s-1.79-4-4-4-4 1.79-4 4 1.79 4-4 4zm0 2c-2.67 0-8 1.34-8 4v2h16v-2c0-2.66-5.33-4-8-4z"></path>
              </svg>
              热门作者榜
            </h4>
            <span class="side-card-more">更多 ›</span>
          </div>
          <div class="author-rank-list">
            <div v-for="author in hotAuthors" :key="author.rank" class="author-rank-item">
              <span class="rank-number" :class="{ top: author.rank <= 3 }">{{ author.rank }}</span>
              <img :src="author.avatar" :alt="author.nickname" class="author-avatar-small" />
              <div class="author-info-small">
                <span class="author-name-small">{{ author.nickname }}</span>
                <span class="author-desc">原创 {{ author.articleCount }}篇 · {{ author.followerCount }}粉丝</span>
                <span class="author-bio">{{ author.bio }}</span>
              </div>
            </div>
          </div>
        </div>

        <!-- 热门文章排行 -->
        <div class="side-card">
          <div class="side-card-header">
            <h4 class="side-card-title">
              <svg viewBox="0 0 24 24" width="16" height="16" fill="#213d76">
                <path d="M7.5 21H2V9h5.5v12zm7.25-18h-5.5v18h5.5V3zM22 11h-5.5v10H22V11z"></path>
              </svg>
              热门排行
            </h4>
          </div>
          <div class="hot-rank-list">
            <div 
              v-for="item in hotArticles" 
              :key="item.rank"
              class="hot-rank-item"
              @click="goToArticle(item.articleId)"
            >
              <span class="rank-number" :class="{ top: item.rank <= 3, hot: item.isHot }">
                {{ item.rank }}
              </span>
              <div class="rank-content">
                <span class="rank-title">{{ item.title }}</span>
                <span class="rank-views">{{ item.views }}阅读</span>
              </div>
            </div>
          </div>
        </div>

        <!-- 广告位 -->
        <div class="side-card ad-card">
          <div class="ad-placeholder">
            <span>广告位</span>
          </div>
        </div>

        <!-- 技术标签 -->
        <div class="side-card">
          <div class="side-card-header">
            <h4 class="side-card-title">
              <svg viewBox="0 0 24 24" width="16" height="16" fill="#213d76">
                <path d="M17.63 5.84C17.27 5.33 16.67 5 16 5L5 5.01C3.9 5.01 3 5.9 3 7v10c0 1.1.9 1.99 2 1.99L16 19c.67 0 1.27-.33 1.63-.84L22 12l-4.37-6.16z"></path>
              </svg>
              技术标签
            </h4>
          </div>
          <div class="tag-cloud">
            <span class="tag-item hot">Vue</span>
            <span class="tag-item">React</span>
            <span class="tag-item hot">Java</span>
            <span class="tag-item">Python</span>
            <span class="tag-item">TypeScript</span>
            <span class="tag-item">JavaScript</span>
            <span class="tag-item hot">SpringBoot</span>
            <span class="tag-item">MySQL</span>
            <span class="tag-item">Redis</span>
            <span class="tag-item">Kubernetes</span>
            <span class="tag-item">Docker</span>
            <span class="tag-item">Node.js</span>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<style scoped>
.home-page {
  width: 100%;
  padding-top: 24px;
}

.page-container {
  width: 1400px;
  margin: 0 auto;
  display: flex;
  gap: 24px;
}

/* 左侧主内容区 70% */
.main-section {
  width: 980px;
  flex-shrink: 0;
}

/* 轮播图 */
.banner-section {
  margin-bottom: 24px;
}

.banner-wrapper {
  width: 100%;
  height: 300px;
  border-radius: 8px;
  overflow: hidden;
  position: relative;
  background: #fff;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.06);
}

.banner-slide {
  position: absolute;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  opacity: 0;
  transition: opacity 0.5s ease;
}

.banner-slide.active {
  opacity: 1;
}

.banner-image {
  width: 100%;
  height: 100%;
  object-fit: cover;
}

.banner-info {
  position: absolute;
  bottom: 0;
  left: 0;
  right: 0;
  padding: 20px 24px;
  background: linear-gradient(transparent, rgba(0, 0, 0, 0.6));
}

.banner-title {
  font-size: 20px;
  font-weight: 600;
  color: #fff;
}

.banner-dots {
  position: absolute;
  bottom: 16px;
  right: 24px;
  display: flex;
  gap: 8px;
}

.dot {
  width: 8px;
  height: 8px;
  border-radius: 50%;
  background: rgba(255, 255, 255, 0.4);
  cursor: pointer;
  transition: all 0.3s;
}

.dot.active {
  width: 24px;
  border-radius: 4px;
  background: #fff;
}

/* 分类导航 */
.category-nav {
  background: #fff;
  border-radius: 8px;
  padding: 20px 24px;
  margin-bottom: 24px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.06);
}

.category-list {
  display: flex;
  flex-wrap: wrap;
  gap: 12px;
}

.category-item {
  display: flex;
  align-items: center;
  gap: 8px;
  padding: 10px 18px;
  background: #f7f8fa;
  border-radius: 6px;
  cursor: pointer;
  transition: all 0.2s;
}

.category-item:hover {
  background: #eff4ff;
  transform: translateY(-2px);
}

.category-icon {
  font-size: 18px;
}

.category-name {
  font-size: 14px;
  font-weight: 500;
  color: #1d2129;
}

.category-count {
  font-size: 12px;
  color: #86909c;
}

/* 文章区域 */
.articles-section {
  background: #fff;
  border-radius: 8px;
  padding: 24px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.06);
}

.section-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 20px;
  padding-bottom: 16px;
  border-bottom: 1px solid #f0f0f0;
}

.section-title {
  font-size: 18px;
  font-weight: 600;
  color: #1d2129;
  margin: 0;
}

.section-tabs {
  display: flex;
  gap: 24px;
}

.tab-item {
  font-size: 14px;
  color: #86909c;
  cursor: pointer;
  transition: color 0.2s;
}

.tab-item:hover {
  color: #213d76;
}

.tab-item.active {
  color: #213d76;
  font-weight: 500;
  position: relative;
}

.tab-item.active::after {
  content: '';
  position: absolute;
  bottom: -16px;
  left: 0;
  right: 0;
  height: 2px;
  background: #213d76;
}

/* 文章列表 */
.articles-list {
  display: flex;
  flex-direction: column;
  gap: 20px;
}

.article-card {
  display: flex;
  gap: 18px;
  padding: 16px;
  border-radius: 6px;
  cursor: pointer;
  transition: all 0.2s;
}

.article-card:hover {
  background: #f7f8fa;
}

.article-cover {
  width: 180px;
  height: 120px;
  flex-shrink: 0;
  border-radius: 6px;
  overflow: hidden;
}

.cover-image {
  width: 100%;
  height: 100%;
  object-fit: cover;
}

.article-content {
  flex: 1;
  display: flex;
  flex-direction: column;
}

.article-title {
  font-size: 16px;
  font-weight: 600;
  color: #1d2129;
  margin: 0 0 8px;
  line-height: 1.5;
  display: -webkit-box;
  -webkit-line-clamp: 2;
  -webkit-box-orient: vertical;
  overflow: hidden;
}

.article-card:hover .article-title {
  color: #213d76;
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

.article-meta {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-top: auto;
}

.author-info {
  display: flex;
  align-items: center;
  gap: 8px;
}

.author-avatar {
  width: 24px;
  height: 24px;
  border-radius: 50%;
  object-fit: cover;
}

.author-name {
  font-size: 13px;
  color: #4e5969;
}

.article-date {
  font-size: 12px;
  color: #86909c;
}

.article-stats {
  display: flex;
  align-items: center;
  gap: 16px;
}

.stat-item {
  display: flex;
  align-items: center;
  gap: 4px;
  font-size: 12px;
  color: #86909c;
}

/* 加载更多 */
.load-more {
  margin-top: 24px;
  text-align: center;
}

.load-more-btn {
  padding: 10px 32px;
  background: #fff;
  border: 1px solid #e5e6eb;
  border-radius: 20px;
  font-size: 14px;
  color: #4e5969;
  cursor: pointer;
  transition: all 0.2s;
}

.load-more-btn:hover {
  background: #f7f8fa;
  border-color: #213d76;
  color: #213d76;
}

/* 右侧侧边栏 30% */
.side-section {
  width: 396px;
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
  display: flex;
  align-items: center;
  gap: 6px;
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

/* 作者排行榜 */
.author-rank-list {
  display: flex;
  flex-direction: column;
  gap: 14px;
}

.author-rank-item {
  display: flex;
  align-items: center;
  gap: 12px;
}

.rank-number {
  width: 20px;
  font-size: 14px;
  font-weight: 600;
  color: #86909c;
  text-align: center;
}

.rank-number.top {
  color: #ff7d00;
}

.author-avatar-small {
  width: 32px;
  height: 32px;
  border-radius: 50%;
  object-fit: cover;
}

.author-info-small {
  display: flex;
  flex-direction: column;
  gap: 2px;
}

.author-name-small {
  font-size: 13px;
  color: #1d2129;
}

.author-desc {
  font-size: 12px;
  color: #86909c;
}

.author-bio {
  font-size: 11px;
  color: #a9a9a9;
  margin-top: 2px;
  display: -webkit-box;
  -webkit-line-clamp: 1;
  -webkit-box-orient: vertical;
  overflow: hidden;
}

/* 热门排行 */
.hot-rank-list {
  display: flex;
  flex-direction: column;
  gap: 14px;
}

.hot-rank-item {
  display: flex;
  gap: 12px;
  cursor: pointer;
  transition: all 0.2s;
}

.hot-rank-item:hover .rank-title {
  color: #213d76;
}

.rank-number.hot {
  color: #f53f3f;
}

.rank-content {
  flex: 1;
  display: flex;
  flex-direction: column;
  gap: 4px;
}

.rank-title {
  font-size: 13px;
  color: #1d2129;
  line-height: 1.5;
  display: -webkit-box;
  -webkit-line-clamp: 2;
  -webkit-box-orient: vertical;
  overflow: hidden;
}

.rank-views {
  font-size: 12px;
  color: #86909c;
}

/* 广告卡片 */
.ad-card {
  padding: 0;
  overflow: hidden;
}

.ad-placeholder {
  width: 100%;
  height: 200px;
  background: linear-gradient(135deg, #f0f0f0, #e0e0e0);
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 14px;
  color: #86909c;
}

/* 技术标签 */
.tag-cloud {
  display: flex;
  flex-wrap: wrap;
  gap: 10px;
}

.tag-item {
  padding: 6px 14px;
  background: #f7f8fa;
  border-radius: 4px;
  font-size: 13px;
  color: #4e5969;
  cursor: pointer;
  transition: all 0.2s;
}

.tag-item:hover {
  background: #eff4ff;
  color: #213d76;
}

.tag-item.hot {
  background: #fff7e6;
  color: #ff7d00;
}

.tag-item.hot:hover {
  background: #fff0d9;
}
</style>
