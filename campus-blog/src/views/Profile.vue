<script setup>
import { ref, reactive, onMounted } from 'vue'
import { ElMessage } from 'element-plus'
import { Plus, Edit, User, Calendar, Location, Document } from '@element-plus/icons-vue'
import { getUserInfo, updateUser, updatePassword } from '../api/user'
import { useUserStore } from '../store/user'

const userStore = useUserStore()

// 是否显示编辑对话框
const showEditDialog = ref(false)
const showPasswordDialog = ref(false)

// 用户信息展示
const userInfo = reactive({
  id: null,
  username: '',
  nickname: '',
  avatar: '',
  email: '',
  phone: '',
  bio: '',
  role: '',
  createTime: '',
  articleCount: 0,
  followerCount: 0,
  followingCount: 0
})

// 编辑表单
const editForm = reactive({
  nickname: '',
  avatar: '',
  email: '',
  phone: '',
  bio: ''
})

// 密码修改表单
const passwordForm = reactive({
  oldPassword: '',
  newPassword: '',
  confirmPassword: ''
})

// 密码表单验证规则
const passwordRules = {
  oldPassword: [
    { required: true, message: '请输入原密码', trigger: 'blur' }
  ],
  newPassword: [
    { required: true, message: '请输入新密码', trigger: 'blur' },
    { min: 6, max: 20, message: '密码长度在 6 到 20 个字符', trigger: 'blur' }
  ],
  confirmPassword: [
    { required: true, message: '请确认新密码', trigger: 'blur' },
    {
      validator: (rule, value, callback) => {
        if (value !== passwordForm.newPassword) {
          callback(new Error('两次输入的密码不一致'))
        } else {
          callback()
        }
      },
      trigger: 'blur'
    }
  ]
}

// 加载用户信息
const loadUserInfo = async () => {
  try {
    // 模拟数据
    userInfo.id = userStore.userId || 1
    userInfo.username = userStore.username || 'demoUser'
    userInfo.nickname = '张三'
    userInfo.avatar = ''
    userInfo.email = 'zhangsan@example.com'
    userInfo.phone = '13800138000'
    userInfo.bio = '热爱编程，热爱生活，分享技术文章，一起学习进步！'
    userInfo.role = '学生'
    userInfo.createTime = '2024-01-01 10:00:00'
    userInfo.articleCount = 12
    userInfo.followerCount = 88
    userInfo.followingCount = 35
    
    // 实际项目中调用接口
    // const res = await getUserInfo(userStore.userId)
    // Object.assign(userInfo, res)
  } catch (error) {
    console.error('加载用户信息失败:', error)
  }
}

// 打开编辑对话框
const openEditDialog = () => {
  editForm.nickname = userInfo.nickname
  editForm.avatar = userInfo.avatar
  editForm.email = userInfo.email
  editForm.phone = userInfo.phone
  editForm.bio = userInfo.bio
  showEditDialog.value = true
}

// 打开密码修改对话框
const openPasswordDialog = () => {
  passwordForm.oldPassword = ''
  passwordForm.newPassword = ''
  passwordForm.confirmPassword = ''
  showPasswordDialog.value = true
}

// 处理头像上传
const handleAvatarUpload = (e) => {
  const file = e.target.files[0]
  if (file) {
    const reader = new FileReader()
    reader.onload = (event) => {
      editForm.avatar = event.target.result
    }
    reader.readAsDataURL(file)
  }
}

// 保存编辑
const handleSaveEdit = async () => {
  try {
    // 实际项目中调用接口
    // await updateUser(editForm)
    
    // 更新展示数据
    userInfo.nickname = editForm.nickname
    userInfo.avatar = editForm.avatar
    userInfo.email = editForm.email
    userInfo.phone = editForm.phone
    userInfo.bio = editForm.bio
    
    ElMessage.success('保存成功')
    showEditDialog.value = false
  } catch (error) {
    console.error('保存失败:', error)
    ElMessage.error('保存失败，请重试')
  }
}

// 修改密码
const handleSavePassword = async (formRef) => {
  if (!formRef) return
  
  await formRef.validate(async (valid) => {
    if (valid) {
      try {
        // 实际项目中调用接口
        // await updatePassword({
        //   userId: userStore.userId,
        //   oldPassword: passwordForm.oldPassword,
        //   newPassword: passwordForm.newPassword
        // })
        
        ElMessage.success('密码修改成功')
        showPasswordDialog.value = false
      } catch (error) {
        console.error('修改密码失败:', error)
        ElMessage.error('修改密码失败，请重试')
      }
    }
  })
}

onMounted(() => {
  loadUserInfo()
})
</script>

<template>
  <div class="profile-page">
    <!-- 用户信息卡片 -->
    <el-card class="profile-card">
      <div class="profile-header">
        <div class="avatar-section">
          <div class="avatar-wrapper">
            <el-avatar :size="100" :src="userInfo.avatar">
              <el-icon><User /></el-icon>
            </el-avatar>
          </div>
          <div class="user-basic">
            <h2 class="username">{{ userInfo.nickname || userInfo.username }}</h2>
            <div class="user-meta">
              <el-tag size="small" type="primary">
                {{ userInfo.role }}
              </el-tag>
              <span class="join-time">
                <el-icon><Calendar /></el-icon>
                加入时间：{{ userInfo.createTime }}
              </span>
            </div>
          </div>
        </div>
        
        <div class="action-buttons">
          <el-button type="primary" @click="openEditDialog">
            <el-icon><Edit /></el-icon>
            编辑资料
          </el-button>
          <el-button @click="openPasswordDialog">
            修改密码
          </el-button>
        </div>
      </div>

      <!-- 统计数据 -->
      <div class="stats-section">
        <div class="stat-item">
          <div class="stat-number">{{ userInfo.articleCount }}</div>
          <div class="stat-label">
            <el-icon><Document /></el-icon>
            文章
          </div>
        </div>
        <div class="stat-divider"></div>
        <div class="stat-item">
          <div class="stat-number">{{ userInfo.followerCount }}</div>
          <div class="stat-label">粉丝</div>
        </div>
        <div class="stat-divider"></div>
        <div class="stat-item">
          <div class="stat-number">{{ userInfo.followingCount }}</div>
          <div class="stat-label">关注</div>
        </div>
      </div>

      <!-- 详细信息 -->
      <div class="info-section">
        <el-descriptions :column="2" border>
          <el-descriptions-item label="用户名">
            {{ userInfo.username }}
          </el-descriptions-item>
          <el-descriptions-item label="昵称">
            {{ userInfo.nickname || '-' }}
          </el-descriptions-item>
          <el-descriptions-item label="邮箱">
            {{ userInfo.email || '-' }}
          </el-descriptions-item>
          <el-descriptions-item label="手机号">
            {{ userInfo.phone || '-' }}
          </el-descriptions-item>
          <el-descriptions-item label="个人简介" :span="2">
            {{ userInfo.bio || '这个人很懒，什么都没写~' }}
          </el-descriptions-item>
        </el-descriptions>
      </div>
    </el-card>

    <!-- 编辑资料对话框 -->
    <el-dialog
      v-model="showEditDialog"
      title="编辑资料"
      width="600px"
      :close-on-click-modal="false"
    >
      <el-form :model="editForm" label-width="100px">
        <el-form-item label="头像">
          <div class="avatar-upload">
            <div class="avatar-preview" @click="() => document.getElementById('avatarInput').click()">
              <el-avatar :size="80" :src="editForm.avatar">
                <el-icon><Plus /></el-icon>
              </el-avatar>
              <div class="upload-hint">点击上传</div>
            </div>
            <input
              id="avatarInput"
              type="file"
              accept="image/*"
              style="display: none"
              @change="handleAvatarUpload"
            />
          </div>
        </el-form-item>
        <el-form-item label="昵称">
          <el-input v-model="editForm.nickname" placeholder="请输入昵称" />
        </el-form-item>
        <el-form-item label="邮箱">
          <el-input v-model="editForm.email" placeholder="请输入邮箱" />
        </el-form-item>
        <el-form-item label="手机号">
          <el-input v-model="editForm.phone" placeholder="请输入手机号" />
        </el-form-item>
        <el-form-item label="个人简介">
          <el-input
            v-model="editForm.bio"
            type="textarea"
            :rows="4"
            placeholder="介绍一下自己吧~"
          />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="showEditDialog = false">取消</el-button>
        <el-button type="primary" @click="handleSaveEdit">保存</el-button>
      </template>
    </el-dialog>

    <!-- 修改密码对话框 -->
    <el-dialog
      v-model="showPasswordDialog"
      title="修改密码"
      width="500px"
      :close-on-click-modal="false"
    >
      <el-form
        ref="passwordFormRef"
        :model="passwordForm"
        :rules="passwordRules"
        label-width="100px"
      >
        <el-form-item label="原密码" prop="oldPassword">
          <el-input
            v-model="passwordForm.oldPassword"
            type="password"
            placeholder="请输入原密码"
            show-password
          />
        </el-form-item>
        <el-form-item label="新密码" prop="newPassword">
          <el-input
            v-model="passwordForm.newPassword"
            type="password"
            placeholder="请输入新密码"
            show-password
          />
        </el-form-item>
        <el-form-item label="确认密码" prop="confirmPassword">
          <el-input
            v-model="passwordForm.confirmPassword"
            type="password"
            placeholder="请再次输入新密码"
            show-password
          />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="showPasswordDialog = false">取消</el-button>
        <el-button type="primary" @click="handleSavePassword(passwordFormRef)">
          确定修改
        </el-button>
      </template>
    </el-dialog>
  </div>
</template>

<style scoped>
.profile-page {
  max-width: 1000px;
  margin: 0 auto;
  padding: 20px;
}

.profile-card {
  border-radius: 8px;
}

.profile-header {
  display: flex;
  justify-content: space-between;
  align-items: flex-start;
  margin-bottom: 30px;
}

.avatar-section {
  display: flex;
  align-items: flex-start;
  gap: 20px;
}

.avatar-wrapper {
  flex-shrink: 0;
}

.user-basic {
  flex: 1;
}

.username {
  font-size: 24px;
  font-weight: bold;
  margin: 0 0 12px 0;
  color: #303133;
}

.user-meta {
  display: flex;
  align-items: center;
  gap: 16px;
  flex-wrap: wrap;
}

.join-time {
  display: flex;
  align-items: center;
  gap: 4px;
  color: #909399;
  font-size: 14px;
}

.action-buttons {
  display: flex;
  gap: 12px;
}

.stats-section {
  display: flex;
  align-items: center;
  justify-content: center;
  gap: 40px;
  padding: 24px 0;
  border-top: 1px solid #ebeef5;
  border-bottom: 1px solid #ebeef5;
  margin-bottom: 30px;
}

.stat-item {
  text-align: center;
  cursor: pointer;
  transition: all 0.3s;
}

.stat-item:hover {
  transform: translateY(-2px);
}

.stat-number {
  font-size: 28px;
  font-weight: bold;
  color: #409eff;
  margin-bottom: 6px;
}

.stat-label {
  font-size: 14px;
  color: #606266;
  display: flex;
  align-items: center;
  justify-content: center;
  gap: 4px;
}

.stat-divider {
  width: 1px;
  height: 40px;
  background-color: #ebeef5;
}

.info-section {
  margin-top: 10px;
}

.avatar-upload {
  display: flex;
  align-items: center;
}

.avatar-preview {
  position: relative;
  cursor: pointer;
}

.avatar-preview:hover .upload-hint {
  opacity: 1;
}

.upload-hint {
  position: absolute;
  bottom: 0;
  left: 0;
  right: 0;
  background: rgba(0, 0, 0, 0.5);
  color: white;
  font-size: 12px;
  text-align: center;
  padding: 4px 0;
  border-radius: 0 0 40px 40px;
  opacity: 0;
  transition: opacity 0.3s;
}

@media (max-width: 768px) {
  .profile-header {
    flex-direction: column;
    gap: 16px;
  }

  .action-buttons {
    width: 100%;
  }

  .stats-section {
    gap: 20px;
  }

  .stat-number {
    font-size: 22px;
  }
}
</style>
