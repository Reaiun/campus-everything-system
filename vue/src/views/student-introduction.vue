<template>
  <div style="padding: 20px;">
    <!-- 顶部操作栏 -->
    <div class="card" style="padding:15px;margin-bottom:20px;display:flex;align-items:center;gap:10px;flex-wrap:wrap;">
      <el-input v-model="data.title" placeholder="搜索资讯标题"
                style="width:240px;" :prefix-icon="Search" clearable @clear="load" />
      <el-select v-model="data.categoryId" placeholder="按分类筛选" style="width:160px;" clearable @clear="load" @change="load">
        <el-option v-for="item in data.categories" :key="item.id" :label="item.title" :value="item.id" />
      </el-select>
      <el-button type="primary" @click="load">查询</el-button>
      <el-button @click="reset">重置</el-button>
    </div>

    <!-- 资讯卡片列表 -->
    <div v-if="data.tableData.length > 0" style="display:grid;grid-template-columns: repeat(auto-fill, minmax(320px, 1fr));gap:20px;">
      <div v-for="item in data.tableData" :key="item.id" class="card news-card" @click="router.push('/student/introduction-detail?id=' + item.id)">
        <el-image v-if="item.img" :src="item.img" fit="cover"
                  style="width:100%;height:180px;border-radius:6px 6px 0 0;" />
        <div v-else style="width:100%;height:180px;border-radius:6px 6px 0 0;background:linear-gradient(135deg, #e67e22, #f0a030);display:flex;align-items:center;justify-content:center;">
          <el-icon size="48" color="#fff"><Reading /></el-icon>
        </div>
        <div style="padding:15px;">
          <h4 style="margin:0 0 8px 0;overflow:hidden;text-overflow:ellipsis;white-space:nowrap;">{{ item.title }}</h4>
          <p style="margin:0 0 10px 0;color:#666;font-size:13px;display:-webkit-box;-webkit-line-clamp:2;-webkit-box-orient:vertical;overflow:hidden;min-height:36px;">
            {{ stripHtml(item.content) }}
          </p>
          <div style="display:flex;justify-content:space-between;align-items:center;color:#999;font-size:12px;">
            <span>
              <el-tag size="small" type="primary">{{ item.categoryTitle || '未分类' }}</el-tag>
            </span>
            <span>{{ item.time }}</span>
          </div>
        </div>
      </div>
    </div>
    <el-empty v-else description="暂无资讯" :image-size="120"/>

    <!-- 分页 -->
    <div style="margin-top:20px;text-align:center;" v-if="data.total > 0">
      <el-pagination
          v-model:current-page="data.currentPage"
          :page-size="data.pageSize"
          :total="data.total"
          layout="prev, pager, next"
          @current-change="load"
      />
    </div>
  </div>
</template>

<script setup>
import {reactive, onMounted} from 'vue'
import {Search, Reading} from '@element-plus/icons-vue'
import request from '@/utils/request'
import router from '@/router'

const data = reactive({
  title: '',
  categoryId: null,
  categories: [],
  tableData: [],
  currentPage: 1,
  pageSize: 12,
  total: 0,
})

onMounted(() => {
  loadCategories()
  load()
})

const loadCategories = () => {
  request.get('/category/selectAll').then(res => {
    if (res.code == '200') {
      data.categories = res.data || []
    }
  })
}

const load = () => {
  request.get('/introduction/selectPage', {
    params: {
      currentPage: data.currentPage,
      pageSize: data.pageSize,
      title: data.title,
      categoryId: data.categoryId || '',
    }
  }).then(res => {
    if (res.code == '200') {
      data.tableData = res.data?.list || []
      data.total = res.data?.total || 0
    }
  })
}

const reset = () => {
  data.title = ''
  data.categoryId = null
  data.currentPage = 1
  load()
}

const stripHtml = (html) => {
  if (!html) return ''
  return html.replace(/<[^>]+>/g, '').replace(/&nbsp;/g, ' ')
}
</script>

<style scoped>
.news-card {
  cursor: pointer;
  transition: transform 0.2s, box-shadow 0.2s;
  padding: 0;
  overflow: hidden;
}
.news-card:hover {
  transform: translateY(-4px);
  box-shadow: 0 6px 20px rgba(0,0,0,0.1);
}
</style>
