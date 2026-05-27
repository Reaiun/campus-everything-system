import { createRouter, createWebHistory } from 'vue-router'

const router = createRouter({
  history: createWebHistory(import.meta.env.BASE_URL),
  routes: [
      {path:'/login',component:()=>import('@/views/login.vue')},
      {path:'/register',component:()=>import('@/views/register.vue')},
      {path:'/manager',component:()=>import('@/views/manager.vue'),
      children:[
          {path:'admin',component:()=>import('@/views/admin.vue')},
          {path:'user',component:()=>import('@/views/user.vue')},
          {path:'info',component:()=>import('@/views/Info.vue')},
          {path:'notice',component:()=>import('@/views/notice.vue')},
          {path:'introduction',component:()=>import('@/views/introduction.vue')},
          {path:'category',component:()=>import('@/views/category.vue')},
          {path:'updatePassword',component:()=>import('@/views/updatePassword.vue')},
          {path:'home',component:()=>import('@/views/home.vue')},
          {path:'apply',component:()=>import('@/views/Apply.vue')},
          {path:'book',component:()=>import('@/views/Book.vue')},
          {path:'record',component:()=>import('@/views/Record.vue')},
      ]
      },
      {path:'/student',component:()=>import('@/views/student.vue'),
      children:[
          {path:'home',component:()=>import('@/views/student-home.vue')},
          {path:'introduction',component:()=>import('@/views/student-introduction.vue')},
          {path:'introduction-detail',component:()=>import('@/views/student-introduction-detail.vue')},
          {path:'book',component:()=>import('@/views/student-book.vue')},
          {path:'apply',component:()=>import('@/views/student-apply.vue')},
          {path:'center',component:()=>import('@/views/student-center.vue')},
          {path:'updatePassword',component:()=>import('@/views/updatePassword.vue')},
      ]
      },
      {path:'/',redirect:'/login'},
      {path:'/404',component:()=>import('@/views/404.vue')},
      {path:'/:pathMatch(.*)',redirect:'/404'},
  ],
})

export default router
