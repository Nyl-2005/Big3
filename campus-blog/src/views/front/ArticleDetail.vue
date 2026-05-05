<script setup>
/**
 * CSDN风格文章详情页
 * 完全复刻CSDN文章阅读页面布局
 */
import { ref, onMounted } from 'vue'
import { useRoute, useRouter } from 'vue-router'

const route = useRoute()
const router = useRouter()

// 文章数据
const article = ref({
  id: 1,
  title: '深入理解Vue3组合式API：从原理到实战开发完全指南',
  content: `
    <h2>一、Vue3组合式API介绍</h2>
    <p>Vue3带来了全新的组合式API，这是Vue3最重要的新特性之一。与传统的选项式API相比，组合式API提供了更灵活的代码组织方式。</p>
    
    <h3>1.1 为什么需要组合式API</h3>
    <p>在大型组件中，选项式API会导致相关逻辑分散在不同的选项中，难以维护。组合式API允许我们将相关逻辑组织在一起。</p>
    
    <h2>二、核心概念</h2>
    <h3>2.1 setup函数</h3>
    <p>setup函数是组合式API的入口点，在组件创建之前执行。</p>
    
    <pre><code>import { ref, reactive } from 'vue'

export default {
  setup() {
    const count = ref(0)
    const state = reactive({ name: 'Vue' })
    
    return { count, state }
  }
}</code></pre>
    
    <h3>2.2 ref和reactive</h3>
    <p>ref用于创建响应式的基本类型，reactive用于创建响应式对象。</p>
    
    <h2>三、实战案例</h2>
    <p>让我们通过一个实际的例子来学习如何使用组合式API。</p>
    
    <h3>3.1 创建一个Todo应用</h3>
    <pre><code>import { ref, computed } from 'vue'

export function useTodos() {
  const todos = ref([])
  
  const completedTodos = computed(() => {
    return todos.value.filter(todo => todo.completed)
  })
  
  function addTodo(text) {
    todos.value.push({
      id: Date.now(),
      text,
      completed: false
    })
  }
  
  return { todos, completedTodos, addTodo }
}</code></pre>
    
    <h2>四、总结</h2>
    <p>组合式API是Vue3的一大亮点，掌握它可以让我们写出更加优雅、可维护的代码。</p>
  `,
  author: '前端小张',
  avatar: 'https://picsum.photos/64/64?random=201',
  authorDesc: '前端技术专家，专注于Vue和React生态',
  date: '2024-01-15 14:30',
  views: 25890,
  likes: 856,
  comments: 128,
  collects: 234,
  tags: ['Vue', '前端', 'JavaScript', '组合式API'],
  category: '前端开发',
  isOriginal: true,
  isLiked: false,
  isCollected: false
})

// 评论数据
const comments = ref([
  {
    id: 1,
    user: '技术爱好者',
    avatar: 'https://picsum.photos/40/40?random=211',
    content: '写得非常详细，学到了很多！',
    time: '2024-01-15 15:30',
    likes: 45,
    isLiked: false
  },
  {
    id: 2,
    user: '前端小白',
    avatar: 'https://picsum.photos/40/40?random=212',
    content: '感谢分享，这正是我需要的内容。',
    time: '2024-01-15 16:00',
    likes: 32,
    isLiked: false
  }
])

// 新评论
const newComment = ref('')

// 目录
const toc = ref([
  { id: 1, title: '一、Vue3组合式API介绍', level: 1 },
  { id: 2, title: '1.1 为什么需要组合式API', level: 2 },
  { id: 3, title: '二、核心概念', level: 1 },
  { id: 4, title: '2.1 setup函数', level: 2 },
  { id: 5, title: '2.2 ref和reactive', level: 2 },
  { id: 6, title: '三、实战案例', level: 1 },
  { id: 7, title: '3.1 创建一个Todo应用', level: 2 },
  { id: 8, title: '四、总结', level: 1 }
])

// 相关文章
const relatedArticles = ref([
  { id: 2, title: 'Vue3新特性全面解析', views: 15000 },
  { id: 3, title: 'TypeScript在Vue3中的最佳实践', views: 12000 },
  { id: 4, title: 'Vite5构建工具使用指南', views: 18000 },
  { id: 5, title: 'React Hooks对比Vue组合式API', views: 20000 }
])

// 点赞文章
const toggleLike = () => {
  article.value.isLiked = !article.value.isLiked
  article.value.likes += article.value.isLiked ? 1 : -1
}

// 收藏文章
const toggleCollect = () => {
  article.value.isCollected = !article.value.isCollected
  article.value.collects += article.value.isCollected ? 1 : -1
}

// 点赞评论
const likeComment = (comment) => {
  comment.isLiked = !comment.isLiked
  comment.likes += comment.isLiked ? 1 : -1
}

// 提交评论
const submitComment = () => {
  if (newComment.value.trim()) {
    comments.value.unshift({
      id: Date.now(),
      user: '当前用户',
      avatar: 'https://picsum.photos/40/40?random=220',
      content: newComment.value,
      time: '刚刚',
      likes: 0,
      isLiked: false
    })
    newComment.value = ''
  }
}

// 分享
const shareArticle = () => {
  alert('分享功能')
}

onMounted(() => {
  // 模拟加载文章
})
</script>

<template>
  <div class="article-detail-page">
    <div class="page-container">
      <!-- 左侧主内容区 -->
      <div class="main-content-area">
        <!-- 文章标题栏 -->
        <div class="article-header">
          <div class="article-title-row">
            <span v-if="article.isOriginal" class="original-badge">原创</span>
            <h1 class="article-title">{{ article.title }}</h1>
          </div>
          <div class="article-meta-row">
            <div class="author-info">
              <img :src="article.avatar" :alt="article.author" class="author-avatar" />
              <div class="author-details">
                <span class="author-name">{{ article.author }}</span>
                <span class="author-desc">{{ article.authorDesc }}</span>
              </div>
              <button class="follow-btn">+ 关注</button>
            </div>
            <div class="article-stats">
              <span class="stat-item">
                <svg viewBox="0 0 24 24" width="16" height="16" fill="currentColor">
                  <path d="M1 12s4-8 11-8 11 8 11 8-4 8-11 8-11-8-11-8z"></path>
                  <circle cx="12" cy="12" r="3"></circle>
                </svg>
                {{ article.views }}阅读
              </span>
              <span class="stat-item">{{ article.date }}</span>
              <span class="stat-item">{{ article.category }}</span>
            </div>
          </div>
        </div>

        <!-- 文章标签 -->
        <div class="article-tags-area">
          <span v-for="tag in article.tags" :key="tag" class="article-tag">{{ tag }}</span>
        </div>

        <!-- 文章内容 -->
        <div class="article-content-area">
          <div class="article-content" v-html="article.content"></div>
        </div>

        <!-- 文章底部操作栏 -->
        <div class="article-footer-bar">
          <div class="action-buttons-left">
            <button 
              class="action-btn"
              :class="{ active: article.isLiked }"
              @click="toggleLike"
            >
              <svg viewBox="0 0 24 24" width="20" height="20" fill="currentColor">
                <path d="M20.84 4.61a5.5 5.5 0 0 0-7.78 0L12 5.67l-1.06-1.06a5.5 5.5 0 0 0-7.78 7.78l1.06 1.06L12 21.23l7.78-7.78 1.06-1.06a5.5 5.5 0 0 0 0-7.78z"></path>
              </svg>
              <span>{{ article.isLiked ? '已点赞' : '点赞' }}</span>
              <span class="action-count">{{ article.likes }}</span>
            </button>
            <button 
              class="action-btn"
              :class="{ active: article.isCollected }"
              @click="toggleCollect"
            >
              <svg viewBox="0 0 24 24" width="20" height="20" fill="currentColor">
                <path d="M17 3H7c-1.1 0-1.99.9-1.99 2L5 21l7-3 7 3V5c0-1.1-.9-2-2-2z"></path>
              </svg>
              <span>{{ article.isCollected ? '已收藏' : '收藏' }}</span>
              <span class="action-count">{{ article.collects }}</span>
            </button>
            <button class="action-btn">
              <svg viewBox="0 0 24 24" width="20" height="20" fill="currentColor">
                <path d="M21 15a2 2 0 0 1-2 2H7l-4 4V5a2 2 0 0 1 2-2h14a2 2 0 0 1 2 2z"></path>
              </svg>
              <span>评论</span>
              <span class="action-count">{{ article.comments }}</span>
            </button>
          </div>
          <div class="action-buttons-right">
            <button class="action-btn share-btn" @click="shareArticle">
              <svg viewBox="0 0 24 24" width="20" height="20" fill="currentColor">
                <path d="M18 16.08c-.76 0-1.44.3-1.96.77L8.91 12.7c.05-.23.09-.46.09-.7s-.04-.47-.09-.7l7.05-4.11c.54.5 1.25.81 2.04.81 1.66 0 3-1.34 3-3s-1.34-3-3-3-3 1.34-3 3c0 .24.04.47.09.7L8.04 9.81C7.5 9.31 6.79 9 6 9c-1.66 0-3 1.34-3 3s1.34 3 3 3c.79 0 1.5-.31 2.04-.81l7.12 4.16c-.05.21-.08.43-.08.65 0 1.61 1.31 2.92 2.92 2.92 1.61 0 2.92-1.31 2.92-2.92s-1.31-2.92-2.92-2.92z"></path>
              </svg>
              <span>分享</span>
            </button>
          </div>
        </div>

        <!-- 评论区 -->
        <div class="comments-area">
          <div class="comments-header">
            <h3 class="comments-title">评论 ({{ comments.length }})</h3>
          </div>
          
          <!-- 评论输入框 -->
          <div class="comment-input-area">
            <img src="https://picsum.photos/40/40?random=230" alt="头像" class="comment-input-avatar" />
            <div class="comment-input-wrapper">
              <textarea 
                v-model="newComment"
                class="comment-input"
                placeholder="发表你的评论..."
                rows="3"
              ></textarea>
              <div class="comment-input-footer">
                <button class="comment-submit-btn" @click="submitComment">发表评论</button>
              </div>
            </div>
          </div>

          <!-- 评论列表 -->
          <div class="comments-list">
            <div v-for="comment in comments" :key="comment.id" class="comment-item">
              <img :src="comment.avatar" :alt="comment.user" class="comment-avatar" />
              <div class="comment-content-wrapper">
                <div class="comment-header">
                  <span class="comment-user">{{ comment.user }}</span>
                  <span class="comment-time">{{ comment.time }}</span>
                </div>
                <div class="comment-text">{{ comment.content }}</div>
                <div class="comment-actions">
                  <button 
                    class="comment-action-btn"
                    :class="{ active: comment.isLiked }"
                    @click="likeComment(comment)"
                  >
                    <svg viewBox="0 0 24 24" width="14" height="14" fill="currentColor">
                      <path d="M20.84 4.61a5.5 5.5 0 0 0-7.78 0L12 5.67l-1.06-1.06a5.5 5.5 0 0 0-7.78 7.78l1.06 1.06L12 21.23l7.78-7.78 1.06-1.06a5.5 5.5 0 0 0 0-7.78z"></path>
                    </svg>
                    {{ comment.likes }}
                  </button>
                  <button class="comment-action-btn">回复</button>
                </div>
              </div>
            </div>
          </div>
        </div>
      </div>

      <!-- 右侧侧边栏 -->
      <div class="right-sidebar-area">
        <!-- 作者信息卡片 -->
        <div class="side-card author-card">
          <div class="author-card-header">
            <img :src="article.avatar" :alt="article.author" class="author-card-avatar" />
            <div class="author-card-info">
              <span class="author-card-name">{{ article.author }}</span>
              <span class="author-card-desc">{{ article.authorDesc }}</span>
            </div>
          </div>
          <button class="author-follow-btn">+ 关注</button>
          <div class="author-stats">
            <div class="author-stat">
              <span class="stat-value">128</span>
              <span class="stat-label">原创</span>
            </div>
            <div class="author-stat">
              <span class="stat-value">5.2k</span>
              <span class="stat-label">粉丝</span>
            </div>
            <div class="author-stat">
              <span class="stat-value">12.5k</span>
              <span class="stat-label">获赞</span>
            </div>
          </div>
        </div>

        <!-- 文章目录 -->
        <div class="side-card toc-card">
          <div class="side-card-header">
            <h4 class="side-card-title">目录</h4>
          </div>
          <div class="toc-list">
            <div 
              v-for="item in toc" 
              :key="item.id"
              class="toc-item"
              :class="{ 'level-2': item.level === 2 }"
            >
              {{ item.title }}
            </div>
          </div>
        </div>

        <!-- 相关文章 -->
        <div class="side-card related-card">
          <div class="side-card-header">
            <h4 class="side-card-title">相关文章</h4>
          </div>
          <div class="related-list">
            <div 
              v-for="related in relatedArticles" 
              :key="related.id"
              class="related-item"
            >
              <span class="related-title">{{ related.title }}</span>
              <span class="related-views">{{ related.views }}阅读</span>
            </div>
          </div>
        </div>

        <!-- 返回顶部 -->
        <div class="back-to-top">
          <button class="back-to-top-btn" @click="window.scrollTo({ top: 0, behavior: 'smooth' })">
            <svg viewBox="0 0 24 24" width="24" height="24" fill="currentColor">
              <path d="M7.41 15.41L12 10.83l4.59 4.58L18 14l-6-6-6 6 1.41 1.41z"></path>
            </svg>
          </button>
        </div>
      </div>
    </div>
  </div>
</template>

<style scoped>
.article-detail-page {
  width: 100%;
  padding-top: 24px;
  padding-bottom: 40px;
}

.page-container {
  width: 1400px;
  margin: 0 auto;
  display: flex;
  gap: 24px;
}

/* 左侧主内容区 */
.main-content-area {
  width: 920px;
  flex-shrink: 0;
}

/* 文章头部 */
.article-header {
  background: #fff;
  border-radius: 8px;
  padding: 24px 32px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.06);
  margin-bottom: 16px;
}

.article-title-row {
  margin-bottom: 20px;
  display: flex;
  align-items: flex-start;
  gap: 12px;
}

.original-badge {
  padding: 4px 10px;
  background: linear-gradient(135deg, #213d76, #3a66cc);
  color: #fff;
  font-size: 12px;
  border-radius: 2px;
  flex-shrink: 0;
  margin-top: 4px;
}

.article-title {
  font-size: 24px;
  font-weight: 600;
  color: #1d2129;
  margin: 0;
  line-height: 1.4;
}

.article-meta-row {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.author-info {
  display: flex;
  align-items: center;
  gap: 12px;
}

.author-avatar {
  width: 48px;
  height: 48px;
  border-radius: 50%;
  object-fit: cover;
}

.author-details {
  display: flex;
  flex-direction: column;
  gap: 4px;
}

.author-name {
  font-size: 15px;
  font-weight: 500;
  color: #1d2129;
}

.author-desc {
  font-size: 12px;
  color: #86909c;
}

.follow-btn {
  padding: 6px 18px;
  background: #eff4ff;
  border: none;
  border-radius: 16px;
  font-size: 13px;
  color: #213d76;
  cursor: pointer;
  transition: all 0.2s;
}

.follow-btn:hover {
  background: #213d76;
  color: #fff;
}

.article-stats {
  display: flex;
  align-items: center;
  gap: 20px;
}

.stat-item {
  font-size: 13px;
  color: #86909c;
  display: flex;
  align-items: center;
  gap: 4px;
}

/* 文章标签 */
.article-tags-area {
  background: #fff;
  border-radius: 8px;
  padding: 16px 32px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.06);
  margin-bottom: 16px;
  display: flex;
  gap: 10px;
}

.article-tag {
  padding: 5px 14px;
  background: #f7f8fa;
  color: #4e5969;
  font-size: 13px;
  border-radius: 4px;
}

/* 文章内容 */
.article-content-area {
  background: #fff;
  border-radius: 8px;
  padding: 32px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.06);
  margin-bottom: 16px;
}

.article-content {
  font-size: 16px;
  line-height: 1.8;
  color: #333;
}

.article-content :deep(h2) {
  font-size: 20px;
  font-weight: 600;
  color: #1d2129;
  margin: 32px 0 16px;
  padding-bottom: 10px;
  border-bottom: 2px solid #e8f3ff;
}

.article-content :deep(h3) {
  font-size: 18px;
  font-weight: 600;
  color: #1d2129;
  margin: 24px 0 12px;
}

.article-content :deep(p) {
  margin: 16px 0;
}

.article-content :deep(pre) {
  background: #f7f8fa;
  padding: 20px;
  border-radius: 6px;
  overflow-x: auto;
  margin: 20px 0;
}

.article-content :deep(code) {
  font-family: 'Consolas', 'Monaco', monospace;
  font-size: 14px;
}

/* 文章底部操作栏 */
.article-footer-bar {
  background: #fff;
  border-radius: 8px;
  padding: 20px 32px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.06);
  margin-bottom: 16px;
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.action-buttons-left,
.action-buttons-right {
  display: flex;
  gap: 12px;
}

.action-btn {
  display: flex;
  align-items: center;
  gap: 6px;
  padding: 10px 20px;
  background: #f7f8fa;
  border: none;
  border-radius: 20px;
  font-size: 14px;
  color: #4e5969;
  cursor: pointer;
  transition: all 0.2s;
}

.action-btn:hover {
  background: #eff4ff;
  color: #213d76;
}

.action-btn.active {
  background: #eff4ff;
  color: #213d76;
}

.action-count {
  font-weight: 500;
}

.share-btn {
  background: #eff4ff;
  color: #213d76;
}

.share-btn:hover {
  background: #213d76;
  color: #fff;
}

/* 评论区 */
.comments-area {
  background: #fff;
  border-radius: 8px;
  padding: 24px 32px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.06);
}

.comments-header {
  margin-bottom: 24px;
  padding-bottom: 16px;
  border-bottom: 1px solid #f0f0f0;
}

.comments-title {
  font-size: 18px;
  font-weight: 600;
  color: #1d2129;
  margin: 0;
}

/* 评论输入 */
.comment-input-area {
  display: flex;
  gap: 12px;
  margin-bottom: 32px;
}

.comment-input-avatar {
  width: 40px;
  height: 40px;
  border-radius: 50%;
  object-fit: cover;
  flex-shrink: 0;
}

.comment-input-wrapper {
  flex: 1;
}

.comment-input {
  width: 100%;
  padding: 12px 16px;
  border: 1px solid #e5e6eb;
  border-radius: 6px;
  font-size: 14px;
  resize: none;
  outline: none;
  transition: border-color 0.2s;
}

.comment-input:focus {
  border-color: #213d76;
}

.comment-input-footer {
  display: flex;
  justify-content: flex-end;
  margin-top: 12px;
}

.comment-submit-btn {
  padding: 8px 24px;
  background: linear-gradient(135deg, #213d76, #3a66cc);
  color: #fff;
  border: none;
  border-radius: 18px;
  font-size: 14px;
  cursor: pointer;
  transition: all 0.2s;
}

.comment-submit-btn:hover {
  background: linear-gradient(135deg, #1a2f5c, #2d50a3);
  transform: translateY(-1px);
}

/* 评论列表 */
.comments-list {
  display: flex;
  flex-direction: column;
  gap: 24px;
}

.comment-item {
  display: flex;
  gap: 12px;
}

.comment-avatar {
  width: 40px;
  height: 40px;
  border-radius: 50%;
  object-fit: cover;
  flex-shrink: 0;
}

.comment-content-wrapper {
  flex: 1;
}

.comment-header {
  display: flex;
  align-items: center;
  gap: 12px;
  margin-bottom: 8px;
}

.comment-user {
  font-size: 14px;
  font-weight: 500;
  color: #1d2129;
}

.comment-time {
  font-size: 12px;
  color: #86909c;
}

.comment-text {
  font-size: 14px;
  color: #4e5969;
  line-height: 1.6;
  margin-bottom: 8px;
}

.comment-actions {
  display: flex;
  gap: 16px;
}

.comment-action-btn {
  display: flex;
  align-items: center;
  gap: 4px;
  background: none;
  border: none;
  font-size: 13px;
  color: #86909c;
  cursor: pointer;
  padding: 0;
  transition: color 0.2s;
}

.comment-action-btn:hover,
.comment-action-btn.active {
  color: #213d76;
}

/* 右侧侧边栏 */
.right-sidebar-area {
  width: 456px;
  flex-shrink: 0;
  display: flex;
  flex-direction: column;
  gap: 16px;
  position: sticky;
  top: 88px;
  align-self: flex-start;
}

.side-card {
  background: #fff;
  border-radius: 8px;
  padding: 20px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.06);
}

.side-card-header {
  margin-bottom: 16px;
  padding-bottom: 12px;
  border-bottom: 1px solid #f0f0f0;
}

.side-card-title {
  font-size: 15px;
  font-weight: 600;
  color: #1d2129;
  margin: 0;
}

/* 作者卡片 */
.author-card {
  padding: 24px 20px;
}

.author-card-header {
  display: flex;
  gap: 12px;
  margin-bottom: 16px;
}

.author-card-avatar {
  width: 56px;
  height: 56px;
  border-radius: 50%;
  object-fit: cover;
}

.author-card-info {
  flex: 1;
  display: flex;
  flex-direction: column;
  gap: 4px;
  justify-content: center;
}

.author-card-name {
  font-size: 16px;
  font-weight: 600;
  color: #1d2129;
}

.author-card-desc {
  font-size: 12px;
  color: #86909c;
}

.author-follow-btn {
  width: 100%;
  padding: 10px;
  background: linear-gradient(135deg, #213d76, #3a66cc);
  color: #fff;
  border: none;
  border-radius: 20px;
  font-size: 14px;
  cursor: pointer;
  transition: all 0.2s;
  margin-bottom: 16px;
}

.author-follow-btn:hover {
  background: linear-gradient(135deg, #1a2f5c, #2d50a3);
}

.author-stats {
  display: flex;
  justify-content: space-around;
}

.author-stat {
  display: flex;
  flex-direction: column;
  align-items: center;
  gap: 4px;
}

.stat-value {
  font-size: 18px;
  font-weight: 600;
  color: #1d2129;
}

.stat-label {
  font-size: 12px;
  color: #86909c;
}

/* 目录卡片 */
.toc-list {
  display: flex;
  flex-direction: column;
  gap: 10px;
}

.toc-item {
  font-size: 13px;
  color: #4e5969;
  cursor: pointer;
  padding: 6px 0;
  transition: color 0.2s;
}

.toc-item:hover {
  color: #213d76;
}

.toc-item.level-2 {
  padding-left: 16px;
  font-size: 12px;
}

/* 相关文章 */
.related-list {
  display: flex;
  flex-direction: column;
  gap: 12px;
}

.related-item {
  display: flex;
  flex-direction: column;
  gap: 4px;
  cursor: pointer;
}

.related-item:hover .related-title {
  color: #213d76;
}

.related-title {
  font-size: 13px;
  color: #1d2129;
  line-height: 1.5;
  display: -webkit-box;
  -webkit-line-clamp: 2;
  -webkit-box-orient: vertical;
  overflow: hidden;
  transition: color 0.2s;
}

.related-views {
  font-size: 12px;
  color: #86909c;
}

/* 返回顶部 */
.back-to-top {
  display: flex;
  justify-content: center;
}

.back-to-top-btn {
  width: 48px;
  height: 48px;
  background: #fff;
  border: none;
  border-radius: 50%;
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);
  color: #4e5969;
  cursor: pointer;
  display: flex;
  align-items: center;
  justify-content: center;
  transition: all 0.2s;
}

.back-to-top-btn:hover {
  background: #213d76;
  color: #fff;
  transform: translateY(-2px);
}
</style>
