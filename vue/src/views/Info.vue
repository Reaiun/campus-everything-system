<template>
  <div class="card" style="width:50%; margin:5px 0 50px; padding: 20px;">
    <div style="font-size:15px;">个人中心</div>
    <el-form  ref="formRef"   :model="data.user" label-width="80px" style="padding:20px 50px 0 10px;">
      <el-form-item label="账号" prop="username">
        <el-input placeholder="请输入账号" v-model="data.user.username" autocomplete="off" />
      </el-form-item>
      <el-form-item label="名字" prop="name">
        <el-input placeholder="请输入名字" v-model="data.user.name" autocomplete="off" />
      </el-form-item>
      <el-form-item label="电话" prop="phone">
        <el-input placeholder="请输入电话" v-model="data.user.phone" autocomplete="off" />
      </el-form-item>
      <el-form-item label="邮箱" prop="email">
        <el-input placeholder="请输入邮箱" v-model="data.user.email" autocomplete="off" />
      </el-form-item>
      <el-form-item label="头像" prop="avatar">
        <el-upload
            action="http://localhost:9999/files/upload"
            :headers="{token:data.user.token}"
            :on-success="handleFileSuccess"
            list-type="picture"
        >
          <el-button type="primary">上传头像</el-button>
        </el-upload>
      </el-form-item>
    </el-form>
    <div style="text-align: center">
      <el-button type="primary" @click="update" style="padding:10px 40px">保存</el-button>
    </div>
  </div>
</template>

<script setup>
import {reactive} from 'vue'
import request from '@/utils/request.js'
import {ElMessage} from 'element-plus'

const data=reactive({
  user:JSON.parse(localStorage.getItem('code_user')),

})

const handleFileSuccess = (file) => {
  data.user.avatar=file.data
}

const emit = defineEmits(['updateUser'])

const update=()=>{
  let url
  if(data.user.role=="ADMIN"){
    url="/admin/update"
  }
  if(data.user.role=="USER"){
    url="/user/update"
  }
  request.put(url,data.user).then((res)=>{
  if(res.code==200){
      ElMessage.success("更新成功")
      localStorage.setItem('code_user',JSON.stringify(res.data))
      emit('updateUser')
  }
    else{
      ElMessage.error(res.msg)
    }
  })
}
</script>

<style>

</style>