<template>
  <div style="width:100%;">
    <div class="card" style="margin:5px 5px 0 5px;width:100%;display:flex;">
      <el-input v-model="data.title" placeholder="请输入标题查询"
                style="width:260px;margin-right:10px;"
                :prefix-icon="Search"
                clearable
                @clear="load"
      />

      <el-button type="primary" @click="load">查询</el-button>
      <el-button @click="reset">重置</el-button>
    </div>
    <div class="card" style="margin:5px 5px 0 5px;width:100%;" v-if="data.user?.role=='ADMIN'">
      <el-button type="primary" @click="handleAdd" >新增</el-button>
  </div>

    <div class="card" style="margin:5px 5px 0 5px;display: flex;">
      <el-table :data="data.tableData"
                :header-cell-style="{background:'#eaf4ff',color:'black'}"
                @selection-change="handlerSelectionChange"
                ref="tableRef"
      >
        <el-table-column label="公告标题" prop="title"/>
        <el-table-column label="公告内容" prop="content"/>
        <el-table-column label="发布时间" prop="time"/>
        <el-table-column label="操作" v-if="data.user?.role=='ADMIN'">
          <template #default="scope">
            <el-button type="primary" circle icon="Edit" @click="handleEdit(scope.row)"/>
            <el-button type="danger" circle icon="Delete" @click="del(scope.row.id)"/>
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


    <el-dialog v-model="data.dialogFormVisible" title="新增公告" width="30%" >
      <el-form  ref="formRef" :rules="data.rules"  :model="data.form" label-width="80px" padding="20px 50px 0 10px">
        <el-form-item label="公告标题" prop="title">
          <el-input placeholder="请输入标题" v-model="data.form.title" autocomplete="off" />
        </el-form-item>
        <el-form-item label="公告内容" prop="content">
          <el-input type="textarea" :rows="3" placeholder="请输入内容" v-model="data.form.content" autocomplete="off" />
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
import {reactive,ref} from 'vue'
import {Search} from "@element-plus/icons-vue";
import request from '@/utils/request'
import {ElMessage,ElMessageBox} from 'element-plus'



const data=reactive({
  user:JSON.parse(localStorage.getItem("code_user")),
  title:null,
  tableData:[],
  currentPage:1,
  pageSize:5,
  total:0,
  form:{},
  dialogFormVisible:false,
  rules:{
    title:[{required:true,message:'请填写公告标题',trigger:'blur'}],
    content:[{required:true,message:'请填写公告内容',trigger:'blur'}]

  },

})

const load=()=>{
  request.get('/notice/selectPage',{
    params:{
      currentPage:data.currentPage,
      pageSize:data.pageSize,
      title:data.title,
    }
  }).then(res=>{
    if(res.code=="200"){
      data.tableData=res.data?.list
      data.total=res.data?.total
    }else{
      ElMessage.error(res.msg)
    }
  })
}
load()

const handleAdd=()=>{
  data.form={}
  data.dialogFormVisible=true
}

const formRef=ref()
const add=()=>{
  request.post('/notice/add',data.form).then(res=>{
    if(res.code=="200"){
      ElMessage.success("新增成功")
      load()
      data.dialogFormVisible=false
    }else{
      ElMessage.error(res.msg)
    }
  })
}

const handleEdit=(row)=>{
  data.form=JSON.parse(JSON.stringify(row))
  data.dialogFormVisible=true
}

const update=()=>{
  request.put('/notice/update',data.form).then(res=>{
    if(res.code=="200"){
      ElMessage.success("更新成功")
      data.dialogFormVisible=false
      load()
    }else{
      ElMessage.error(res.msg)
    }
  })
}
const save=()=>{
  formRef.value.validate((valid)=>{
    if(valid){
      data.form.id?update():add()
    }
  })
}

const reset=()=>{
  data.title=null
  load()
}

const del=(id)=>{
  ElMessageBox.confirm('删除后无法恢复，您确认删除吗？','删除确认',{type:"warning"}).then(res=>{
    request.delete('/notice/delete/'+id).then(res=>{
      if(res.code=="200"){
        ElMessage.success("删除成功")
        load()
      }else{
        ElMessage.error(res.msg)
      }
    })
  })

}

</script>

<style>

</style>