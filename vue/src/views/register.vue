<template>
  <div class="bg" style="display:flex;align-items:center;justify-content:center;">
    <div  style="width:350px;background-color:#f2f3fa;
    border-radius:5px;box-shadow: 0 2px 10px rgba(0, 0, 0, 0.1);padding:20px">
      <div style="text-align:center;font-size:30px;font-weight:bold;margin-bottom:20px">注 册</div>
      <el-form  :model="data.form" :rules="data.rules" ref="formRef"   >
        <el-form-item prop="username">
          <el-input placeholder="请输入账号" v-model="data.form.username" size="large" :prefix-icon="User"/>
        </el-form-item>
        <el-form-item prop="name">
          <el-input placeholder="请输入名字" v-model="data.form.name" size="large" :prefix-icon="User"/>
        </el-form-item>
        <el-form-item prop="password">
          <el-input placeholder="请输入密码" v-model="data.form.password" size="large" :prefix-icon="Lock"
                    show-password="true" />
        </el-form-item>
        <el-form-item prop="Checkpass">
          <el-input placeholder="请再次确认密码" v-model="data.form.Checkpass" size="large" :prefix-icon="Lock"
                    show-password="true" />
        </el-form-item>
        <el-form-item prop="phone">
          <el-input placeholder="请输入电话" v-model="data.form.phone" size="large" :prefix-icon="Iphone"/>
        </el-form-item>
        <el-form-item prop="email">
          <el-input placeholder="请输入邮箱" v-model="data.form.email" size="large" :prefix-icon="ChatLineRound"/>
        </el-form-item>
        <el-form-item >
          <el-button type="primary" style="width: 100%;background-color: #248343" @click="register">注册</el-button>
        </el-form-item>

        <div style="text-align: right">已经有账号了?前往<a href="/login">登录</a></div>

      </el-form>
    </div>


  </div>
</template>

<script setup>
import {reactive,ref} from 'vue'
import {User,Lock,Iphone,ChatLineRound} from '@element-plus/icons-vue'
import request from '@/utils/request'
import {ElMessage} from 'element-plus'
import router from '@/router'


const Checkpass=(rule,value,callback)=>{
  if(value!=data.form.password){
    callback("两次输入密码不一致")
  }else{
    callback()
  }
}

const data=reactive({
  form:{},
  rules:{
    username:[{required:true,message:"请输入账号",trigger:"blur"}],
    name:[{requied:true,message:"请输入名字",trigger:"blur"}],
    password:[{required:true,message:"请输入密码",trigger:"blur"},
      {min:3,message: "密码最少3位",trigger:"blur"}],
    checkpass:[
      {requied:true,message:"请再次输入密码",trigger:"blur"},
      {validator:Checkpass,trigger:"blur"},
    ],

  }
})


const formRef=ref();
const register=()=>{
  formRef.value.validate(valid=>{
    if(valid){
      request.post('/register',data.form).then((res)=>{
        if(res.code=="200")
        {
          ElMessage.success("注册成功");
          router.push({ path:"/login"});
        }else{
          ElMessage.error(res.msg)
        }
      })
    }
  })
}
</script>

<style>
.bg{
  background-image:url("../assets/imgs/register.png");
  background-size:cover;
  height:100vh;
}
</style>