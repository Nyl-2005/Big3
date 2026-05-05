import { defineStore } from 'pinia'
import { ref } from 'vue'
import { login as loginApi } from '../api/user'

export const useUserStore = defineStore('user', () => {
  // 用户信息
  const token = ref(localStorage.getItem('token') || '')
  const username = ref(localStorage.getItem('username') || '管理员')
  const userId = ref(localStorage.getItem('userId') || '')

  // 登录
  const login = async (loginForm) => {
    const res = await loginApi(loginForm)
    // 后端返回 { code: 200, message: 'success', data: { token: 'xxx', username: 'xxx', userId: 1 } }
    if (res.code === 200 && res.data) {
      const loginData = res.data
      token.value = loginData.token
      username.value = loginData.username || loginForm.username
      userId.value = loginData.userId || ''
      // 保存到 localStorage
      localStorage.setItem('token', loginData.token)
      localStorage.setItem('username', username.value)
      if (loginData.userId) {
        localStorage.setItem('userId', loginData.userId)
      }
    }
    return res
  }

  // 退出登录
  const logout = () => {
    token.value = ''
    username.value = ''
    userId.value = ''
    localStorage.removeItem('token')
    localStorage.removeItem('username')
    localStorage.removeItem('userId')
  }

  return {
    token,
    username,
    userId,
    login,
    logout
  }
})
