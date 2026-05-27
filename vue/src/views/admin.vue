<template>
  <div style="width:100%;">
    <div class="card" style="margin:5px 5px 0 5px;width:100%;display:flex;">
      <el-input v-model="data.username" placeholder="请输入账号"
                style="width:260px;margin-right:10px;"
                :prefix-icon="Search"
      />
      <el-input v-model="data.name" placeholder="请输入名字"
                style="width:260px;margin-right:10px;"
                :prefix-icon="Search"
      />
      <el-button type="primary" @click="load">查询</el-button>
      <el-button @click="reset">重置</el-button>
    </div>
    <div class="card" style="margin:5px 5px 0 5px;width:100%;">
      <el-button type="primary" @click="handleAdd">新增</el-button>
      <el-button type="danger" @click="delBatch">批量删除</el-button>
      <el-button type="success" @click="exportData">批量导出</el-button>
      <el-upload action="http://localhost:9999/admin/import" :show-file-list="false" :on-success="handleImport"
                 style="display:inline-block ;margin-left: 5px;margin-right: 5px">
        <el-button type="info" >批量导入</el-button>
      </el-upload>

    </div>
    <div class="card" style="margin:5px 5px 0 5px;display: flex;">
      <el-table :data="data.tableData"
                :header-cell-style="{background:'#eaf4ff',color:'black'}"
                @selection-change="handlerSelectionChange"
                ref="tableRef"
      >
        <el-table-column type="selection" width="55" />


        <el-table-column  label="头像" width="55" >
          <template #default="scope">
            <el-image v-if="scope.row.avatar" :src="scope.row.avatar" :preview-src-list="[scope.row.avatar]" :preview-teleported="true"
                      style="width: 40px; height: 40px; border-radius: 50%;" />
          </template>
        </el-table-column>

        <el-table-column label="账号" prop="username" width="120px"/>
        <el-table-column label="名字" prop="name"/>
        <el-table-column label="电话" prop="phone"/>
        <el-table-column label="邮箱" prop="email"/>
        <el-table-column label="操作" >
          <template #default="scope">
            <el-button type="primary" circle icon="Edit" @click="handleEdit(scope.row)"/>
            <el-button type="danger" circle icon="Delete" @click="del(scope.row)"/>
          </template>
        </el-table-column>

      </el-table>
    </div>
    <div class="card" style="margin:5px 5px 0 5px;width:100%;">
      <el-pagination
          v-model:current-page="data.currentPage"
          v-model:page-size="data.pageSize"
          :total="data.total"
          :page-sizes="[3, 5, 10, 20]"
          layout="total, sizes, prev, pager, next, jumper"
          @size-change="load"
          @current-change="load"
      />
    </div>
    <el-dialog v-model="data.dialogFormVisible" title="新增用户" width="30%" >
      <el-form  ref="formRef" :rules="data.rules"  :model="data.form" label-width="80px" padding="20px 50px 0 10px">
        <el-form-item label="账号" prop="username">
          <el-input placeholder="请输入账号" v-model="data.form.username" autocomplete="off" />
        </el-form-item>
        <el-form-item label="名字" prop="name">
          <el-input placeholder="请输入名字" v-model="data.form.name" autocomplete="off" />
        </el-form-item>
        <el-form-item label="电话" prop="phone">
          <el-input placeholder="请输入电话" v-model="data.form.phone" autocomplete="off" />
        </el-form-item>
        <el-form-item label="邮箱" prop="email">
          <el-input placeholder="请输入邮箱" v-model="data.form.email" autocomplete="off" />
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
        <template #footer>
          <div class="dialog-footer">
            <el-button @click="data.dialogFormVisible = false">取消</el-button>
            <el-button type="primary" @click="save">保存</el-button>
          </div>
        </template>
    </el-dialog>

  </div>
</template>

<script setup>
import { reactive,ref } from 'vue'
import {Search} from '@element-plus/icons-vue'
import request from "@/utils/request.js";
import {ElMessage} from 'element-plus'
import {Edit,Delete} from '@element-plus/icons-vue'
import {ElMessageBox} from 'element-plus'



const data=reactive({
  user:JSON.parse(localStorage.getItem('code_user')),
  tableData:[],
  username:'',
  name:'',
  currentPage:1,
  pageSize:10,
  total:6,
  rules:{
    username:[{required:true,message: '请输入账号',trigger:'blur'}],
    name:[{required:true,message:'请输入名字',trigger:'blur'}],
    phone:[{required:true,message:'请输入电话',trigger:'blur'}],
    email:[{required:true,message:'请输入邮箱',trigger:'blur'}]
  },
  dialogFormVisible:false,
  form:{
    avatar:''
  },
  rows:[],
  ids:[],
})


const load=()=>{
  request.get('/admin/selectPage',{params:{
      currentPage:data.currentPage,
      pageSize:data.pageSize,
      username:data.username,
      name:data.name,
    }}).then((res)=>{
    if(res.code=="200"){
      data.tableData=res.data.list;
      data.total=res.data.total;
    }else{
      ElMessage.error(res.msg);
    }
  })
}
load()
const reset=()=>{
  data.username=''
  data.name=''
  load()
}

const handleAdd=()=>{
  data.form={}
  data.dialogFormVisible=true

}

const formRef=ref()
const add=()=>{
  formRef.value.validate((valid)=>{
    if(valid){
      request.post('/admin/add',data.form).then((res)=>{
        if(res.code=="200"){
          ElMessage.success("新增成功")
          load()
          data.dialogFormVisible=false
          data.form={}
        }else{
          ElMessage.error(res.msg)
          data.form.username=''
        }
      })
    }
  })
}

const handleEdit=(row)=>{
  data.dialogFormVisible=true
  data.form=JSON.parse(JSON.stringify(row))
}
const update=()=>{
  request.put('/admin/update',data.form).then((res)=>{
    if(res.code=="200"){
      ElMessage.success("更新成功")
      load()
      data.dialogFormVisible=false
      data.form={}
    }else{
      ElMessage.error(res.msg)
      data.form.username=''
    }
  })
}
const save=()=>{
  data.form.id?update():add()
}
const del=(row)=>{
  ElMessageBox.confirm('确定删除吗？', 'Warning',
      {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning',
      }).then(() => {
    request.delete(`admin/delete/${row.id}`).then((res)=>{
      if(res.code=="200"){
        ElMessage.success("删除成功")
        load()
      }else{
        ElMessage.error(res.msg)
      }
    })
  }).catch(() => {
    ElMessage({
      type: 'info',
      message: '删除取消',
    })
  })
}

const tableRef=ref()
const handlerSelectionChange=(rows)=>{
  data.rows=rows
  data.ids=data.rows.map(v=>v.id)
}
const delBatch=()=>{
  if(data.rows.length==0){
    ElMessage.error("请选择要删除的用户")
    return
  }
  ElMessageBox.confirm('确定删除吗？', 'Warning',
      {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning',
      }).then(() => {
    request.delete(`admin/deleteBatch`,{data:data.rows}).then((res)=>{
      if(res.code=="200"){
        ElMessage.success("删除成功")
        load()
      }else{
        ElMessage.error(res.msg)
      }
    })
  }).catch(() => {
    data.rows = [];
    tableRef.value.clearSelection();
    ElMessage.info('已取消删除');
  })
}

const exportData=()=>{
  let idsStr=data.ids.join(',')
  let url=`http://localhost:9999/admin/export?username=${data.username}` +
      `&name=${data.name}`+
      `&ids=${idsStr}` +
      `&token=${data.user.token}`
  window.open(url)
}

const handleImport=(res)=>{
  if(res.code=="200"){
    ElMessage("导入成功")
    load()
  }else{
    ElMessage.error(res.msg)
  }
}

const handleFileSuccess=(res)=>{
  data.form.avatar=res.data
}
</script>

<style>

</style>