<template>
  <div>
    <!-- 顶部导航栏 -->
    <div style="height: 60px;width:100%;display:flex;background-color: #e67e22;">
      <div style="width:240px;display:flex;align-items: center;">
        <img style="width:40px;height: 40px;border-radius: 50%;margin-left: 20px;" src="@/assets/imgs/头像.png" alt="">
        <span style="color:#ddd;font-size:22px;margin-left: 5px;font-weight: bold;">校园百事通</span>
      </div>
      <div style="flex:1;display:flex;align-items: center;">
        <el-menu mode="horizontal" router :default-active="route.path" style="background-color: #e67e22;border:none;">
          <el-menu-item index="/student/home" style="color:#ddd;">
            <el-icon><HomeFilled /></el-icon>
            <span>首页</span>
          </el-menu-item>
          <el-menu-item index="/student/introduction" style="color:#ddd;">
            <el-icon><Reading /></el-icon>
            <span>校园资讯</span>
          </el-menu-item>
          <el-menu-item index="/student/book" style="color:#ddd;">
            <el-icon><Notebook /></el-icon>
            <span>图书借阅</span>
          </el-menu-item>
          <el-menu-item index="/student/apply" style="color:#ddd;">
            <el-icon><DocumentChecked /></el-icon>
            <span>请假申请</span>
          </el-menu-item>
        </el-menu>
      </div>
      <div style="width: 240px;display: flex;align-items: center;justify-content: flex-end;padding-right: 20px;">
        <el-dropdown>
          <div style="display: flex;align-items: center;cursor: pointer;">
            <img v-if="data.user?.avatar" style="width: 35px;height: 35px;border-radius: 50%" :src="data.user?.avatar" alt="">
            <img v-else style="width: 35px;height: 35px;border-radius: 50%" src="https://cube.elemecdn.com/3/7c/3ea6beec64369c2642b92c6726f1epng.png" alt="">
            <span style="color:#ddd;font-size:16px;margin-left: 8px;">{{data.user?.name || data.user?.username}}</span>
            <el-icon style="color:#ddd;margin-left:4px;"><ArrowDown /></el-icon>
          </div>
          <template #dropdown>
            <el-dropdown-menu>
              <el-dropdown-item @click="router.push('/student/center')">个人中心</el-dropdown-item>
              <el-dropdown-item @click="router.push('/student/updatePassword')">修改密码</el-dropdown-item>
              <el-dropdown-item @click="logout">退出登录</el-dropdown-item>
            </el-dropdown-menu>
          </template>
        </el-dropdown>
      </div>
    </div>

    <!-- 内容区域 -->
    <div style="min-height: calc(100vh - 60px);background-color:#fff5eb;">
      <router-view @updateUser="updateUser" />
    </div>

    <!-- 底部 -->
    <div style="height: 50px;background-color: #e67e22;display:flex;align-items: center;justify-content: center;color: #999;font-size: 13px;">
      校园百事通系统 © 2026
    </div>
  </div>
</template>

<script setup>
import {reactive} from 'vue'
import {ElMessage} from 'element-plus'
import router from '@/router'
import {HomeFilled, Reading, Notebook, ArrowDown, DocumentChecked} from '@element-plus/icons-vue'
import {useRoute} from 'vue-router'

const route = useRoute()

const updateUser = () => {
  data.user = JSON.parse(localStorage.getItem("code_user"))
}

const data = reactive({
  user: JSON.parse(localStorage.getItem('code_user')),
})

const logout = () => {
  localStorage.removeItem('code_user')
  ElMessage.error("退出登录")
  router.push('/login')
}
</script>

<style>
.el-menu--horizontal>.el-menu-item {
  height: 60px;
  line-height: 60px;
}
.el-menu--horizontal>.el-menu-item.is-active {
  background-color: #ff9800 !important;
  color: #fff !important;
  border-bottom: none !important;
}
.el-menu--horizontal>.el-menu-item:not(.is-active):hover {
  background-color: #ffb74d !important;
  color: #333 !important;
}
</style>
