<template>


<!--    头部区域-->
    <div style="height: 60px;width:100%;display:flex;">
      <div style="width:240px;background-color: #3a456b;display:flex;align-items: center;">
        <img style="width:40px;height: 40px;border-radius: 50%;margin-left: 20px;" src="@/assets/imgs/头像.png" alt="">
        <span style="color:#ddd;font-size:24px;margin-left: 5px;font-weight: bold;">校园百事通系统</span>
      </div>
      <div style="flex:1;border-bottom:1px solid #ddd;"></div>
      <div style="width: 240px;display: flex;align-items: center;border-bottom:1px solid #ddd">
        <el-dropdown>
          <div style="display: flex;align-items: center;margin-left: 100px;">
            <img v-if="data.user?.avatar" style="width: 45px;height: 45px;border-radius: 50%" :src="data.user?.avatar" alt="">
            <img v-else style="width: 45px;height: 45px;border-radius: 50%" src="https://cube.elemecdn.com/3/7c/3ea6beec64369c2642b92c6726f1epng.png" alt="">
            <span style="color:#090909;font-size:20px;margin-left: 5px;">{{data.user?.name}}</span>
          </div>
          <template #dropdown>
            <el-dropdown-menu>
              <el-dropdown-item @click="router.push('/manager/info')">个人信息</el-dropdown-item>
              <el-dropdown-item @click="router.push('/manager/updatePassword')">修改密码</el-dropdown-item>
              <el-dropdown-item @click="logout">退出登录</el-dropdown-item>
            </el-dropdown-menu>
          </template>
        </el-dropdown>


      </div>
    </div>

    <div style="display:flex;">
      <!--菜单区域-->
      <div style="width:240px;background-color: #3a456b;min-height: calc(100vh - 60px);">
        <el-menu router :default-openeds="['1','2']">
          <el-menu-item index="/manager/home">
            <div>
              <el-icon><Location /></el-icon>
              <span>首页</span>
            </div>

          </el-menu-item>
          <el-sub-menu index="1">
            <template #title>
              <div >
                <el-icon><Platform /></el-icon>
                <span>信息管理</span>
              </div>

            </template>
            <el-menu-item index="/manager/notice" v-if="data.user?.role=='ADMIN'">系统公告</el-menu-item>
            <el-menu-item index="/manager/notice" v-else-if="data.user?.role=='USER'">信息公告</el-menu-item>
            <el-menu-item index="/manager/category">资讯分类</el-menu-item>
            <el-menu-item index="/manager/introduction">校园资讯</el-menu-item>
            <el-menu-item index="/manager/apply">请假申请</el-menu-item>
            <el-menu-item index="/manager/book">图书信息</el-menu-item>
            <el-menu-item index="/manager/record">借阅记录</el-menu-item>
          </el-sub-menu>
          <el-sub-menu index="2" v-if="data.user?.role=='ADMIN'">
            <template #title>
              <div >
                <el-icon><User /></el-icon>
                <span>用户管理</span>
              </div>

            </template>
            <el-menu-item index="/manager/admin">管理员数据</el-menu-item>
            <el-menu-item index="/manager/user">普通用户数据</el-menu-item>
          </el-sub-menu>
        </el-menu>
      </div>
      <!--    数据渲染区域-->
      <div style="display:flex;flex:1;background-color:#f2f4ff; ">
        <router-view @updateUser="updateUser" />
      </div>
    </div>

  
</template>

<script setup>
import {reactive} from 'vue'
import {ElMessage} from 'element-plus'
import router from '@/router'
import {User,Location,Platform} from '@element-plus/icons-vue'


const updateUser = () => {
  data.user = JSON.parse(localStorage.getItem("code_user") )
}

const data=reactive({
  user:JSON.parse(localStorage.getItem('code_user')),
})

const logout=()=>{
  localStorage.removeItem('code_user')
  ElMessage.error("退出登录")
  router.push('/login')
}
</script>

<style>
.el-tooltip__trigger{
  outline: none;
}
.el-menu{
  border:none;
}
.el-menu-item{
  background-color: #3a456b;
  color: #fff;
}
.el-sub-menu__title{
  color: #ddd;
  background-color: #3a456b;
}

.el-sub-menu__title:hover{
  background-color: #3a456b;
}
.el-menu-item.is-active{
  background-color: #537bee;
  color: #fff;
}

.el-menu-item:not(.is-active):hover {
  background-color: #7a9fff;
  color:#333;
}


.el-menu--inline .el-menu-item{
  padding-left: 48px !important;
}
</style>