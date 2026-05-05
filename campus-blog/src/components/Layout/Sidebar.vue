<script setup>
import { computed } from 'vue'
import { useRoute, useRouter } from 'vue-router'

const props = defineProps({
  isCollapse: Boolean
})

const route = useRoute()
const router = useRouter()

// 当前激活的菜单
const activeMenu = computed(() => route.path)

// 菜单列表
const menuList = [
  {
    index: '/home',
    title: '首页',
    icon: 'House'
  },
  {
    index: '/article/list',
    title: '文章管理',
    icon: 'Document',
    children: [
      {
        index: '/article/list',
        title: '文章列表'
      },
      {
        index: '/article/edit',
        title: '文章编辑'
      }
    ]
  }
]

// 菜单点击事件
const handleMenuSelect = (index) => {
  router.push(index)
}
</script>

<template>
  <el-aside :width="isCollapse ? '64px' : '200px'" class="sidebar">
    <div class="logo">
      <h2 v-if="!isCollapse">校园博客</h2>
      <h2 v-else>Blog</h2>
    </div>
    <el-menu
      :default-active="activeMenu"
      :collapse="isCollapse"
      :unique-opened="true"
      router
      background-color="#304156"
      text-color="#bfcbd9"
      active-text-color="#409EFF"
      @select="handleMenuSelect"
    >
      <template v-for="item in menuList" :key="item.index">
        <el-sub-menu v-if="item.children" :index="item.index">
          <template #title>
            <el-icon><component :is="item.icon" /></el-icon>
            <span>{{ item.title }}</span>
          </template>
          <el-menu-item
            v-for="child in item.children"
            :key="child.index"
            :index="child.index"
          >
            {{ child.title }}
          </el-menu-item>
        </el-sub-menu>
        <el-menu-item v-else :index="item.index">
          <el-icon><component :is="item.icon" /></el-icon>
          <template #title>{{ item.title }}</template>
        </el-menu-item>
      </template>
    </el-menu>
  </el-aside>
</template>

<style scoped>
.sidebar {
  background-color: #304156;
  transition: width 0.3s;
  height: 100vh;
  overflow: hidden;
}

.logo {
  height: 60px;
  line-height: 60px;
  text-align: center;
  color: #fff;
  font-size: 18px;
  font-weight: bold;
  background-color: #2b3a4a;
  border-bottom: 1px solid #1f2d3d;
}

.logo h2 {
  margin: 0;
  font-size: 18px;
}

.el-menu {
  border-right: none;
}
</style>
