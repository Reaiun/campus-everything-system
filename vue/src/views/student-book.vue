<template>
  <div style="padding: 20px;">
    <!-- 顶部操作栏 -->
    <div class="card" style="padding:15px;margin-bottom:20px;display:flex;align-items:center;gap:10px;">
      <el-input v-model="data.name" placeholder="搜索图书名称"
                style="width:240px;" :prefix-icon="Search" clearable @clear="load" />
      <el-button type="primary" @click="load">查询</el-button>
      <el-button @click="reset">重置</el-button>
    </div>

    <!-- 图书卡片列表 -->
    <div v-if="data.tableData.length > 0" style="display:grid;grid-template-columns: repeat(auto-fill, minmax(280px, 1fr));gap:20px;">
      <div v-for="item in data.tableData" :key="item.id" class="card book-card">
        <el-image v-if="item.img" :src="item.img" fit="cover"
                  style="width:100%;height:200px;border-radius:6px 6px 0 0;" />
        <div v-else style="width:100%;height:200px;border-radius:6px 6px 0 0;background:linear-gradient(135deg, #e67e22, #f0a030);display:flex;align-items:center;justify-content:center;">
          <el-icon size="48" color="#fff"><Notebook /></el-icon>
        </div>
        <div style="padding:15px;">
          <h4 style="margin:0 0 8px 0;">{{ item.name }}</h4>
          <div style="color:#666;font-size:13px;margin-bottom:6px;">
            <el-icon><EditPen /></el-icon> {{ item.author }}
          </div>
          <div style="display:flex;justify-content:space-between;align-items:center;">
            <span style="color:#e74c3c;font-size:18px;font-weight:bold;">{{ item.price }}</span>
            <span style="color:#999;font-size:12px;">剩余 {{ item.num }} 本</span>
          </div>
          <div style="margin-top:10px;">
            <el-button type="primary" :disabled="item.num <= 0" @click="borrow(item)" style="width:100%;">
              {{ item.num > 0 ? '立即借阅' : '已借完' }}
            </el-button>
          </div>
        </div>
      </div>
    </div>
    <el-empty v-else description="暂无图书" :image-size="120"/>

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

    <!-- 借阅弹窗 -->
    <el-dialog v-model="data.borrowVisible" title="申请借阅" width="400px">
      <el-form :model="data.borrowForm">
        <el-form-item label="图书名称">
          <el-input :model-value="data.borrowForm.bookName" disabled />
        </el-form-item>
        <el-form-item label="借阅天数">
          <el-input-number v-model="data.borrowForm.days" :min="1" :max="90" />
        </el-form-item>
        <el-form-item label="借阅备注">
          <el-input v-model="data.borrowForm.reason" type="textarea" placeholder="选填" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="data.borrowVisible = false">取消</el-button>
        <el-button type="primary" @click="submitBorrow">确认借阅</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import {reactive, onMounted} from 'vue'
import {Search, Notebook, EditPen} from '@element-plus/icons-vue'
import {ElMessage} from 'element-plus'
import request from '@/utils/request'

const data = reactive({
  name: '',
  tableData: [],
  currentPage: 1,
  pageSize: 12,
  total: 0,
  borrowVisible: false,
  borrowForm: {},
})

onMounted(() => {
  load()
})

const load = () => {
  request.get('/book/selectPage', {
    params: {
      currentPage: data.currentPage,
      pageSize: data.pageSize,
      name: data.name,
    }
  }).then(res => {
    if (res.code == '200') {
      data.tableData = res.data?.list || []
      data.total = res.data?.total || 0
    }
  })
}

const reset = () => {
  data.name = ''
  data.currentPage = 1
  load()
}

const borrow = (row) => {
  data.borrowForm = {
    bookId: row.id,
    bookName: row.name,
    bookAuthor: row.author,
    bookImg: row.img,
    days: 7,
    reason: '',
  }
  data.borrowVisible = true
}

const submitBorrow = () => {
  request.post('/record/add', {
    bookId: data.borrowForm.bookId,
    bookName: data.borrowForm.bookName,
    bookAuthor: data.borrowForm.bookAuthor,
    bookImg: data.borrowForm.bookImg,
    reason: data.borrowForm.reason,
  }).then(res => {
    if (res.code == '200') {
      ElMessage.success('借阅申请已提交，请等待管理员审核')
      data.borrowVisible = false
      load()
    } else {
      ElMessage.error(res.msg)
    }
  })
}
</script>

<style scoped>
.book-card {
  padding: 0;
  overflow: hidden;
  transition: transform 0.2s, box-shadow 0.2s;
}
.book-card:hover {
  transform: translateY(-4px);
  box-shadow: 0 6px 20px rgba(0,0,0,0.1);
}
</style>
