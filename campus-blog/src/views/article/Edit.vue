<script setup>
import { ref, reactive, onMounted, computed } from 'vue'
import { useRouter, useRoute } from 'vue-router'
import { ElMessage } from 'element-plus'
import { publishArticle, getArticleDetail, getCategories, getHotTags } from '../../api/article'

const router = useRouter()
const route = useRoute()

// 表单引用
const articleFormRef = ref(null)

// 分类列表
const categories = ref([])

// 热门标签
const hotTags = ref([])

// 表单数据
const articleForm = reactive({
  id: null,
  title: '',
  summary: '',
  content: '',
  contentType: 'HTML',
  cover: '',
  categoryId: null,
  tagIds: [],
  publishNow: 0
})

// 表单验证规则
const articleRules = {
  title: [
    { required: true, message: '请输入文章标题', trigger: 'blur' },
    { min: 2, max: 100, message: '标题长度在 2 到 100 个字符', trigger: 'blur' }
  ],
  content: [
    { required: true, message: '请输入文章内容', trigger: 'blur' }
  ],
  categoryId: [
    { required: true, message: '请选择文章分类', trigger: 'change' }
  ]
}

// 加载状态
const loading = ref(false)
const submitLoading = ref(false)

// 是否为编辑模式
const isEdit = computed(() => !!route.query.id)

// 获取分类列表
const fetchCategories = async () => {
  try {
    const res = await getCategories()
    categories.value = res.data
  } catch (error) {
    console.error('获取分类失败:', error)
  }
}

// 获取热门标签
const fetchHotTags = async () => {
  try {
    const res = await getHotTags(20)
    hotTags.value = res.data
  } catch (error) {
    console.error('获取热门标签失败:', error)
  }
}

// 获取文章详情
const fetchDetail = async (id) => {
  loading.value = true
  try {
    const res = await getArticleDetail(id)
    const article = res.data
    articleForm.id = article.id
    articleForm.title = article.title
    articleForm.summary = article.summary
    articleForm.content = article.content
    articleForm.categoryId = article.categoryId
  } catch (error) {
    console.error('获取详情失败:', error)
    ElMessage.error('获取文章详情失败')
  } finally {
    loading.value = false
  }
}

// 保存草稿
const handleSaveDraft = async () => {
  articleForm.publishNow = 0
  await submitForm()
}

// 直接发布
const handlePublish = async () => {
  articleForm.publishNow = 1
  await submitForm()
}

// 提交表单
const submitForm = async () => {
  if (!articleFormRef.value) return
  
  await articleFormRef.value.validate(async (valid) => {
    if (valid) {
      submitLoading.value = true
      try {
        const res = await publishArticle({
          id: articleForm.id,
          title: articleForm.title,
          summary: articleForm.summary,
          content: articleForm.content,
          contentType: articleForm.contentType,
          cover: articleForm.cover,
          categoryId: articleForm.categoryId,
          tagIds: articleForm.tagIds,
          publishNow: articleForm.publishNow
        })
        
        const action = articleForm.publishNow === 1 ? '发布' : '保存'
        ElMessage.success(action + '成功')
        router.push('/admin/article/list')
      } catch (error) {
        console.error('提交失败:', error)
        ElMessage.error(error.message || '提交失败，请重试')
      } finally {
        submitLoading.value = false
      }
    }
  })
}

// 取消
const handleCancel = () => {
  router.push('/admin/article/list')
}

onMounted(() => {
  fetchCategories()
  fetchHotTags()
  if (route.query.id) {
    fetchDetail(route.query.id)
  }
})
</script>

<template>
  <div class="article-edit">
    <el-card>
      <template #header>
        <div class="card-header">
          <span>{{ isEdit ? '编辑文章' : '新增文章' }}</span>
        </div>
      </template>

      <el-form
        ref="articleFormRef"
        :model="articleForm"
        :rules="articleRules"
        label-width="100px"
        v-loading="loading"
      >
        <el-form-item label="文章标题" prop="title">
          <el-input
            v-model="articleForm.title"
            placeholder="请输入文章标题"
            maxlength="100"
            show-word-limit
          />
        </el-form-item>

        <el-form-item label="文章摘要" prop="summary">
          <el-input
            v-model="articleForm.summary"
            type="textarea"
            :rows="3"
            placeholder="请输入文章摘要（可选）"
            maxlength="500"
            show-word-limit
          />
        </el-form-item>

        <el-form-item label="文章分类" prop="categoryId">
          <el-select v-model="articleForm.categoryId" placeholder="请选择文章分类" style="width: 100%">
            <el-option
              v-for="category in categories"
              :key="category.id"
              :label="category.name"
              :value="category.id"
            >
              <span>{{ category.name }}</span>
              <span v-if="category.description" style="margin-left: 10px; color: #909399; font-size: 12px">
                {{ category.description }}
              </span>
            </el-option>
          </el-select>
        </el-form-item>

        <el-form-item label="文章标签" prop="tags">
          <el-select
            v-model="articleForm.tagIds"
            multiple
            filterable
            allow-create
            placeholder="请选择或输入标签"
            style="width: 100%"
          >
            <el-option
              v-for="tag in hotTags"
              :key="tag"
              :label="tag"
              :value="tag"
            />
          </el-select>
        </el-form-item>

        <el-form-item label="文章内容" prop="content">
          <el-input
            v-model="articleForm.content"
            type="textarea"
            :rows="18"
            placeholder="请输入文章内容（支持富文本/Markdown）"
          />
        </el-form-item>

        <el-form-item>
          <el-button type="primary" :loading="submitLoading" @click="handlePublish">
            立即发布
          </el-button>
          <el-button :loading="submitLoading" @click="handleSaveDraft">
            保存草稿
          </el-button>
          <el-button @click="handleCancel">取消</el-button>
        </el-form-item>
      </el-form>
    </el-card>
  </div>
</template>

<style scoped>
.article-edit {
  width: 100%;
}

.card-header {
  font-weight: bold;
}
</style>
