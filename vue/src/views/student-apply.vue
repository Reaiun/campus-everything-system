<template>
  <div style="padding:20px;max-width:600px;margin:0 auto;">
    <div class="card" style="padding:30px;">
      <h2 style="margin:0 0 5px 0;color:#e67e22;">请假申请</h2>
      <p style="color:#999;font-size:13px;margin:0 0 20px 0;">提交请假申请后，请等待管理员审核</p>

      <el-form :model="data.form" label-width="80px">
        <el-form-item label="请假类型" required>
          <el-select v-model="data.form.title" placeholder="请选择请假类型" style="width:100%">
            <el-option label="事假" value="事假" />
            <el-option label="病假" value="病假" />
            <el-option label="公假" value="公假" />
          </el-select>
        </el-form-item>
        <el-form-item label="请假事由" required>
          <el-input v-model="data.form.content" type="textarea" :rows="5"
                    placeholder="请详细描述请假原因，包括请假天数等信息" />
        </el-form-item>
        <el-form-item>
          <el-button type="primary" size="large" style="width:100%;" @click="submit">提交申请</el-button>
        </el-form-item>
      </el-form>

      <div style="text-align:center;margin-top:15px;">
        <el-button text type="primary" @click="router.push('/student/center')">
          查看申请记录 →
        </el-button>
      </div>
    </div>
  </div>
</template>

<script setup>
import {reactive} from 'vue'
import {ElMessage} from 'element-plus'
import request from '@/utils/request'
import router from '@/router'

const data = reactive({
  form: {
    title: '事假',
    content: '',
  }
})

const submit = () => {
  if (!data.form.content.trim()) {
    ElMessage.warning('请填写请假事由')
    return
  }
  request.post('/apply/add', data.form).then(res => {
    if (res.code == '200') {
      ElMessage.success('请假申请已提交，请等待管理员审核')
      data.form.content = ''
      data.form.title = '事假'
    } else {
      ElMessage.error(res.msg)
    }
  })
}
</script>
