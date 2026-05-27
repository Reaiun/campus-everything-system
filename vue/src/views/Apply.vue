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

    <div class="card" style="margin:5px 5px 0 5px;width:100%;" v-if="data.user?.role=='USER'">
      <el-button type="primary" @click="handleAdd" >提交请假申请</el-button>
    </div>

    <div class="card" style="margin:5px 5px 0 5px;display: flex;">
      <el-table :data="data.tableData"
                :header-cell-style="{background:'#eaf4ff',color:'black'}"
                @selection-change="handlerSelectionChange"
                ref="tableRef"
      >
        <el-table-column label="请假标题" prop="title"/>
        <el-table-column label="请假说明" prop="content"/>
        <el-table-column prop="userName" label="请假人" />
        <el-table-column label="请假时间" prop="time"/>
        <el-table-column label="审核状态" prop="status">
          <template v-slot="scope">
            <el-tag type="warning" v-if="scope.row.status=='待审核'" >{{scope.row.status}}</el-tag>
            <el-tag type="danger" v-if="scope.row.status=='审核拒绝'" >{{scope.row.status}}</el-tag>
            <el-tag type="success" v-if="scope.row.status=='审核通过'" >{{scope.row.status}}</el-tag>
          </template>
        </el-table-column>


        <el-table-column label="操作"  >
          <template #default="scope" v-if="data.user.role=='USER'">
            <el-button :disabled="scope.row.status!='待审核'" type="primary" circle icon="Edit" @click="handleEdit(scope.row)"/>
            <el-button :disabled="scope.row.status!='待审核'" type="danger" circle icon="Delete" @click="del(scope.row.id)"/>
          </template>

         <template #default="scope" v-if="data.user.role=='ADMIN'">
           <el-button :disabled="scope.row.status!='待审核'" type="primary"  @click="handleEdit(scope.row)">审核</el-button>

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
    <el-dialog v-model="data.dialogFormVisible" title="请假信息" width="30%" >
      <el-form  ref="formRef" :rules="data.rules"  :model="data.form" label-width="80px" padding="20px 50px 0 10px">
        <el-form-item label="请假标题" prop="title" v-if="data.user.role=='USER'">
          <el-input placeholder="请输入请假标题" v-model="data.form.title" autocomplete="off"  />
        </el-form-item>
        <el-form-item label="请假说明" prop="content" v-if="data.user.role=='USER'">
          <el-input placeholder="请输入请假说明" v-model="data.form.content" autocomplete="off"  />
        </el-form-item>
        <el-form-item label="请假说明" prop="content" v-if="data.user.role=='ADMIN'">
          <el-radio-group v-model="data.form.status"  fill="#409eff">
            <el-radio-button label="待审核" value="待审核" />
            <el-radio-button label="审核通过" value="审核通过" />
            <el-radio-button label="审核拒绝" value="审核拒绝" />
          </el-radio-group>
        </el-form-item>
        <el-form-item label="审核说明" prop="reason" v-if="data.user.role=='ADMIN'&&data.form.status=='审核拒绝'">
          <el-input placeholder="请输入拒绝说明" v-model="data.form.reason" autocomplete="off"  />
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
import {Search} from "@element-plus/icons-vue";
import {reactive,ref} from "vue";
import {ElMessage, ElMessageBox} from 'element-plus';
import request from '@/utils/request'

const data = reactive({
  user:JSON.parse(localStorage.getItem("code_user")),
  currentPage:1,
  pageSize:5,
  total:0,
  title:null,
  rules: {
    title: [
      {required: true, message: '请输入请假标题', trigger: 'blur'}
    ],
    content: [
      {required: true, message: '请输入请假说明', trigger: 'blur'}
    ],
  },
})

const load=()=>{
  request.get('/apply/selectPage',{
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
const reset=()=>{
  data.title=null
  load()
}

const handleAdd=()=>{
  data.form={}
  data.dialogFormVisible=true
}
const formRef=ref()
const add=()=>{
  request.post('/apply/add',data.form).then(res=>{
    if(res.code=="200"){
      ElMessage.success("提交成功，等待管理员审核")
      load()
      data.dialogFormVisible=false
    }else{
      ElMessage.error(res.msg)
    }
  })
}
const update=()=>{
  request.put('/apply/update',data.form).then(res=>{
    if(res.code=="200"){
      ElMessage.success("审核成功")
      load()
      data.dialogFormVisible=false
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

const handleEdit=(row)=>{
  data.form=JSON.parse(JSON.stringify(row))
  data.dialogFormVisible=true
}

const del=(id)=>{
  ElMessageBox.confirm('确定删除吗？', 'Warning',
      {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning',
      }).then(() => {
  request.delete('/apply/delete/'+id).then(res=>{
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
          message: '已取消删除'
        });
      });
}
</script>

<style >
</style>
