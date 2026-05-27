<template>
  <div class="card" style="width:50%; margin:5px 0 50px; padding: 20px;">
    <div style="font-size:15px;">修改密码</div>
    <el-form  ref="formRef"   :model="data.mima" :rules="data.rules" label-width="80px" style="padding:20px 50px 0 10px;">

      <el-form-item label="原密码" prop="password">
        <el-input placeholder="请输入原密码" v-model="data.mima.password" autocomplete="off" show-password :prefix-icon="Lock" />
      </el-form-item>
      <el-form-item label="新密码" prop="newPassword">
        <el-input placeholder="请输入新密码"  autocomplete="off" v-model="data.mima.newPassword" show-password :prefix-icon="Lock" />
      </el-form-item>
      <el-form-item label="确认密码" prop="confirmPassword">
        <el-input placeholder="请确认密码"  autocomplete="off" v-model="data.mima.confirmPassword" show-password :prefix-icon="Lock" />
      </el-form-item>


    </el-form>
    <div style="text-align: center">
      <el-button type="primary" @click="updatePassword" style="padding:10px 40px">保存</el-button>
    </div>
  </div>
</template>

<script setup>
import {reactive, ref} from 'vue'
import request from '@/utils/request.js'
import {ElMessage} from 'element-plus'
import {Lock} from '@element-plus/icons-vue'
import router from '@/router/index.js'


const oldpassword=(rule,value,callback)=>{
  if(value!=data.user.password){
    callback("原密码错误")
  }else{
    callback()
  }
}

const newpassword=(rule,value,callback)=>{
  if(value===data.user.password){
    callback("新密码和原密码一样")
  }else if(value.length<3){
    callback("新密码长度不能小于3位")
  }else{
    callback()
  }
}

const updatepassword = (rule, value, callback) => {
  if(value!=data.mima.newPassword){
    callback("两次输入密码不一致")
  }else{
    callback()
  }
}

const data=reactive({
  user:JSON.parse(localStorage.getItem('code_user')),
  mima:{
    password:"",
    newPassword:"",
    confirmPassword:"",
  },

  rules:{
    password:[
        {required:true,message:"请输入原密码",trigger:"blur"},
        {validator:oldpassword,trigger:"blur"},
    ],
    newPassword:[
      {required:true,message:"请输入新密码",trigger:"blur"},
      {validator:newpassword,trigger:"blur"},
    ],
    confirmPassword:[
      {required:true,message:"请再次确认密码",trigger:"blur"},
        {validator:updatepassword,trigger:"blur"},
    ]
  }
})

const formRef = ref()
const updatePassword=()=>{
  let url
  if(data.user.role=="ADMIN"){
    url="/admin/updatePassword"
  }
  if(data.user.role=="USER") {
    url = "/user/updatePassword"
  }
  formRef.value.validate(valid => {
    if(valid){
      request.put(url,{
        account:data.user,
        newPassword:data.mima.newPassword,
      }).then(res => {
        if(res.code=="200")
        {
          ElMessage.success("修改成功")
          setTimeout(() =>{
            localStorage.setItem('code_user',JSON.stringify(res.data))
            router.push('/login')
          },500)

        }else{
          ElMessage.error(res.msg)
        }
      })
    }
  })

}
</script>

<style>

</style>