<template>
    <div class="welcome-container">
      <!-- 顶部标题部分 -->
      <div class="header">
        <h1 class="title fade-in-up">欢迎来到梦影空间（Fantasy Space）</h1>
        <p class="subtitle slide-left">微影院后台管理，从此变得轻松高效</p>
      </div>
  
      <!-- 功能介绍卡片部分 -->
      <div class="card-container">
        <div class="card fade-in-left delay-1">
          <img :src="one" alt="icon1" class="card-icon rotate">
          <h2>影片管理</h2>
          <p>轻松管理电影信息，包括影片介绍、海报、排片时间等，确保信息准确无误。</p>
        </div>
        <div class="card fade-in-up delay-2">
          <img :src="two" alt="icon2" class="card-icon scale">
          <h2>订单管理</h2>
          <p>实时监控票务销售情况，灵活设置票价、优惠活动，提升票房收益。</p>
        </div>
        <div class="card fade-in-right delay-3">
          <img :src="three" alt="icon3" class="card-icon bounce">
          <h2>数据统计</h2>
          <p>深入分析销售数据、用户行为，生成详细报表，为决策提供有力支持。</p>
        </div>
      </div>
  
      <!-- 更多信息部分 -->
      <div class="info-section fade-in-up delay-4">
        <h3>关于梦影空间</h3>
        <p>梦影空间（Fantasy Space）是一款专为电影票务管理打造的专业后台系统。我们致力于为影院管理者提供便捷、高效、智能的管理解决方案。</p>
      </div>
  
      <!-- 行动呼吁按钮 -->
      <button class="btn slide-up delay-5" @click="exploreMore">立即开始管理</button>
    </div>
  </template>
  
  <script setup>
  import { ref } from 'vue';
  import one from '@/img/甜甜圈.png'
  import two from '@/img/大拇指.png'
  import three from '@/img/万花筒.png'
  import { useUserStore } from '@/stores';
  const userStore = useUserStore()
  import { useRouter } from 'vue-router'
  const router = useRouter()
  const exploreMore = () => {
    // 如果没有登录，直接给出提示，并拦截到登录页面
    if(!userStore.userInfo.role) {
      ElMessage.info('请先登录')
      router.push('/login')
      return;
    }
    let role = userStore.userInfo.role
    if(role == 1) {
        // 高管
        router.push('/workSpace')
    }else if(role == 2) {
        // 影厅管理员
        router.push('/movieHall')
    }else {
        // 普通员工
        router.push('/documentary')
    }
  };
  </script>
  
  <style scoped>
  .welcome-container {
    display: flex;
    flex-direction: column;
    align-items: center;
    justify-content: center;
    height: 92vh;
    background: linear-gradient(to bottom right, rgba(135, 77, 241, 0.8), rgba(135, 206, 235, 0.8)), url('https://images.unsplash.com/photo-1542435503-956c469947f6?ixlib=rb-4.0.3&ixid=MnwxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8&auto=format&fit=crop&w=1470&q=80');
    background-size: cover;
    background-position: center;
    color: white;
    padding: 20px;
  }
  
  .header {
    text-align: center;
    margin-bottom: 50px;
  }
  
  .title {
    font-size: 48px;
    margin-bottom: 10px;
  }
  
  .subtitle {
    font-size: 24px;
  }
  
  .card-container {
    display: flex;
    gap: 30px;
    margin-bottom: 50px;
  }
  
  .card {
    background-color: rgba(255, 255, 255, 0.1);
    border-radius: 10px;
    box-shadow: 0 4px 8px rgba(0, 0, 0, 0.1);
    padding: 30px;
    width: 300px;
    text-align: center;
    transition: transform 0.3s ease;
  }
  
  .card:hover {
    transform: scale(1.05);
  }
  
  .card-icon {
    width: 80px;
    height: 80px;
    margin-bottom: 20px;
  }
  
  .info-section {
    text-align: center;
    max-width: 600px;
    margin-bottom: 50px;
  }
  
  .btn {
    background-color: white;
    color: rgba(135, 77, 241, 0.8);
    border: none;
    border-radius: 5px;
    padding: 15px 30px;
    font-size: 18px;
    cursor: pointer;
    transition: background-color 0.3s ease;
  }
  
  .btn:hover {
    background-color: rgba(255, 255, 255, 0.8);
  }
  
  /* 动画效果 */
  @keyframes fade-in-up {
    from {
      opacity: 0;
      transform: translateY(50px);
    }
    to {
      opacity: 1;
      transform: translateY(0);
    }
  }
  
  @keyframes slide-left {
    from {
      opacity: 0;
      transform: translateX(50px);
    }
    to {
      opacity: 1;
      transform: translateX(0);
    }
  }
  
  @keyframes fade-in-left {
    from {
      opacity: 0;
      transform: translateX(-50px);
    }
    to {
      opacity: 1;
      transform: translateX(0);
    }
  }
  
  @keyframes fade-in-right {
    from {
      opacity: 0;
      transform: translateX(50px);
    }
    to {
      opacity: 1;
      transform: translateX(0);
    }
  }
  
  @keyframes rotate {
    from {
      transform: rotate(0deg);
    }
    to {
      transform: rotate(360deg);
    }
  }
  
  @keyframes scale {
    from {
      transform: scale(0);
    }
    to {
      transform: scale(1);
    }
  }
  
  @keyframes bounce {
    0%, 20%, 50%, 80%, 100% {
      transform: translateY(0);
    }
    40% {
      transform: translateY(-30px);
    }
    60% {
      transform: translateY(-15px);
    }
  }
  
  .fade-in-up {
    animation: fade-in-up 2s ease-out forwards;
  }
  
  .slide-left {
    animation: slide-left 2s ease-out forwards;
  }
  
  .fade-in-left {
    animation: fade-in-left 2s ease-out forwards;
  }
  
  .fade-in-right {
    animation: fade-in-right 2s ease-out forwards;
  }
  
  .rotate {
    animation: rotate 3s linear infinite;
  }
  
  .scale {
    animation: scale 2s ease-out forwards;
  }
  
  .bounce {
    animation: bounce 3s ease infinite;
  }
  
  .delay-1 {
    animation-delay: 0.5s;
  }
  
  .delay-2 {
    animation-delay: 1s;
  }
  
  .delay-3 {
    animation-delay: 1.5s;
  }
  
  .delay-4 {
    animation-delay: 2s;
  }
  
  .delay-5 {
    animation-delay: 2.5s;
  }
  </style>