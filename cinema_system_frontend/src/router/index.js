import { createRouter, createWebHistory } from 'vue-router'
// import HomeView from '../views/HomeView.vue'
import { useUserStore } from '@/stores';
const router = createRouter({
  history: createWebHistory(import.meta.env.BASE_URL),
  routes: [
    {
      path: '/login', name: 'login', component: () => import('@/views/login/LoginPage.vue')
    },
    {
      path: '/',
      // name: 'home',
      component: () => import('@/views/layout/LayoutContainer.vue'),
      redirect: '/welcome',
      children: [
        { path: '/welcome', name: 'welcome', component: () => import('@/views/layout/WelcomePage.vue') },
        { path: '/workSpace', name: 'workSpace', component: () => import('@/views/workSpace/WorkSpace.vue') },
        { path: '/dataStatistics', name: 'dataStatistics', component: () => import('@/views/dataStatistics/DataStatistics.vue') },
        { path: '/movie', name: 'movie', component: () => import('@/views/movie/MoviePage.vue') },
        { path: '/movie/add', name: 'movieAdd', component: () => import('@/views/movie/AddMovie.vue') },
        { path: '/movie/update', name: 'movieUpdate', component: () => import('@/views/movie/UpdateMovie.vue') },
        { path: '/employee', name: 'employee', component: () => import('@/views/employee/EmployeePage.vue') },
        { path: '/employee/add', name: 'employeeAdd', component: () => import('@/views/employee/AddEmployee.vue') },
        { path: '/sa/add', name: 'saAdd', component: () => import('@/views/employee/AddSa.vue') },
        { path: '/user', name: 'user', component: () => import('@/views/user/UserPage.vue') },
        { path: '/cinema', name: 'cinema', component: () => import('@/views/cinema/CinemaPage.vue') },
        { path: '/cinema/detail', name: 'cinemaDetail', component: () => import('@/views/cinema/CinemaDetail.vue') },
        { path: '/cinema/add', name: 'addCinema', component: () => import('@/views/cinema/AddCinema.vue') },
        { path: '/cinema/update', name: 'updateCinema', component: () => import('@/views/cinema/UpdateCinema.vue') },
        { path: '/movieHall', name: 'movieHall', component: () => import('@/views/movieHall/MovieHall.vue') },
        { path: '/movieHallDetail', name: 'movieHallDetail', component: () => import('@/views/movieHall/MovieHallDetail.vue') },
        { path: '/messageBox', name: 'messageBox', component: () => import('@/views/messageBox/MessageBox.vue') },
        { path: '/settings', name: 'settings', component: () => import('@/views/settings/SettingsPage.vue') },
        { path: '/snack', name: 'snack', component: () => import('@/views/snack/SnackManage.vue') },
        { path: '/membership', name: 'membership', component: () => import('@/views/membership/MenmbershipPage.vue') },
        { path: '/orders', name: 'orders', component: () => import('@/views/orders/OrderManage.vue') },
        { path: '/orders/all', name: 'ordersAll', component: () => import('@/views/orders/AllOrders.vue') },
        { path: '/email', name: 'email', component: () => import('@/views/common/SendEmail.vue') },
        { path: '/task', name: 'task', component: () => import('@/views/task/MyTask.vue') },
        { path: '/documentary', name: 'documentary', component: () => import('@/views/orders/DocumentaryPage.vue') },
        { path: '/documentarySnack', name: 'documentarySnack', component: () => import('@/views/orders/DocumentarySnack.vue') },
        { path: '/log', name: 'log', component: () => import('@/views/log/EmployeeLog.vue') },
        { path: '/topicManage', name: 'TopicManage', component: () => import('@/views/topic/TopicManage.vue') },
        // 测试路径
        { path: '/nav', name: 'nav', component: () => import('@/views/layout/components/NavBar.vue') },
      ]
    },
    {
      // path: '/about',
      // name: 'about',
      // route level code-splitting
      // this generates a separate chunk (About.[hash].js) for this route
      // which is lazy-loaded when the route is visited.
      // component: () => import('../views/AboutView.vue'),
    },
    // 404页面
    { path: '/:pathMatch(.*)*', name: 'NotFound', component: () => import('@/views/error/NotfoundPage.vue') }
  ],
})


// 前置导航守卫
router.beforeEach((to, from) => {
  // console.log('/cinema/detail'.startsWith('/cinema'));
  
  const userStore = useUserStore()
  // 特别注意，userStore的数据是公用的，即同时只能存在一个用户的数据，所以要模仿多个用户，请分别使用不同的浏览器，在同一个浏览器中打开多个窗口是无效的（只是管理端的三个角色不能同时存在，管理和用户可以分别存在一个）
  // 故要切换账号，请务必先退出登录
  let role = userStore.userInfo.role
  console.log('userStore当前角色为: ' + userStore.userInfo.role);
  // 路径配置
  let paths = []
  // 特别注意：每个角色都应该包含404页面路径，因为如果不包含404页面，在路由守卫中，会将不符合要求的页面又拦截到404页面，
  // 此时，也做了一次页面跳转， 如果404页面不包含在各个角色能够访问的路径中，那么这个页面也不能访问，就会再次跳转到404页面，形成无限次重定向，而导致错误
  if (role == 1) {
    // 高级管理员可以访问的路径
    paths = [
              '/welcome',
              '/workSpace', 
              '/dataStatistics', 
              '/movie', 
              '/movie/add', 
              '/movie/update',
              '/employee',  
              '/employee/add', 
              '/sa/add', 
              '/user', 
              '/cinema', 
              '/cinema/detail',
              '/cinema/add', 
              '/cinema/update', 
              '/movieHall', 
              '/movieHallDetail', 
              '/settings', 
              '/snack', 
              '/membership', 
              '/orders', 
              '/orders/all', 
              '/email', 
              '/log', 
              '/topicManage',
              '/404'
    ]
  } else if (role == 2) {
    // 影厅管理员
    paths = [
              '/welcome' , 
              '/employee', 
              '/movieHall', 
              '/movieHallDetail', 
              '/messageBox', 
              '/orders', 
              '/orders/all', 
              '/documentary', 
              '/documentarySnack', 
              '/task', 
              '/settings', 
              '/404',

              // '/employee/add', 
              // '/sa/add', 
              // '/snack', 
              // '/membership', 
              // '/email', 
              // '/workSpace', 
              // '/dataStatistics', 
              // '/movie', 
              // '/movie/update', 
              // '/movie/add',  
              // '/user', 
              // '/cinema', 
              // '/cinema/detail', 
              // '/cinema/add', 
              // '/cinema/update', 
    ]
  } else if (role == 3) {
    // 普通员工
    paths = [
              '/welcome', 
              '/documentary', 
              '/documentarySnack', 
              '/task', 
              '/404'
            ]
  } else {
    // role == no的情况，即localStorage中没有数据
    paths = ['/404']
  }

  console.log(to.path);
  if (to.path === '/login' || to.path === '/welcome') {
    return true
  }

  if (!paths.includes(to.path) && to.path !== '/login') {
    return '/404'
  }
})

export default router
