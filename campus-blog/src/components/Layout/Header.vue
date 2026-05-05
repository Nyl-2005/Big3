<script setup>
import { useRouter, useRoute } from 'vue-router'
import { useUserStore } from '../../store/user'
import { ElMessageBox, ElMessage } from 'element-plus'
import { computed } from 'vue'
import { House, User, Document, SwitchButton } from '@element-plus/icons-vue'

const router = useRouter()
const route = useRoute()
const userStore = useUserStore()

// 判断当前是否在前台首页
const isFrontHomePage = computed(() => {
  return route.path === '/'
})

// 判断当前是否在文章相关页面（编辑或列表）
const isArticlePage = computed(() => {
  return route.path.includes('/article')
})

// 判断当前是否在文章编辑页面
const isArticleEditPage = computed(() => {
  return route.path.includes('/article/edit')
})

// 退出登录
const handleLogout = async () => {
  try {
    await ElMessageBox.confirm('确定要退出登录吗?', '提示', {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning'
    })
    userStore.logout()
    ElMessage.success('退出登录成功')
    router.push('/login')
  } catch (error) {
    console.log('取消退出')
  }
}

// 跳转到前台首页
const goToFrontHome = () => {
  router.push('/')
}

// 跳转到文章列表
const goToArticleList = () => {
  router.push('/admin/article/list')
}

// 跳转到个人中心
const goToProfile = () => {
  router.push('/admin/profile')
}
</script>

<template>
  <el-header class="header">
    <div class="header-left">
      <div class="nav-links">
        <span class="nav-link" @click="goToFrontHome">
          <el-icon><House /></el-icon>
          返回首页
        </span>
        <!-- 文章编辑页面：显示文章列表 -->
        <span v-if="isArticleEditPage" class="nav-link" @click="goToArticleList">
          <el-icon><Document /></el-icon>
          文章列表
        </span>
        <!-- 非文章页面：显示个人中心 -->
        <span v-if="!isArticlePage" class="nav-link" @click="goToProfile">
          <el-icon><User /></el-icon>
          个人中心
        </span>
      </div>
    </div>
    <div class="header-right">
      <!-- 前台首页：显示下拉菜单 -->
      <el-dropdown v-if="isFrontHomePage">
        <span class="user-info">
          <el-icon><User /></el-icon>
          <span>{{ userStore.username }}</span>
        </span>
        <template #dropdown>
          <el-dropdown-menu>
            <el-dropdown-item @click="goToProfile">
              <el-icon><User /></el-icon>
              个人中心
            </el-dropdown-item>
            <el-dropdown-item @click="goToArticleList">
              <el-icon><Document /></el-icon>
              我的文章
            </el-dropdown-item>
            <el-dropdown-item @click="handleLogout" divided>
              <el-icon><SwitchButton /></el-icon>
              退出登录
            </el-dropdown-item>
          </el-dropdown-menu>
        </template>
      </el-dropdown>
      <!-- 后台页面：只显示用户名，没有下拉菜单 -->
      <span v-else class="user-info">
        <el-icon><User /></el-icon>
        <span>{{ userStore.username }}</span>
      </span>
    </div>
  </el-header>
</template>

<style scoped>
.header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  background-color: #fff;
  border-bottom: 1px solid #e6e6e6;
  padding: 0 20px;
}

.header-left {
  display: flex;
  align-items: center;
  gap: 20px;
}

.nav-links {
  display: flex;
  gap: 16px;
}

.nav-link {
  display: flex;
  align-items: center;
  gap: 6px;
  font-size: 14px;
  color: #606266;
  cursor: pointer;
  padding: 8px 16px;
  border-radius: 6px;
  transition: color 0.2s, background-color 0.2s;
}

.nav-link:hover {
  color: #409EFF;
  background-color: #f0f7ff;
}

.header-right .user-info {
  display: flex;
  align-items: center;
  gap: 8px;
  cursor: pointer;
  color: #606266;
  font-size: 14px;
  padding: 4px 8px;
  border-radius: 4px;
  transition: color 0.2s, background-color 0.2s;
}

.header-right .user-info:hover {
  color: #409EFF;
  background-color: #f0f7ff;
}
</style>
