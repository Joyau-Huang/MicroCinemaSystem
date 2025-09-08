<template>
    <div v-if="shouldShow" class="announcement-container">
      <div class="announcement-modal">
        <div class="announcement-header">
          <h3>系统公告</h3>
          <span @click="closeAnnouncement" class="close-btn">&times;</span>
        </div>
        <transition name="fade">
          <div class="announcement-content">
            <!-- <p v-if="currentAnnouncement" class="announcement-title">{{ currentAnnouncement.title }}</p> -->
            <p v-if="currentAnnouncement" class="announcement-text">{{ currentAnnouncement.content }}</p>
          </div>
        </transition>
        <div class="dot-container">
          <span
            v-for="(_, index) in announcements.length"
            :key="index"
            :class="{ 'dot': true, 'active': index === currentIndex }"
            @click="currentIndex = index"
          ></span>
        </div>
        <div class="announcement-footer">
          <button v-if="currentIndex > 0" @click="prevAnnouncement">上一页</button>
          <button v-if="currentIndex < announcements.length - 1" @click="nextAnnouncement">下一页</button>
        </div>
      </div>
    </div>
  </template>
  
  <script setup>
  import { ref, computed, watch } from 'vue';
  
  const props = defineProps({
    announcements: {
      type: Array,
      default: () => []
    }
  });
  
  const shouldShow = ref(props.announcements.length > 0);
  const currentIndex = ref(0);
  
  const currentAnnouncement = computed(() => {
    return props.announcements[currentIndex.value];
  });
  
  const nextAnnouncement = () => {
    if (currentIndex.value < props.announcements.length - 1) {
      currentIndex.value++;
    }
  };
  
  const prevAnnouncement = () => {
    if (currentIndex.value > 0) {
      currentIndex.value--;
    }
  };
  
  const closeAnnouncement = () => {
    shouldShow.value = false;
  };
  
  watch(() => props.announcements, (newAnnouncements) => {
    shouldShow.value = newAnnouncements.length > 0;
    if (shouldShow.value) {
      currentIndex.value = 0;
    }
  });
  </script>
  
  <style scoped>
  .announcement-container {
    position: fixed;
    top: 0;
    left: 0;
    width: 100%;
    height: 100%;
    background-color: rgba(0, 0, 0, 0.4);
    display: flex;
    justify-content: center;
    align-items: center;
    backdrop-filter: blur(2px);
  }
  
  .announcement-modal {
    background: linear-gradient(135deg, #e3f2fd 0%, #f3e5f5 100%);
    border-radius: 16px;
    box-shadow: 0 8px 32px rgba(33, 150, 243, 0.15);
    width: 600px;
    padding: 30px;
    border: 1px solid rgba(255, 255, 255, 0.3);
  }
  
  .announcement-header {
    display: flex;
    justify-content: space-between;
    align-items: center;
    margin-bottom: 20px;
    padding-bottom: 15px;
    border-bottom: 2px solid rgba(103, 58, 183, 0.1);
  }
  
  .announcement-header h3 {
    margin: 0;
    font-family: 'Poppins', 'Noto Sans SC', sans-serif;
    font-size: 26px;
    color: #4A148C;
    font-weight: 600;
    letter-spacing: 0.5px;
  }
  
  .close-btn {
    font-size: 36px;
    cursor: pointer;
    color: #7E57C2;
    transition: all 0.3s cubic-bezier(0.4, 0, 0.2, 1);
    line-height: 1;
  }
  
  .close-btn:hover {
    color: #5E35B1;
    transform: scale(1.1);
  }
  
  .announcement-text {
    font-family: 'Noto Sans SC', 'Segoe UI', sans-serif;
    font-size: 16px;
    color: #1A237E;
    line-height: 1.8;
    padding: 0 15px;
  }
  
  .announcement-content {
    margin-bottom: 20px;
    min-height: 120px;
    display: flex;
    align-items: center;
  }
  
  .dot-container {
    display: flex;
    justify-content: center;
    margin: 25px 0;
  }
  
  .dot {
    width: 10px;
    height: 10px;
    border-radius: 50%;
    background-color: #E1BEE7;
    margin: 0 6px;
    cursor: pointer;
    transition: all 0.3s ease;
    box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
  }
  
  .dot.active {
    background-color: #7E57C2;
    transform: scale(1.2);
  }
  
  .announcement-footer {
    display: flex;
    justify-content: space-between;
    margin-top: 20px;
  }
  
  .announcement-footer button {
    padding: 12px 28px;
    background: linear-gradient(145deg, #42A5F5 0%, #7E57C2 100%);
    color: #fff;
    border: none;
    border-radius: 8px;
    cursor: pointer;
    font-size: 15px;
    font-weight: 500;
    transition: all 0.3s cubic-bezier(0.4, 0, 0.2, 1);
    letter-spacing: 0.5px;
    text-shadow: 0 1px 2px rgba(0, 0, 0, 0.1);
  }
  
  .announcement-footer button:hover {
    transform: translateY(-2px);
    box-shadow: 0 4px 12px rgba(103, 58, 183, 0.3);
  }
  
  .fade-enter-active,
  .fade-leave-active {
    transition: opacity 0.5s ease, transform 0.5s ease;
  }
  
  .fade-enter-from {
    opacity: 0;
    transform: translateX(20px);
  }
  .fade-leave-to {
    opacity: 0;
    transform: translateX(-20px);
  }
  </style>