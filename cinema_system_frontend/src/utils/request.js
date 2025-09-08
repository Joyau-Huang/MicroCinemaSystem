import axios from 'axios'
import { useTokenStore } from '@/stores';
import router from '@/router' // 导入路由，注意不是vue-router中的router,而是路由导出的对象
// 创建实例时配置默认值
const instance = axios.create({
    baseURL: '/api',
    timeout: 5000
  });

// 请求拦截器
instance.interceptors.request.use(function (config) {
    // 在发送请求之前做些什么
    // 将token放到请求头中
    const tokenStore = useTokenStore() // 这条语句必须在这里定义，不能写在上面
    if(tokenStore.token) {
        config.headers.Authorization = tokenStore.token
    }
    return config;
  }, function (error) {
    // 对请求错误做些什么
    return Promise.reject(error);
  });

  // 响应拦截器
  instance.interceptors.response.use(function (response) {
    // 2xx 范围内的状态码都会触发该函数。
    // 对响应数据做点什么
    // 在后端接口中code为0表示操作成功，所以在状态码为2xx时我们还需要判断code
    let code = response.data.code
    if(code === undefined || code === null){
      // 响应没有携带code，说明后台返回的不是JSON，直接返回response,不需要剥一层data返回，否则拿不到数据
      return response
    }
    if(code === 0) {
        // 操作成功，直接剥掉一层data，然后返回响应
        return response.data
    }
    // 操作不成功，进行提示,有code返回，才提示，无code返回，表示后端返回void，这种响应的错误提示会单独配置
  if(code){
    ElMessage.error(response.data.message || '操作失败')
  }
    // return response;
    // return Promise.inject(response.data)
    return Promise.reject(response.data)
  }, function (error) {
    // 超出 2xx 范围的状态码都会触发该函数。
    // 对响应错误做点什么
    // 先输出一下错误信息
    console.log(error)
    
    // 从error中可以拿到response
    let response = error.response
     // 给出错误提示
    ElMessage.error(response.data.message || '服务异常')
    
     // 处理未登录的状况
    if(response?.status === 401) {
      // 弹出提示框
      ElMessageBox.alert('请登录后再进行操作', '提示', {
        confirmButtonText: '前往登录',
        callback: (action) => {
          // 注意这里的router不是useRouter
          router.push('/login')
        },
      })
    }

    return Promise.reject(error);
  });

export default instance

