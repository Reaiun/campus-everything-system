<template>
  <div style="width:100%;">
    <div v-if="data.user.role=='USER'" class="card" style="margin:5px 5px 0">你好同学！欢迎您使用本系统，祝您毕业顺利！</div>
    <div class="card" style="margin:5px 5px 0;width: 50%" v-if="data.user.role=='USER'">
      <div style="font-size: 18px">系统公告</div>
      <el-timeline>
        <el-timeline-item v-for="item in data.noticeData" :key="item.id"
                          :timestamp="item.time" placement="top"
                          color="#0bbd87"
        >
          <el-card>
            <h4>{{item.title}}</h4>
            <p>{{item.content}}</p>
          </el-card>
        </el-timeline-item>

      </el-timeline>
    </div>
    <div v-else style="padding: 10px;" >
      <div style="display: flex;grid-gap: 10px;">
        <div class="card" style="height: 400px;width:50%" id="pie"></div>
        <div class="card" style="height: 400px;width:50%" id="bar"></div>
      </div>
      <div style="margin-top: 10px;">
        <div class="card" style="height: 400px;width:100%" id="line"></div>
      </div>
    </div>
  </div>
</template>

<script setup>
import request from '@/utils/request.js'
import {onMounted, reactive} from 'vue'
import {ElMessage} from 'element-plus'
import * as echarts from "echarts";

const data=reactive({
  noticeData:[],
  user:JSON.parse(localStorage.getItem('code_user')),
})

const loadNotice=()=>{
  request.get('/notice/selectAll').then(res=>{
    if(res.code=="200"){
      data.noticeData=res.data
      if(data.noticeData.length>3){
        data.noticeData=data.noticeData.slice(0,3)
      }
    }else{
      ElMessage.error(res.msg)
    }
  })
}
loadNotice()

const loadPie=()=>{
  request.get('/echarts/pie').then(res=>{
    if(res.code=='200'){
      let chartDom=document.getElementById('pie');
      let myChart=echarts.init(chartDom)
      pieOptions.series[0].data=res.data
      myChart.setOption(pieOptions)
    }
  })
}
const loadBar=()=>{
  request.get('/echarts/bar').then(res=>{
    if(res.code=="200"){
      barOptions.xAxis.data=res.data.xAxis
      barOptions.series[0].data=res.data.yAxis
      let chartDom = document.getElementById('bar');
      let myChart = echarts.init(chartDom);
      myChart.setOption(barOptions)
    }
  })

}

const loadline=()=>{
  request.get('/echarts/line').then(res=>{
    if(res.code=="200"){
      lineOptions.xAxis.data=res.data.xAxis
      lineOptions.series[0].data=res.data.yAxis
      let chartDom = document.getElementById('line');
      let myChart = echarts.init(chartDom);
      myChart.setOption(lineOptions)
    }
  })
}


onMounted(()=>{
  loadPie()
  loadBar()
  loadline()
})

// 饼图
let pieOptions = {
  title: {
    text: '不同分类下资讯数量占比', // 主标题
    subtext: '统计维度：用户昵称', // 副标题
    left: 'center'
  },
  tooltip: {
    trigger: 'item',
    formatter: '{a} <br/>{b} : {c} ({d}%)'
  },
  legend: {
    orient: 'vertical',
    left: 'left'
  },
  series: [
    {
      name: '数量占比', // 鼠标移上去显示内容
      type: 'pie',
      radius: '50%',
      center: ['50%', '60%'],
      data: [],
    }
  ]
}



// 柱状图
let barOptions = {
  title: {
    text: '不同用户发布资讯数量Top5', // 主标题
    subtext: '统计维度：用户昵称', // 副标题
    left: 'center'
  },
  grid : {   // ---------------------------增加这个属性，bottom就是距离底部的距离
    top: '20%',
    bottom : '20%'
  },
  legend: {
    orient: 'vertical',
    left: 'left'
  },
  xAxis: {
    type: 'category',
    data: ['Mon', 'Tue', 'Wed', 'Thu', 'Fri', 'Sat', 'Sun'], // 示例数据：统计的维度（横坐标）
    name: '用户昵称',
    axisLabel: {
      show: true, // 是否显示刻度标签，默认显示
      interval: 0, // 坐标轴刻度标签的显示间隔，在类目轴中有效；默认会采用标签不重叠的策略间隔显示标签；可以设置成0强制显示所有标签；如果设置为1，表示『隔一个标签显示一个标签』，如果值为2，表示隔两个标签显示一个标签，以此类推。
      rotate: -60, // 刻度标签旋转的角度，在类目轴的类目标签显示不下的时候可以通过旋转防止标签之间重叠；旋转的角度从-90度到90度
      inside: false, // 刻度标签是否朝内，默认朝外
      margin: 6, // 刻度标签与轴线之间的距离
    },
  },
  yAxis: {
    type: 'value',
    name: '资讯数量',
  },
  tooltip: {
    trigger: 'item',
  },
  series: [
    {
      data: [120, 200, 150, 80, 70, 110, 130], // 示例数据：横坐标维度对应的值（纵坐标）
      type: 'bar',
      itemStyle: {
        normal: {
          color: function () {
            return "#" + Math.floor(Math.random() * (256 * 256 * 256 - 1)).toString(16);
          }
        },
      },
    }
  ]
};
// 平滑折线图
let lineOptions = {
  title: {
    text: '最近一周每天平台发布的资讯数量',
    subtext: '统计维度：最近一周',
    left: 'center'
  },
  legend: {
    data: [],
    template:""
  },
  grid: {
    left: '3%',
    right: '4%',
    bottom: '3%',
    containLabel: true
  },
  tooltip: {
    trigger: 'item'
  },
  xAxis: {
    name: '日期',
    type: 'category',
    data: ['Mon', 'Tue', 'Wed', 'Thu', 'Fri', 'Sat', 'Sun']
  },
  yAxis: {
    name: '资讯数量',
    type: 'value'
  },
  series: [
    {
      name: '资讯数量',
      data: [820, 932, 901, 934, 1290, 1330, 1320],
      type: 'line',
      smooth: true,
      markLine: {
        data: [{ type: 'average', name: '最近一周资讯发布数量平均值' }]
      },
      markPoint: {
        data: [
          { type: 'max', name: '最大值' },
          { type: 'min', name: '最小值' }
        ]
      },
    },
  ]
};
</script>
