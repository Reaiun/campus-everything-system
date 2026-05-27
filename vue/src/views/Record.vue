<template>
  <div style="width:100%;">
    <div class="card" style="margin:5px 5px 0 5px;width:100%;display:flex;">
      <el-input v-model="data.user.userName" placeholder="请输入用户名查询"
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
        <el-table-column  label="图书封面" prop="bookImg" >
          <template #default="scope">
            <el-image v-if="scope.row.bookImg" :src="scope.row.bookImg" :preview-src-list="[scope.row.bookImg]" :preview-teleported="true"
                      style="width: 40px; height: 40px; border-radius: 5px; display: block" />
          </template>
        </el-table-column>
        <el-table-column label="图书名字" prop="bookName"/>
        <el-table-column label="图书作者" prop="bookAuthor"/>
        <el-table-column label="借阅人" prop="userName"/>
        <el-table-column label="借阅时间" prop="time"/>
        <el-table-column label="审核状态" prop="status">
          <template v-slot="scope">
            <el-tag type="warning" v-if="scope.row.status=='待审核'" >{{scope.row.status}}</el-tag>
            <el-tag type="danger" v-if="scope.row.status=='审核拒绝'" >{{scope.row.status}}</el-tag>
            <el-tag type="success" v-if="scope.row.status=='审核通过'" >{{scope.row.status}}</el-tag>
          </template>
        </el-table-column>
        <el-table-column label="审核说明" prop="reason"/>
        <el-table-column label="操作" v-if="data.user?.role=='ADMIN'">
          <template #default="scope">
            <el-button :disabled="scope.row.status!='待审核'" type="primary"  @click="handleEdit(scope.row)">审核</el-button>
            <el-button :disabled="scope.row.status!='待审核'" type="danger" circle icon="Delete" @click="del(scope.row.id)"/>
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

        <el-form-item label="审核状态" prop="status" v-if="data.user.role=='ADMIN'">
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
  request.get('/record/selectPage',{
    params:{
      currentPage:data.currentPage,
      pageSize:data.pageSize,
      userName:data.user?.userName,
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


const formRef=ref()


const reset=()=>{
  data.user.userName=null
  load()
}

const del=(id)=>{
  ElMessageBox.confirm('删除后无法恢复，您确认删除吗？','删除确认',{type:"warning"}).then(res=>{
    request.delete('/record/delete/'+id).then(res=>{
      if(res.code=="200"){
        ElMessage.success("删除成功")
        load()
      }else{
        ElMessage.error(res.msg)
      }
    })
  })

}

const handleEdit=(row)=>{
  data.dialogFormVisible=true
  data.form=JSON.parse(JSON.stringify(row))
}

const save=()=>{
  formRef.value.validate((valid)=>{
    if(valid){
      request.put('/record/update',data.form).then(res=>{
        if(res.code=="200"){
          ElMessage.success("审核成功")
          load()
          data.dialogFormVisible=false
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