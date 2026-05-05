<script setup>
/**
 * 登录注册页面
 */
import { ref, reactive } from 'vue'
import { useRouter } from 'vue-router'
import { useUserStore } from '../store/user'
import { ElMessage } from 'element-plus'

const router = useRouter()
const userStore = useUserStore()

// 当前页面状态：login | register
const currentMode = ref('login')

// 登录表单
const loginForm = reactive({
  username: '',
  password: ''
})

// 注册表单
const registerForm = reactive({
  username: '',
  password: '',
  confirmPassword: '',
  email: ''
})

// 表单引用
const loginFormRef = ref(null)
const registerFormRef = ref(null)

// 加载状态
const loginLoading = ref(false)
const registerLoading = ref(false)

// 切换模式
const switchMode = (mode) => {
  currentMode.value = mode
}

// 登录
const handleLogin = async () => {
  if (!loginForm.username || !loginForm.password) {
    ElMessage.warning('请输入账号和密码')
    return
  }

  loginLoading.value = true
  try {
    // 调用后端登录API
    const res = await userStore.login(loginForm)
    if (res.code === 200) {
      ElMessage.success('登录成功')
      router.push('/')
    } else {
      ElMessage.error(res.message || '登录失败')
    }
  } catch (error) {
    console.error('登录失败:', error)
    // 临时备用方案：如果后端连接失败，使用模拟数据登录
    if (loginForm.username === 'admin' && loginForm.password === '123456') {
      localStorage.setItem('token', 'mock-token-123456')
      localStorage.setItem('username', 'admin')
      localStorage.setItem('userId', '1')
      userStore.token = 'mock-token-123456'
      userStore.username = 'admin'
      userStore.userId = '1'
      ElMessage.success('登录成功（演示模式）')
      router.push('/')
    } else {
      ElMessage.error('登录失败，请重试或使用 admin / 123456 登录测试')
    }
  } finally {
    loginLoading.value = false
  }
}

// 注册
const handleRegister = async () => {
  if (!registerForm.username || !registerForm.password || !registerForm.email) {
    ElMessage.warning('请填写完整信息')
    return
  }

  if (registerForm.password !== registerForm.confirmPassword) {
    ElMessage.warning('两次密码输入不一致')
    return
  }

  registerLoading.value = true
  try {
    // 模拟注册
    ElMessage.success('注册成功，请登录')
    switchMode('login')
    registerForm.username = ''
    registerForm.password = ''
    registerForm.confirmPassword = ''
    registerForm.email = ''
  } catch (error) {
    ElMessage.error('注册失败，请重试')
  } finally {
    registerLoading.value = false
  }
}
</script>

<template>
  <div class="login-page">
    <div class="login-header">
      <div class="header-content">
        <div class="logo" @click="router.push('/')">
          <span class="logo-text">C博客</span>
        </div>
      </div>
    </div>

    <div class="login-main">
      <div class="login-container">
        <!-- 左侧装饰 -->
        <div class="login-left">
          <div class="login-decoration">
            <h2 class="decoration-title">欢迎来到C博客</h2>
            <p class="decoration-desc">分享技术，交流学习，让我们一起成长</p>
            <div class="decoration-features">
              <div class="feature-item">
                <svg viewBox="0 0 24 24" width="24" height="24" fill="currentColor">
                  <path d="M12 2C6.48 2 2 6.48 2 12s4.48 10 10 10 10-4.48 10-10S17.52 2 12 2zm-2 15l-5-5 1.41-1.41L10 14.17l7.59-7.59L19 8l-9 9z"></path>
                </svg>
                <span>原创技术文章</span>
              </div>
              <div class="feature-item">
                <svg viewBox="0 0 24 24" width="24" height="24" fill="currentColor">
                  <path d="M12 2C6.48 2 2 6.48 2 12s4.48 10 10 10 10-4.48 10-10S17.52 2 12 2zm-2 15l-5-5 1.41-1.41L10 14.17l7.59-7.59L19 8l-9 9z"></path>
                </svg>
                <span>活跃技术社区</span>
              </div>
              <div class="feature-item">
                <svg viewBox="0 0 24 24" width="24" height="24" fill="currentColor">
                  <path d="M12 2C6.48 2 2 6.48 2 12s4.48 10 10 10 10-4.48 10-10S17.52 2 12 2zm-2 15l-5-5 1.41-1.41L10 14.17l7.59-7.59L19 8l-9 9z"></path>
                </svg>
                <span>专业学习资源</span>
              </div>
            </div>
          </div>
        </div>

        <!-- 右侧表单 -->
        <div class="login-right">
          <div class="form-tabs">
            <button 
              class="form-tab"
              :class="{ active: currentMode === 'login' }"
              @click="switchMode('login')"
            >
              登录
            </button>
            <button 
              class="form-tab"
              :class="{ active: currentMode === 'register' }"
              @click="switchMode('register')"
            >
              注册
            </button>
          </div>

          <!-- 登录表单 -->
          <div v-show="currentMode === 'login'" class="form-wrapper">
            <div class="form-title">账号登录</div>
            <div class="form-content">
              <div class="form-item">
                <input 
                  v-model="loginForm.username"
                  type="text"
                  class="form-input"
                  placeholder="请输入账号"
                  @keyup.enter="handleLogin"
                />
              </div>
              <div class="form-item">
                <input 
                  v-model="loginForm.password"
                  type="password"
                  class="form-input"
                  placeholder="请输入密码"
                  @keyup.enter="handleLogin"
                />
              </div>
              <div class="form-options">
                <label class="remember-me">
                  <input type="checkbox" />
                  <span>记住我</span>
                </label>
                <a href="#" class="forgot-password">忘记密码？</a>
              </div>
              <button 
                class="submit-btn"
                :disabled="loginLoading"
                @click="handleLogin"
              >
                {{ loginLoading ? '登录中...' : '登录' }}
              </button>
              <div class="other-login">
                <span class="other-login-text">其他登录方式</span>
                <div class="other-login-icons">
                  <button class="other-login-btn">
                    <svg viewBox="0 0 24 24" width="20" height="20" fill="#07c160">
                      <path d="M8.691 2.188C3.891 2.188 0 5.476 0 9.53c0 2.212 1.17 4.203 3.002 5.55a.59.59 0 0 1 .213.665l-.39 1.48c-.019.07-.048.141-.048.213 0 .163.13.295.29.295a.326.326 0 0 0 .167-.054l1.903-1.114a.864.864 0 0 1 .717-.098 10.16 10.16 0 0 0 2.837.403c.276 0 .543-.027.811-.05-.857-2.578.157-4.972 1.932-6.446 1.703-1.415 3.882-1.98 5.853-1.838-.576-3.583-4.196-6.348-8.596-6.348zM5.785 5.991c.642 0 1.162.529 1.162 1.18a1.17 1.17 0 0 1-1.162 1.178A1.17 1.17 0 0 1 4.623 7.17c0-.651.52-1.18 1.162-1.18zm5.813 0c.642 0 1.162.529 1.162 1.18a1.17 1.17 0 0 1-1.162 1.178 1.17 1.17 0 0 1-1.162-1.178c0-.651.52-1.18 1.162-1.18zm5.34 2.867c-1.797-.052-3.746.512-5.28 1.786-1.72 1.428-2.687 3.72-1.78 6.22.942 2.453 3.666 4.229 6.884 4.229.826 0 1.622-.12 2.361-.336a.722.722 0 0 1 .598.082l1.584.926a.272.272 0 0 0 .14.047c.134 0 .24-.111.24-.247 0-.06-.023-.12-.038-.177l-.327-1.233a.582.582 0 0 1-.023-.156.49.49 0 0 1 .201-.398C23.024 18.48 24 16.82 24 14.98c0-3.21-2.931-5.837-7.062-6.122zm-2.036 2.955c.535 0 .969.44.969.982a.976.976 0 0 1-.969.983.976.976 0 0 1-.969-.983c0-.542.434-.982.97-.982zm4.844 0c.535 0 .969.44.969.982a.976.976 0 0 1-.969.983.976.976 0 0 1-.969-.983c0-.542.434-.982.97-.982z"></path>
                    </svg>
                  </button>
                  <button class="other-login-btn">
                    <svg viewBox="0 0 24 24" width="20" height="20" fill="#e6162d">
                      <path d="M12.288 10.464h2.112v2.208h-2.112zm-3.264 0h2.112v2.208H9.024zm1.632-7.104C4.896 3.36.528 7.728.528 12s4.368 8.64 10.128 8.64S20.784 16.272 20.784 12 16.416 3.36 10.656 3.36zm0 15.36c-3.744 0-6.816-3.072-6.816-6.816s3.072-6.816 6.816-6.816 6.816 3.072 6.816 6.816-3.072 6.816-6.816 6.816z"></path>
                    </svg>
                  </button>
                  <button class="other-login-btn">
                    <svg viewBox="0 0 24 24" width="20" height="20" fill="#1e80ff">
                      <path d="M12 0C5.373 0 0 5.373 0 12s5.373 12 12 12 12-5.373 12-12S18.627 0 12 0zm5.304 16.344c-.384.648-.864 1.176-1.512 1.512-.72.36-1.56.504-2.52.432l-.216-.072c-.648-.216-1.152-.552-1.512-1.008-.36-.456-.576-1.008-.648-1.656-.072-.648-.024-1.272.144-1.872.168-.6.432-1.128.792-1.584.36-.456.816-.816 1.368-1.08.552-.264 1.128-.384 1.728-.36.6.024 1.128.192 1.584.504.456.312.816.72 1.08 1.224.264.504.384 1.056.36 1.656-.024.624-.192 1.176-.504 1.656zM12 3.84c1.44 0 2.688.528 3.744 1.584 1.056 1.056 1.584 2.304 1.584 3.744s-.528 2.688-1.584 3.744c-1.056 1.056-2.304 1.584-3.744 1.584s-2.688-.528-3.744-1.584C7.2 11.808 6.672 10.56 6.672 9.168s.528-2.688 1.584-3.744C9.312 4.368 10.56 3.84 12 3.84zm-4.896.912c-.528 0-.96.432-.96.96s.432.96.96.96.96-.432.96-.96-.432-.96-.96-.96z"></path>
                    </svg>
                  </button>
                </div>
              </div>
            </div>
          </div>

          <!-- 注册表单 -->
          <div v-show="currentMode === 'register'" class="form-wrapper">
            <div class="form-title">账号注册</div>
            <div class="form-content">
              <div class="form-item">
                <input 
                  v-model="registerForm.username"
                  type="text"
                  class="form-input"
                  placeholder="请输入账号"
                />
              </div>
              <div class="form-item">
                <input 
                  v-model="registerForm.email"
                  type="email"
                  class="form-input"
                  placeholder="请输入邮箱"
                />
              </div>
              <div class="form-item">
                <input 
                  v-model="registerForm.password"
                  type="password"
                  class="form-input"
                  placeholder="请输入密码"
                />
              </div>
              <div class="form-item">
                <input 
                  v-model="registerForm.confirmPassword"
                  type="password"
                  class="form-input"
                  placeholder="请确认密码"
                />
              </div>
              <div class="form-options">
                <label class="agree-terms">
                  <input type="checkbox" />
                  <span>我已阅读并同意 <a href="#">《用户协议》</a> 和 <a href="#">《隐私政策》</a></span>
                </label>
              </div>
              <button 
                class="submit-btn"
                :disabled="registerLoading"
                @click="handleRegister"
              >
                {{ registerLoading ? '注册中...' : '立即注册' }}
              </button>
            </div>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<style scoped>
.login-page {
  min-height: 100vh;
  background: linear-gradient(135deg, #f5f7fa 0%, #e8f3ff 100%);
  display: flex;
  flex-direction: column;
}

/* 头部 */
.login-header {
  background: #fff;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.06);
}

.header-content {
  width: 1200px;
  margin: 0 auto;
  height: 72px;
  display: flex;
  align-items: center;
}

.logo {
  cursor: pointer;
}

.logo-text {
  font-size: 28px;
  font-weight: 700;
  color: #213d76;
}

/* 主内容 */
.login-main {
  flex: 1;
  display: flex;
  align-items: center;
  justify-content: center;
  padding: 40px 0;
}

.login-container {
  width: 960px;
  background: #fff;
  border-radius: 12px;
  box-shadow: 0 8px 32px rgba(0, 0, 0, 0.1);
  display: flex;
  overflow: hidden;
}

/* 左侧装饰 */
.login-left {
  width: 420px;
  background: linear-gradient(135deg, #213d76 0%, #3a66cc 100%);
  padding: 60px 40px;
  display: flex;
  align-items: center;
}

.login-decoration {
  color: #fff;
}

.decoration-title {
  font-size: 28px;
  font-weight: 700;
  margin: 0 0 16px;
}

.decoration-desc {
  font-size: 16px;
  opacity: 0.9;
  margin: 0 0 40px;
  line-height: 1.6;
}

.decoration-features {
  display: flex;
  flex-direction: column;
  gap: 24px;
}

.feature-item {
  display: flex;
  align-items: center;
  gap: 12px;
  font-size: 15px;
}

/* 右侧表单 */
.login-right {
  flex: 1;
  padding: 48px 60px;
}

.form-tabs {
  display: flex;
  gap: 32px;
  margin-bottom: 40px;
  border-bottom: 2px solid #f0f0f0;
}

.form-tab {
  padding: 12px 0;
  background: none;
  border: none;
  font-size: 18px;
  font-weight: 600;
  color: #86909c;
  cursor: pointer;
  position: relative;
  transition: color 0.2s;
}

.form-tab:hover {
  color: #213d76;
}

.form-tab.active {
  color: #213d76;
}

.form-tab.active::after {
  content: '';
  position: absolute;
  bottom: -2px;
  left: 0;
  right: 0;
  height: 2px;
  background: #213d76;
}

.form-wrapper {
  animation: fadeIn 0.3s ease;
}

@keyframes fadeIn {
  from {
    opacity: 0;
    transform: translateY(10px);
  }
  to {
    opacity: 1;
    transform: translateY(0);
  }
}

.form-title {
  font-size: 22px;
  font-weight: 600;
  color: #1d2129;
  margin-bottom: 32px;
}

.form-content {
  display: flex;
  flex-direction: column;
  gap: 20px;
}

.form-item {
  display: flex;
  flex-direction: column;
}

.form-input {
  width: 100%;
  height: 48px;
  padding: 0 16px;
  border: 1px solid #e5e6eb;
  border-radius: 8px;
  font-size: 15px;
  transition: all 0.2s;
  outline: none;
}

.form-input:focus {
  border-color: #213d76;
  box-shadow: 0 0 0 3px rgba(33, 61, 118, 0.1);
}

.form-input::placeholder {
  color: #86909c;
}

.form-options {
  display: flex;
  justify-content: space-between;
  align-items: center;
  font-size: 14px;
}

.remember-me,
.agree-terms {
  display: flex;
  align-items: center;
  gap: 8px;
  color: #4e5969;
  cursor: pointer;
}

.forgot-password {
  color: #213d76;
  text-decoration: none;
}

.forgot-password:hover {
  text-decoration: underline;
}

.agree-terms a {
  color: #213d76;
  text-decoration: none;
}

.agree-terms a:hover {
  text-decoration: underline;
}

.submit-btn {
  width: 100%;
  height: 48px;
  background: linear-gradient(135deg, #213d76, #3a66cc);
  color: #fff;
  border: none;
  border-radius: 24px;
  font-size: 16px;
  font-weight: 600;
  cursor: pointer;
  transition: all 0.2s;
  margin-top: 8px;
}

.submit-btn:hover:not(:disabled) {
  background: linear-gradient(135deg, #1a2f5c, #2d50a3);
  transform: translateY(-2px);
  box-shadow: 0 4px 12px rgba(33, 61, 118, 0.3);
}

.submit-btn:disabled {
  opacity: 0.7;
  cursor: not-allowed;
}

.other-login {
  margin-top: 24px;
  padding-top: 24px;
  border-top: 1px solid #f0f0f0;
}

.other-login-text {
  display: block;
  text-align: center;
  font-size: 14px;
  color: #86909c;
  margin-bottom: 16px;
}

.other-login-icons {
  display: flex;
  justify-content: center;
  gap: 20px;
}

.other-login-btn {
  width: 44px;
  height: 44px;
  background: #f7f8fa;
  border: none;
  border-radius: 50%;
  display: flex;
  align-items: center;
  justify-content: center;
  cursor: pointer;
  transition: all 0.2s;
}

.other-login-btn:hover {
  background: #eff4ff;
  transform: translateY(-2px);
}
</style>
