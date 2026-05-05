<script setup>
/**
 * CSDN风格顶部导航栏组件
 * 包含Logo、导航菜单、搜索框、用户信息等
 */
import { ref, computed } from 'vue'
import { useRouter, useRoute } from 'vue-router'
import { useUserStore } from '../../store/user'
import { ElMessageBox } from 'element-plus'

const router = useRouter()
const route = useRoute()
const userStore = useUserStore()

// 搜索关键词
const searchKeyword = ref('')

// 下拉菜单显示状态
const dropdownVisible = ref(false)

// 导航菜单
const navMenus = [
  { name: '首页', path: '/' },
  { name: '文章', path: '/article-list' },
  { name: '社区', path: '/community' },
  { name: '问答', path: '/qa' },
  { name: '课程', path: '/course' },
  { name: '直播', path: '/live' },
  { name: '商店', path: '/shop' }
]

// 计算登录状态
const isLoggedIn = computed(() => !!userStore.token)

// 搜索处理
const handleSearch = () => {
  if (searchKeyword.value.trim()) {
    router.push({ path: '/article-list', query: { keyword: searchKeyword.value } })
  }
}

// 跳转登录
const goToLogin = () => {
  router.push('/login')
}

// 跳转首页
const goToHome = () => {
  router.push('/')
}

// 切换下拉菜单
const toggleDropdown = () => {
  dropdownVisible.value = !dropdownVisible.value
}

// 退出登录
const handleLogout = async () => {
  try {
    await ElMessageBox.confirm(
      '确定要退出登录吗？',
      '提示',
      {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }
    )
    userStore.logout()
    dropdownVisible.value = false
    router.push('/')
  } catch (error) {
    // 取消了退出
  }
}

// 点击外部关闭下拉菜单
const closeDropdown = (e) => {
  if (!e.target.closest('.user-dropdown')) {
    dropdownVisible.value = false
  }
}

// 监听点击事件
if (typeof window !== 'undefined') {
  document.addEventListener('click', closeDropdown)
}
</script>

<template>
  <header class="csdn-header">
    <div class="header-container">
      <!-- Logo区域 -->
      <div class="header-left">
        <div class="logo" @click="goToHome">
          <span class="logo-text">C博客</span>
        </div>
        <!-- 主导航 -->
        <nav class="main-nav">
          <ul class="nav-list">
            <li 
              v-for="menu in navMenus" 
              :key="menu.path"
              class="nav-item"
              :class="{ active: route.path === menu.path }"
              @click="router.push(menu.path)"
            >
              {{ menu.name }}
            </li>
          </ul>
        </nav>
      </div>

      <!-- 中间搜索区域 -->
      <div class="header-middle">
        <div class="search-box">
          <input
            v-model="searchKeyword"
            type="text"
            class="search-input"
            placeholder="搜索感兴趣的文章..."
            @keyup.enter="handleSearch"
          />
          <button class="search-btn" @click="handleSearch">
            <svg class="search-icon" viewBox="0 0 24 24" width="16" height="16" stroke="currentColor" stroke-width="2" fill="none">
              <circle cx="11" cy="11" r="8"></circle>
              <line x1="21" y1="21" x2="16.65" y2="16.65"></line>
            </svg>
          </button>
        </div>
      </div>

      <!-- 右侧用户区域 -->
      <div class="header-right">
        <div class="header-actions">
          <div class="action-item write-btn" @click="router.push('/admin/article/edit')">
            <svg class="action-icon" viewBox="0 0 24 24" width="18" height="18" stroke="currentColor" stroke-width="2" fill="none">
              <path d="M11 4H4a2 2 0 0 0-2 2v14a2 2 0 0 0 2 2h14a2 2 0 0 0 2-2v-7"></path>              <path d="M18.5 2.5a2.121 2.121 0 0 1 3 3L12 15l-4 1 1-4 9.5-9.5z"></path>            </svg>
            <span>写文章</span>
          </div>
          
          <div v-if="!isLoggedIn" class="action-item login-btn" @click="goToLogin">
            登录/注册
          </div>
          
          <div v-else class="user-dropdown" @click.stop>
            <div class="user-info-trigger" @click="toggleDropdown">
              <div class="user-avatar">
                <img src="https://picsum.photos/40/40" alt="用户头像" class="avatar-img" />
              </div>
              <span class="user-name">{{ userStore.username }}</span>
              <svg class="dropdown-arrow" viewBox="0 0 24 24" width="16" height="16" stroke="currentColor" stroke-width="2" fill="none">
                <polyline points="6 9 12 15 18 9"></polyline>
              </svg>
            </div>
            
            <div v-if="dropdownVisible" class="dropdown-menu">
              <div class="dropdown-item" @click="router.push('/admin')">
                <svg class="item-icon" viewBox="0 0 24 24" width="18" height="18" stroke="currentColor" stroke-width="2" fill="none">
                  <path d="M20 21v-2a4 4 0 0 0-4-4H8a4 4 0 0 0-4 4v2"></path>
                  <circle cx="12" cy="7" r="4"></circle>
                </svg>
                <span>个人中心</span>
              </div>
              <div class="dropdown-item" @click="router.push('/admin/article/list')">
                <svg class="item-icon" viewBox="0 0 24 24" width="18" height="18" stroke="currentColor" stroke-width="2" fill="none">
                  <path d="M14 2H6a2 2 0 0 0-2 2v16a2 2 0 0 0 2 2h12a2 2 0 0 0 2-2V8z"></path>
                  <polyline points="14 2 14 8 20 8"></polyline>
                </svg>
                <span>我的文章</span>
              </div>
              <div class="dropdown-divider"></div>
              <div class="dropdown-item logout-item" @click="handleLogout">
                <svg class="item-icon" viewBox="0 0 24 24" width="18" height="18" stroke="currentColor" stroke-width="2" fill="none">
                  <path d="M9 21H5a2 2 0 0 1-2-2V5a2 2 0 0 1 2-2h4"></path>
                  <polyline points="16 17 21 12 16 7"></polyline>
                  <line x1="21" y1="12" x2="9" y2="12"></line>
                </svg>
                <span>退出登录</span>
              </div>
            </div>
          </div>
        </div>
      </div>
    </div>
  </header>
</template>

<style scoped>
/* CSDN风格顶部导航栏 */
.csdn-header {
  width: 100%;
  height: 64px;
  background: #fff;
  box-shadow: 0 1px 0 rgba(0, 0, 0, 0.05);
  position: sticky;
  top: 0;
  z-index: 1000;
}

.header-container {
  width: 1400px;
  height: 100%;
  margin: 0 auto;
  display: flex;
  align-items: center;
  justify-content: space-between;
}

/* 左侧区域 */
.header-left {
  display: flex;
  align-items: center;
  gap: 32px;
}

.logo {
  cursor: pointer;
  display: flex;
  align-items: center;
}

.logo-text {
  font-size: 24px;
  font-weight: 700;
  color: #213d76;
  letter-spacing: -0.5px;
}

/* 主导航 */
.main-nav {
  display: flex;
  align-items: center;
}

.nav-list {
  display: flex;
  list-style: none;
  gap: 28px;
  margin: 0;
  padding: 0;
}

.nav-item {
  font-size: 15px;
  color: #4e5969;
  cursor: pointer;
  transition: color 0.2s;
  position: relative;
  padding: 20px 0;
}

.nav-item:hover {
  color: #213d76;
}

.nav-item.active {
  color: #213d76;
  font-weight: 500;
}

.nav-item.active::after {
  content: '';
  position: absolute;
  bottom: 0;
  left: 0;
  right: 0;
  height: 3px;
  background: linear-gradient(90deg, #213d76, #3a66cc);
  border-radius: 3px 3px 0 0;
}

/* 中间搜索区域 */
.header-middle {
  flex: 1;
  max-width: 500px;
  margin: 0 60px;
}

.search-box {
  position: relative;
  width: 100%;
  display: flex;
  align-items: center;
}

.search-input {
  width: 100%;
  height: 40px;
  padding: 0 50px 0 16px;
  border: 1px solid #e5e6eb;
  border-radius: 20px;
  font-size: 14px;
  color: #1d2129;
  background: #f7f8fa;
  transition: all 0.2s;
  outline: none;
}

.search-input:focus {
  background: #fff;
  border-color: #213d76;
  box-shadow: 0 0 0 3px rgba(33, 61, 118, 0.08);
}

.search-input::placeholder {
  color: #86909c;
}

.search-btn {
  position: absolute;
  right: 4px;
  top: 50%;
  transform: translateY(-50%);
  width: 32px;
  height: 32px;
  border: none;
  border-radius: 50%;
  background: linear-gradient(135deg, #213d76, #3a66cc);
  color: #fff;
  cursor: pointer;
  display: flex;
  align-items: center;
  justify-content: center;
  transition: all 0.2s;
}

.search-btn:hover {
  background: linear-gradient(135deg, #1a2f5c, #2d50a3);
  transform: translateY(-50%) scale(1.05);
}

.search-icon {
  display: block;
}

/* 右侧用户区域 */
.header-right {
  display: flex;
  align-items: center;
}

.header-actions {
  display: flex;
  align-items: center;
  gap: 16px;
}

.action-item {
  display: flex;
  align-items: center;
  gap: 6px;
  font-size: 14px;
  color: #4e5969;
  cursor: pointer;
  padding: 8px 12px;
  border-radius: 6px;
  transition: all 0.2s;
}

.action-item:hover {
  color: #213d76;
  background: #f2f3f5;
}

.write-btn {
  background: linear-gradient(135deg, #213d76, #3a66cc);
  color: #fff;
  padding: 8px 20px;
  border-radius: 20px;
  font-weight: 500;
}

.write-btn:hover {
  background: linear-gradient(135deg, #1a2f5c, #2d50a3);
  color: #fff;
  transform: translateY(-1px);
  box-shadow: 0 4px 12px rgba(33, 61, 118, 0.3);
}

.login-btn {
  color: #213d76;
  font-weight: 500;
}

.user-dropdown {
  position: relative;
  cursor: pointer;
}

.user-info-trigger {
  display: flex;
  align-items: center;
  gap: 8px;
  padding: 6px 12px;
  border-radius: 20px;
  transition: all 0.2s;
}

.user-info-trigger:hover {
  background: #f2f3f5;
}

.user-avatar {
  width: 36px;
  height: 36px;
  border-radius: 50%;
  overflow: hidden;
  border: 2px solid #f0f0f0;
  flex-shrink: 0;
}

.avatar-img {
  width: 100%;
  height: 100%;
  object-fit: cover;
}

.user-name {
  font-size: 14px;
  color: #1d2129;
  font-weight: 500;
  max-width: 80px;
  overflow: hidden;
  text-overflow: ellipsis;
  white-space: nowrap;
}

.dropdown-arrow {
  color: #86909c;
  transition: transform 0.2s;
}

.dropdown-arrow.rotated {
  transform: rotate(180deg);
}

.dropdown-menu {
  position: absolute;
  top: calc(100% + 8px);
  right: 0;
  width: 220px;
  background: #fff;
  border-radius: 12px;
  box-shadow: 0 4px 20px rgba(0, 0, 0, 0.12);
  overflow: hidden;
  animation: slideDown 0.2s ease;
  z-index: 1001;
}

@keyframes slideDown {
  from {
    opacity: 0;
    transform: translateY(-10px);
  }
  to {
    opacity: 1;
    transform: translateY(0);
  }
}

.dropdown-item {
  display: flex;
  align-items: center;
  gap: 12px;
  padding: 12px 16px;
  font-size: 14px;
  color: #4e5969;
  transition: all 0.2s;
  cursor: pointer;
}

.dropdown-item:hover {
  background: #f7f8fa;
  color: #213d76;
}

.dropdown-item.logout-item {
  color: #e64942;
}

.dropdown-item.logout-item:hover {
  background: #fff2f2;
  color: #e64942;
}

.item-icon {
  color: #86909c;
  flex-shrink: 0;
}

.dropdown-item:hover .item-icon {
  color: #213d76;
}

.dropdown-item.logout-item:hover .item-icon {
  color: #e64942;
}

.dropdown-divider {
  height: 1px;
  background: #f0f0f0;
  margin: 4px 0;
}
</style>
