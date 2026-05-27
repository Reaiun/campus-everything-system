import axios from "axios";
import {ElMessage} from "element-plus";
import router from "@/router"

const request = axios.create({
    baseURL: 'http://localhost:9999',
    timeout: 30000
})

// 🔴 修复第一处：请求拦截器（安全获取token）
request.interceptors.request.use(config => {
    config.headers['Content-Type'] = 'application/json;charset=utf-8';
    let userStr = localStorage.getItem("code_user");
    if (userStr) {
        let user = JSON.parse(userStr);
        if (user && user.token) {
            config.headers['token'] = user.token;
        }
    }
    return config
}, error => {
    return Promise.reject(error)
});

// 🔴 修复第二处：响应拦截器（判断response存在）
request.interceptors.response.use(
    response => {
        let res = response.data;
        if (typeof res === 'string') {
            res = res ? JSON.parse(res) : res
        }
        if(res.code=="401"){
            ElMessage(res.msg)
            router.push('/login')
            return Promise.reject(res);
        }
        return res;
    },
    error => {
        // 这里加了判断，不再报错
        if (error.response && error.response.status === 404) {
            ElMessage.error('未找到请求接口')
        } else if (error.response && error.response.status === 500) {
            ElMessage.error('系统异常，请查看后端控制台报错')
        } else {
            ElMessage.error('网络异常或服务器未启动')
        }
        return Promise.reject(error)
    }
)

export default request