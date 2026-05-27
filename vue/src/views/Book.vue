<template>
  <div style="width:100%;">
    <div class="card" style="margin:5px 5px 0 5px;width:100%;display:flex;">
      <el-input v-model="data.name" placeholder="请输入图书名称查询"
                style="width:260px;margin-right:10px;"
                :prefix-icon="Search"
                clearable
                @clear="load"
      />

      <el-button type="primary" @click="load">查询</el-button>
      <el-button @click="reset">重置</el-button>
    </div>

    <div class="card" style="margin:5px 5px 0 5px;width:100%;" v-if="data.user?.role=='ADMIN'">
      <el-button type="primary" @click="handleAdd" >添加图书</el-button>
    </div>

    <div class="card" style="margin:5px 5px 0 5px;display: flex;">
      <el-table :data="data.tableData"
                :header-cell-style="{background:'#eaf4ff',color:'black'}"
                @selection-change="handlerSelectionChange"
                ref="tableRef"
      >
        <el-table-column  label="图书封面"  >
          <template #default="scope">
            <el-image v-if="scope.row.img" :src="scope.row.img" :preview-src-list="[scope.row.img]" :preview-teleported="true"
                      style="width: 40px; height: 40px; border-radius: 5px; display: block" />
          </template>
        </el-table-column>
        <el-table-column label="图书名称" prop="name"/>
        <el-table-column label="图书价格" prop="price"/>
        <el-table-column label="图书作者" prop="author"/>
        <el-table-column label="剩余数量" prop="num"/>

        <el-table-column label="操作" width="100px">
          <template #default="scope" v-if="data.user?.role=='ADMIN'">
            <el-button type="primary" circle icon="Edit" @click="handleEdit(scope.row)"/>
            <el-button type="danger" circle icon="Delete" @click="del(scope.row)"/>
          </template>
          <template #default="scope" v-else>
            <el-button type="primary" @click="borrow(scope.row)">
              借阅
            </el-button>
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
        <el-form-item label="图书封面" prop="img">
          <el-upload
              action="http://localhost:9999/files/upload"
              :headers="{token:data.user.token}"
              :on-success="handleFileSuccess"
              list-type="picture"
          >
            <el-button type="primary">上传图书封面</el-button>
          </el-upload>
        </el-form-item>
        <el-form-item label="图书名称" prop="name" >
          <el-input placeholder="请输入图书名称" v-model="data.form.name" autocomplete="off"  />
        </el-form-item>
        <el-form-item label="图书价格" prop="price" >
          <el-input placeholder="请输入图书价格" v-model="data.form.price" autocomplete="off"  />
        </el-form-item>
        <el-form-item label="图书作者" prop="author" >
          <el-input placeholder="请输入图书作者" v-model="data.form.author" autocomplete="off"  />
        </el-form-item>
        <el-form-item label="剩余数量" prop="num" >
          <el-input placeholder="请输入剩余数量" v-model="data.form.num" autocomplete="off"  />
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
    img: [
      {required: true, message: '请上传图书封面', trigger: 'blur'}
    ],
    name: [
      {required: true, message: '请输入图书名称', trigger: 'blur'}
    ],
    price: [
      {required: true, message: '请输入图书价格', trigger: 'blur'}
    ],
    author: [
      {required: true, message: '请输入图书作者', trigger: 'blur'}
    ],
    num: [
      {required: true, message: '请输入剩余数量', trigger: 'blur'}
    ],
  },
})

const load=()=>{
  request.get('/book/selectPage',{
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
  request.post('/book/add',data.form).then(res=>{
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
  request.put('/book/update',data.form).then(res=>{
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
    request.delete('/book/delete/'+id).then(res=>{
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

const handleFileSuccess=(res)=>{
  data.form.img=res.data
}

const borrow=(row)=>{
  request.post('/record/add',{
    userId:data.user.id,
    bookId:row.id,
    status:'待审核',
  }).then(res=>{
    if(res.code=="200"){
      ElMessage.success("操作成功，等待管理员审核")
      load()

    }else{
      ElMessage.error(res.msg)
   }



  })
}
</script>

<style >
</style>
