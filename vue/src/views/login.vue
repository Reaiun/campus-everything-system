<template>
  <div class="bg" style="display:flex;align-items:center;justify-content:center;">
    <div  style="width:350px;background-color:#f2f3fa;
    border-radius:5px;box-shadow: 0 2px 10px rgba(0, 0, 0, 0.1);padding:20px">
      <div style="text-align:center;font-size:30px;font-weight:bold;margin-bottom:20px">欢 迎 登 陆</div>
      <el-form  ref="formRef" :model="data.form" :rules="data.rules"  status-icon >
        <el-form-item prop="username">
          <el-input placeholder="请输入账号" v-model="data.form.username" size="large" :prefix-icon="User"/>
        </el-form-item>
        <el-form-item prop="password">
          <el-input placeholder="请输入密码" v-model="data.form.password" size="large" :prefix-icon="Lock"
          show-password />
        </el-form-item>
        <el-form-item>
          <el-select v-model="data.form.role" placeholder="请选择角色" style="width: 100%">
            <el-option label="管理员" value="ADMIN"/>
            <el-option label="普通用户" value="USER"/>
          </el-select>
        </el-form-item>
        <el-form-item >
          <el-button type="primary" style="width: 100%" @click="login">登录</el-button>
        </el-form-item>
      </el-form>

      <div style="text-align: right">还没账号?请<a href="/register">注册</a></div>
    </div>


  </div>
</template>

<script setup>
import {reactive,ref} from 'vue'
import {User,Lock} from '@element-plus/icons-vue'
import {ElMessage} from 'element-plus'
import request from '@/utils/request'
import router from '@/router'

const formRef=ref();
const data=reactive({
  form:{
    username:'',
    password:'',
    role:"USER",
  },

  rules:{
    username:[{required:true,message:"请输入账号",trigger:"blur"},
      ],
    password:[
      {required:true,message:"请输入密码",trigger:"blur"},
      {min:3,message:"密码最少3位",trigger:"blur"},
    ]

  }
})



const login=()=>{
  formRef.value.validate((valid) => {
    if(valid){
      request.get('/login',{
        params:{
          username:data.form.username,
          password:data.form.password,
          role:data.form.role,
        }
      }).then((res)=>{
        if(res.code=="200"){
          ElMessage.success("登录成功！")
          localStorage.setItem("code_user",JSON.stringify(res.data))
          const role = (res.data.role || '').replace(/'/g, '')
          if(role === 'ADMIN'){
            router.push("/manager/home")
          }else{
            router.push("/student/home")
          }
        }else{
          ElMessage.error("账号或密码错误")
        }
      })
    }
  })
}
</script>

<style>
.bg{
  background-image:url("../assets/imgs/login.png");
  background-size:cover;
  height:100vh;
}
</style>