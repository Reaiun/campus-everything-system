<template>
  <div style="padding: 20px;max-width: 1000px;margin: 0 auto;">
    <h2 style="margin:0 0 20px 0;color:#e67e22;border-left:4px solid #ff9800;padding-left:10px;">个人中心</h2>

    <el-tabs v-model="data.activeTab" type="border-card">
      <!-- 请假记录 -->
      <el-tab-pane label="请假记录" name="apply">
        <el-table :data="data.applyList" :header-cell-style="{background:'#fff5eb',color:'#333'}">
          <el-table-column label="请假类型" prop="title" />
          <el-table-column label="请假事由" prop="content" />
          <el-table-column label="申请时间" prop="time" />
          <el-table-column label="审核状态" prop="status">
            <template #default="scope">
              <el-tag v-if="scope.row.status === '审核通过'" type="success">审核通过</el-tag>
              <el-tag v-else-if="scope.row.status === '审核拒绝'" type="danger">审核拒绝</el-tag>
              <el-tag v-else type="warning">待审核</el-tag>
            </template>
          </el-table-column>
          <el-table-column label="审核意见" prop="reason">
            <template #default="scope">
              <span v-if="scope.row.reason">{{ scope.row.reason }}</span>
              <span v-else style="color:#ccc;">-</span>
            </template>
          </el-table-column>
        </el-table>
      </el-tab-pane>

      <!-- 借阅记录 -->
      <el-tab-pane label="借阅记录" name="record">
        <el-table :data="data.recordList" :header-cell-style="{background:'#fff5eb',color:'#333'}">
          <el-table-column label="图书封面" width="80px">
            <template #default="scope">
              <el-image v-if="scope.row.bookImg" :src="scope.row.bookImg"
                        style="width:40px;height:40px;border-radius:4px;" fit="cover" />
            </template>
          </el-table-column>
          <el-table-column label="图书名称" prop="bookName" />
          <el-table-column label="作者" prop="bookAuthor" />
          <el-table-column label="借阅时间" prop="time" />
          <el-table-column label="审核状态" prop="status">
            <template #default="scope">
              <el-tag v-if="scope.row.status === '审核通过'" type="success">审核通过</el-tag>
              <el-tag v-else-if="scope.row.status === '审核拒绝'" type="danger">审核拒绝</el-tag>
              <el-tag v-else type="warning">待审核</el-tag>
            </template>
          </el-table-column>
          <el-table-column label="审核意见" prop="reason">
            <template #default="scope">
              <span v-if="scope.row.reason">{{ scope.row.reason }}</span>
              <span v-else style="color:#ccc;">-</span>
            </template>
          </el-table-column>
        </el-table>
      </el-tab-pane>

      <!-- 个人资料 -->
      <el-tab-pane label="个人资料" name="info">
        <el-form :model="data.infoForm" label-width="80px" style="max-width:400px;">
          <el-form-item label="头像">
            <el-upload action="http://localhost:9999/files/upload"
                       :show-file-list="false" :on-success="handleAvatarSuccess">
              <el-avatar v-if="data.infoForm.avatar" :src="data.infoForm.avatar" :size="60" />
              <el-avatar v-else :size="60" :icon="UserFilled" />
            </el-upload>
          </el-form-item>
          <el-form-item label="用户名">
            <el-input v-model="data.infoForm.username" disabled />
          </el-form-item>
          <el-form-item label="昵称">
            <el-input v-model="data.infoForm.name" />
          </el-form-item>
          <el-form-item label="邮箱">
            <el-input v-model="data.infoForm.email" />
          </el-form-item>
          <el-form-item label="手机号">
            <el-input v-model="data.infoForm.phone" />
          </el-form-item>
          <el-form-item>
            <el-button type="primary" @click="saveInfo">保存修改</el-button>
          </el-form-item>
        </el-form>
      </el-tab-pane>
    </el-tabs>
  </div>
</template>

<script setup>
import {reactive, onMounted} from 'vue'
import {ElMessage} from 'element-plus'
import {UserFilled} from '@element-plus/icons-vue'
import request from '@/utils/request'

const data = reactive({
  activeTab: 'apply',
  applyList: [],
  recordList: [],
  infoForm: { ...JSON.parse(localStorage.getItem('code_user')) },
})

onMounted(() => {
  loadApply()
  loadRecord()
})

const loadApply = () => {
  request.get('/apply/selectAll').then(res => {
    if (res.code == '200') {
      data.applyList = res.data?.filter(x => x.userId == data.infoForm.id) || []
    }
  })
}
const loadRecord = () => {
  request.get('/record/selectAll').then(res => {
    if (res.code == '200') {
      data.recordList = res.data?.filter(x => x.userId == data.infoForm.id) || []
    }
  })
}

const handleAvatarSuccess = (res) => {
  if (res.code == '200') data.infoForm.avatar = res.data
}
const saveInfo = () => {
  request.put('/user/update', data.infoForm).then(res => {
    if (res.code == '200') {
      ElMessage.success('资料已更新')
      const user = { ...JSON.parse(localStorage.getItem('code_user')), ...data.infoForm }
      localStorage.setItem('code_user', JSON.stringify(user))
    } else {
      ElMessage.error(res.msg)
    }
  })
}
</script>
