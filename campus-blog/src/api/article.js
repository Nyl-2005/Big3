import { articleRequest } from '../utils/request'

// 获取文章列表
export const getList = (params) => {
  return articleRequest({
    url: '/article/list',
    method: 'get',
    params
  })
}

// 发布/保存文章
export const publishArticle = (data) => {
  return articleRequest({
    url: '/article/publish',
    method: 'post',
    data
  })
}

// 更新文章状态（上下架）
export const updateArticleStatus = (data) => {
  return articleRequest({
    url: '/article/status',
    method: 'put',
    data
  })
}

// 删除文章
export const deleteArticle = (id) => {
  return articleRequest({
    url: `/article/delete/${id}`,
    method: 'delete'
  })
}

// 获取文章详情
export const getArticleDetail = (id) => {
  return articleRequest({
    url: `/article/detail/${id}`,
    method: 'get'
  })
}

// 获取分类列表
export const getCategories = () => {
  return articleRequest({
    url: '/article/categories',
    method: 'get'
  })
}

// 获取热门标签
export const getHotTags = (limit) => {
  return articleRequest({
    url: '/article/hot-tags',
    method: 'get',
    params: { limit }
  })
}

// 增加浏览量
export const incrementViewCount = (id) => {
  return articleRequest({
    url: `/article/view/${id}`,
    method: 'post'
  })
}

// ==================== 首页相关接口 ====================

// 获取推荐文章
export const getRecommendArticles = (limit) => {
  return articleRequest({
    url: '/article/home/recommend',
    method: 'get',
    params: { limit }
  })
}

// 获取热门作者榜
export const getHotAuthors = (limit) => {
  return articleRequest({
    url: '/article/home/hot-authors',
    method: 'get',
    params: { limit }
  })
}

// 获取热门文章排行
export const getHotArticles = (limit) => {
  return articleRequest({
    url: '/article/home/hot-articles',
    method: 'get',
    params: { limit }
  })
}
