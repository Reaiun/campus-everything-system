<template>
  <div style="padding: 20px;">
    <!-- 欢迎横幅 -->
    <div style="background: linear-gradient(135deg, #e67e22, #f0a030);border-radius: 8px;padding: 30px;color: #fff;margin-bottom: 20px;">
      <h2 style="margin:0 0 8px 0;">你好，{{ data.user?.name || data.user?.username }}同学！</h2>
      <p style="margin:0;opacity: 0.85;">欢迎使用校园百事通系统，今天也是元气满满的一天~</p>
    </div>

    <div style="display:flex;gap:20px;">
      <!-- 左侧：系统公告 -->
      <div style="flex:1;min-width:0;">
        <div class="card" style="padding:20px;">
          <h3 style="margin:0 0 15px 0;color:#e67e22;border-left:4px solid #ff9800;padding-left:10px;">系统公告</h3>
          <el-timeline v-if="data.noticeData.length > 0">
            <el-timeline-item v-for="item in data.noticeData" :key="item.id"
                              :timestamp="item.time" placement="top"
                              color="#ff9800"
            >
              <el-card shadow="hover">
                <h4 style="margin:0 0 6px 0;">{{ item.title }}</h4>
                <p style="margin:0;color:#666;font-size:14px;">{{ item.content }}</p>
              </el-card>
            </el-timeline-item>
          </el-timeline>
          <el-empty v-else description="暂无公告" :image-size="80"/>
        </div>
      </div>

      <!-- 右侧：最新资讯 -->
      <div style="width:380px;flex-shrink:0;">
        <div class="card" style="padding:20px;">
          <h3 style="margin:0 0 15px 0;color:#e67e22;border-left:4px solid #ff9800;padding-left:10px;">最新资讯</h3>
          <div v-if="data.newsData.length > 0">
            <div v-for="item in data.newsData" :key="item.id"
                 style="display:flex;align-items:center;padding:10px 0;border-bottom:1px solid #eee;cursor:pointer;"
                 @click="router.push('/student/introduction-detail?id=' + item.id)">
              <el-image v-if="item.img" :src="item.img"
                        style="width:60px;height:60px;border-radius:6px;flex-shrink:0;"
                        fit="cover" />
              <div v-else style="width:60px;height:60px;border-radius:6px;flex-shrink:0;background:#f0f2f5;display:flex;align-items:center;justify-content:center;">
                <el-icon size="28" color="#ccc"><Reading /></el-icon>
              </div>
              <div style="margin-left:12px;overflow:hidden;">
                <div style="font-weight:500;overflow:hidden;text-overflow:ellipsis;white-space:nowrap;">{{ item.title }}</div>
                <div style="color:#999;font-size:12px;margin-top:4px;">{{ item.time }}</div>
              </div>
            </div>
          </div>
          <el-empty v-else description="暂无资讯" :image-size="80"/>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import {reactive, onMounted} from 'vue'
import {Reading} from '@element-plus/icons-vue'
import request from '@/utils/request'
import router from '@/router'

const data = reactive({
  user: JSON.parse(localStorage.getItem('code_user')),
  noticeData: [],
  newsData: [],
})

onMounted(() => {
  loadNotice()
  loadNews()
})

const loadNotice = () => {
  request.get('/notice/selectAll').then(res => {
    if (res.code == '200') {
      data.noticeData = res.data || []
    }
  })
}

const loadNews = () => {
  request.get('/introduction/selectAll').then(res => {
    if (res.code == '200') {
      data.newsData = (res.data || []).slice(0, 5)
    }
  })
}
</script>
