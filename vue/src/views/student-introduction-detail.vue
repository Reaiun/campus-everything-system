<template>
  <div style="padding:20px;max-width:900px;margin:0 auto;">
    <div class="card" style="padding:30px;">
      <!-- 标题 -->
      <h2 style="margin:0 0 15px 0;color:#e67e22;">{{ data.detail.title }}</h2>

      <!-- 元信息 -->
      <div style="display:flex;align-items:center;gap:20px;color:#999;font-size:13px;margin-bottom:20px;padding-bottom:15px;border-bottom:1px solid #eee;">
        <span>
          <el-icon><User /></el-icon> {{ data.detail.userName || '未知用户' }}
        </span>
        <span>
          <el-icon><Clock /></el-icon> {{ data.detail.time }}
        </span>
        <span>
          <el-tag size="small">{{ data.detail.categoryTitle || '未分类' }}</el-tag>
        </span>
      </div>

      <!-- 封面图 -->
      <el-image v-if="data.detail.img" :src="data.detail.img" fit="contain"
                style="width:100%;max-height:400px;border-radius:8px;margin-bottom:20px;" />

      <!-- 富文本内容 -->
      <div style="line-height:1.8;font-size:15px;color:#333;" v-html="data.detail.content"></div>

      <!-- 返回按钮 -->
      <div style="margin-top:30px;padding-top:20px;border-top:1px solid #eee;">
        <el-button @click="router.back()">
          <el-icon><Back /></el-icon> 返回列表
        </el-button>
      </div>
    </div>
  </div>
</template>

<script setup>
import {reactive, onMounted} from 'vue'
import {User, Clock, Back} from '@element-plus/icons-vue'
import request from '@/utils/request'
import router from '@/router'
import {useRoute} from 'vue-router'

const route = useRoute()

const data = reactive({
  detail: {},
})

onMounted(() => {
  const id = route.query.id
  if (id) {
    loadDetail(id)
  }
})

const loadDetail = (id) => {
  request.get('/introduction/selectById', {
    params: { id }
  }).then(res => {
    if (res.code == '200') {
      data.detail = res.data || {}
    }
  })
}
</script>
