<script setup>
/**
 * CSDN风格前台主布局组件
 * 包含顶部导航、主内容区、底部
 */
import { ref } from 'vue'
import Header from './Header.vue'
import Footer from './Footer.vue'
</script>

<template>
  <div class="front-layout">
    <!-- 顶部导航 -->
    <Header />
    
    <!-- 主内容区 -->
    <main class="main-content">
      <router-view />
    </main>
    
    <!-- 底部 -->
    <Footer />
  </div>
</template>

<style scoped>
.front-layout {
  min-height: 100vh;
  display: flex;
  flex-direction: column;
  background: #f4f5f7;
}

.main-content {
  flex: 1;
  width: 100%;
}
</style>
