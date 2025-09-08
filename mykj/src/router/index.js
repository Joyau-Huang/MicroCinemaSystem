import { createRouter, createWebHistory } from 'vue-router'
// import HomeView from '../views/HomeView.vue'
// 进度条配置
import NProgress from 'nprogress'
import 'nprogress/nprogress.css'

NProgress.configure({
  easing: 'ease', // 动画方式
  speed: 500, // 递增进度条的速度
  showSpinner: false, // 是否显示加载ico
  trickleSpeed: 200, // 自动递增间隔
  minimum: 0.3,// 初始化时的最小百分比,
})
const router = createRouter({
  history: createWebHistory(import.meta.env.BASE_URL),
  routes: [
    {
      path: '/',
      name: 'home',
      // component: HomeView,
      component: () => import('@/views/layout/LayoutContainer.vue'),
      redirect: '/movie',
      children: [
        { path: '/recommend', name: 'recommend', component: () => import('@/views/movie/MovieRecommend.vue')},
        { path: '/movie', name: 'MovieResources', component: () => import('@/views/movie/MovieResources.vue')},
        { path: '/movieDetail', name: 'movieDetail', component: () => import('@/views/movie/MovieDetail.vue')},
        { path: '/movieHallDetail', name: 'movieHallDetail', component: () => import('@/views/box/MovieHallDetail.vue') },
        { path: '/box', name: 'box', component: () => import('@/views/box/BoxReserve.vue')},
        { path: '/snack', name: 'snack', component: () => import('@/views/snacks/snackBuying.vue')},
        { path: '/membership', name: 'membership', component: () => import('@/views/membership/MemebershipCenter.vue')},
        { path: '/orders', name: 'orders', component: () => import('@/views/orders/OrdersManage.vue')},
        { path: '/paySuccess', name: 'paySuccess', component: () => import('@/views/orders/PaySuccess.vue') },
        { path: '/ordersDetail', name: 'ordersDetail', component: () => import('@/views/orders/OrdersDetail.vue') },
        { path: '/messageBox', name: 'messageBox', component: () => import('@/views/messageBox/MessageBox.vue') },
        { path: '/appeal', name: 'appeal', component: () => import('@/views/messageBox/AppealManage.vue') },
        { path: '/userInfo', name: 'userInfo', component: () => import('@/views/profile/UserInfo.vue') },
        { path: '/topic', name: 'topic', component: () => import('@/views/topic/TopicList.vue') },
        { path: '/topic/detail', name: 'topicDetail', component: () => import('@/views/topic/TopicDetail.vue') },
        // 下面这个是logo的测试路由
        { path: '/logo', name: 'logo', component: () => import('@/components/MyLogo.vue')},
      ]
    },
    {
      path: '/login',
      name: 'login',
      // route level code-splitting
      // this generates a separate chunk (About.[hash].js) for this route
      // which is lazy-loaded when the route is visited.
      component: () => import('@/views/login/LoginRegister.vue'),
    },
    // 404页面
    { path: '/:pathMatch(.*)*', name: 'NotFound', component: () => import('@/views/error/NotfoundPage.vue') }
  ],
})

// 进度条

router.beforeEach((to, from, next) => {
  //这这里开启加载条
  NProgress.start()
  next()
})
router.afterEach(() => {
  // 在即将进入新的页面组件前，关闭掉进度条
  NProgress.done()
})


export default router
