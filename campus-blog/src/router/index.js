import { createRouter, createWebHistory } from 'vue-router'

// 路由配置
const routes = [
  // 登录注册
  {
    path: '/login',
    name: 'Login',
    component: () => import('../views/Login.vue'),
    meta: { title: '登录', requiresAuth: false }
  },

  // 前台页面
  {
    path: '/',
    name: 'FrontLayout',
    component: () => import('../components/FrontLayout/Index.vue'),
    children: [
      // 首页
      {
        path: '',
        name: 'Home',
        component: () => import('../views/front/Home.vue'),
        meta: { title: '首页', requiresAuth: false }
      },
      {
        path: 'home',
        name: 'HomePage',
        component: () => import('../views/front/Home.vue'),
        meta: { title: '首页', requiresAuth: false }
      },
      // 文章列表
      {
        path: 'article-list',
        name: 'ArticleList',
        component: () => import('../views/front/ArticleList.vue'),
        meta: { title: '文章列表', requiresAuth: false }
      },
      // 文章详情
      {
        path: 'article/:id',
        name: 'ArticleDetail',
        component: () => import('../views/front/ArticleDetail.vue'),
        meta: { title: '文章详情', requiresAuth: false }
      }
    ]
  },

  // 后台管理
  {
    path: '/admin',
    name: 'AdminLayout',
    component: () => import('../components/Layout/index.vue'),
    redirect: '/admin/profile',
    children: [
      {
        path: 'article/list',
        name: 'AdminArticleList',
        component: () => import('../views/article/List.vue'),
        meta: { title: '文章管理', requiresAuth: true }
      },
      {
        path: 'article/edit',
        name: 'AdminArticleEdit',
        component: () => import('../views/article/Edit.vue'),
        meta: { title: '文章编辑', requiresAuth: true }
      },
      {
        path: 'profile',
        name: 'AdminProfile',
        component: () => import('../views/Profile.vue'),
        meta: { title: '个人中心', requiresAuth: true }
      }
    ]
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

// 路由守卫
router.beforeEach((to, from, next) => {
  // 设置页面标题
  document.title = to.meta.title ? `${to.meta.title} - C博客` : 'C博客'
  
  // 检查是否需要登录
  if (to.meta.requiresAuth) {
    const token = localStorage.getItem('token')
    if (!token) {
      next('/login')
    } else {
      next()
    }
  } else if (to.path === '/login') {
    // 已登录用户访问登录页，跳转到首页
    const token = localStorage.getItem('token')
    if (token) {
      next('/')
    } else {
      next()
    }
  } else {
    next()
  }
})

export default router
