<script setup>
import { ref, reactive, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage, ElMessageBox } from 'element-plus'
import { getList, deleteArticle } from '../../api/article'

const router = useRouter()

// 搜索表单
const searchForm = reactive({
  title: ''
})

// 表格数据
const tableData = ref([])

// 分页数据
const pagination = reactive({
  currentPage: 1,
  pageSize: 10,
  total: 0
})

// 加载状态
const loading = ref(false)

// 获取文章列表
const fetchList = async () => {
  loading.value = true
  try {
    // 模拟数据
    tableData.value = [
      {
        id: 1,
        title: 'Vue3 组合式 API 详解',
        author: '张三',
        createTime: '2024-01-15 10:30:00',
        status: '已发布'
      },
      {
        id: 2,
        title: 'Element Plus 使用指南',
        author: '李四',
        createTime: '2024-01-14 15:20:00',
        status: '草稿'
      },
      {
        id: 3,
        title: 'Vite5 新特性介绍',
        author: '王五',
        createTime: '2024-01-13 09:15:00',
        status: '已发布'
      }
    ]
    pagination.total = 50
    // 实际项目中调用接口
    // const res = await getList({
    //   page: pagination.currentPage,
    //   pageSize: pagination.pageSize,
    //   title: searchForm.title
    // })
    // tableData.value = res.list
    // pagination.total = res.total
  } catch (error) {
    console.error('获取列表失败:', error)
  } finally {
    loading.value = false
  }
}

// 搜索
const handleSearch = () => {
  pagination.currentPage = 1
  fetchList()
}

// 重置搜索
const handleReset = () => {
  searchForm.title = ''
  handleSearch()
}

// 新增文章
const handleAdd = () => {
  router.push('/admin/article/edit')
}

// 编辑文章
const handleEdit = (row) => {
  router.push(`/admin/article/edit?id=${row.id}`)
}

// 删除文章
const handleDelete = async (row) => {
  try {
    await ElMessageBox.confirm(`确定要删除文章《${row.title}》吗?`, '提示', {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning'
    })
    // 实际项目中调用接口
    // await deleteArticle(row.id)
    ElMessage.success('删除成功')
    fetchList()
  } catch (error) {
    if (error !== 'cancel') {
      console.error('删除失败:', error)
    }
  }
}

// 分页变化
const handleCurrentChange = (page) => {
  pagination.currentPage = page
  fetchList()
}

const handleSizeChange = (size) => {
  pagination.pageSize = size
  pagination.currentPage = 1
  fetchList()
}

onMounted(() => {
  fetchList()
})
</script>

<template>
  <div class="article-list">
    <el-card class="search-card">
      <el-form :model="searchForm" inline>
        <el-form-item label="文章标题">
          <el-input v-model="searchForm.title" placeholder="请输入文章标题" clearable />
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="handleSearch">
            <el-icon><Search /></el-icon>
            搜索
          </el-button>
          <el-button @click="handleReset">
            <el-icon><RefreshLeft /></el-icon>
            重置
          </el-button>
        </el-form-item>
      </el-form>
    </el-card>

    <el-card class="table-card">
      <template #header>
        <div class="card-header">
          <span>文章列表</span>
          <el-button type="primary" @click="handleAdd">
            <el-icon><Plus /></el-icon>
            新增文章
          </el-button>
        </div>
      </template>

      <el-table :data="tableData" v-loading="loading" border stripe>
        <el-table-column prop="id" label="ID" width="80" />
        <el-table-column prop="title" label="文章标题" />
        <el-table-column prop="author" label="作者" width="120" />
        <el-table-column prop="createTime" label="创建时间" width="180" />
        <el-table-column prop="status" label="状态" width="100">
          <template #default="{ row }">
            <el-tag :type="row.status === '已发布' ? 'success' : 'info'">
              {{ row.status }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column label="操作" width="200" fixed="right">
          <template #default="{ row }">
            <el-button type="primary" link size="small" @click="handleEdit(row)">
              编辑
            </el-button>
            <el-button type="danger" link size="small" @click="handleDelete(row)">
              删除
            </el-button>
          </template>
        </el-table-column>
      </el-table>

      <el-pagination
        v-model:current-page="pagination.currentPage"
        v-model:page-size="pagination.pageSize"
        :page-sizes="[10, 20, 50, 100]"
        :total="pagination.total"
        layout="total, sizes, prev, pager, next, jumper"
        style="margin-top: 20px; justify-content: flex-end"
        @current-change="handleCurrentChange"
        @size-change="handleSizeChange"
      />
    </el-card>
  </div>
</template>

<style scoped>
.article-list {
  width: 100%;
}

.search-card {
  margin-bottom: 20px;
}

.table-card {
  margin-bottom: 20px;
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  font-weight: bold;
}
</style>
