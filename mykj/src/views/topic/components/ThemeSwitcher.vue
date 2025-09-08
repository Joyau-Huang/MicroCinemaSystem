<template>
    <div class="theme-switcher-container">
      <div 
        class="theme-trigger"
        @click="toggleMenu"
        :style="{ backgroundColor: menuVisible ? '#e3f2fd' : '#f5f5f5' }"
      >
        <svg class="theme-icon" viewBox="0 0 24 24">
          <path d="M12 3c-4.97 0-9 4.03-9 9s4.03 9 9 9 9-4.03 9-9-4.03-9-9-9zm0 16.5c-4.14 0-7.5-3.36-7.5-7.5 0-4.14 3.36-7.5 7.5-7.5 4.14 0 7.5 3.36 7.5 7.5 0 4.14-3.36 7.5-7.5 7.5z"/>
          <path d="M12 7.5c-2.21 0-4 1.79-4 4s1.79 4 4 4 4-1.79 4-4-1.79-4-4-4z"/>
        </svg>
      </div>
  
      <transition name="menu-slide">
        <div 
          v-show="menuVisible"
          class="theme-menu"
          @click.stop
        >
          <div
            v-for="(option, index) in options"
            :key="index"
            class="menu-item"
            :class="{ 'selected': modelValue === option }"
            @click="selectOption(option)"
          >
            <span class="item-icon">◉</span>
            <span class="item-label">{{ option }}</span>
          </div>
        </div>
      </transition>
    </div>
  </template>
  
  <script setup>
  import { ref, watchEffect } from 'vue'
  
  const props = defineProps({
    modelValue: {
      type: String,
      required: true
    },
    options: {
      type: Array,
      default: () => ['light', 'dark', 'eye-care']
    }
  })
  
  const emit = defineEmits(['update:modelValue'])
  
  const menuVisible = ref(false)
  
  const toggleMenu = () => {
    menuVisible.value = !menuVisible.value
  }
  
  const selectOption = (value) => {
    emit('update:modelValue', value)
    menuVisible.value = false
  }
  
  // 点击外部关闭菜单（保持不变）
  </script>
  
  <style scoped>
  .theme-switcher-container {
  position: relative;
  display: inline-block;
}

/* 放大组件尺寸 */
.theme-trigger {
  width: 60px;  /* 原40px的1.5倍 */
  height: 60px;
  border-radius: 50%;
  background: #f5f5f5;
  border: 2px solid #e0e0e0;
  box-shadow: 0 3px 12px rgba(0, 0, 0, 0.1);
  cursor: pointer;
  display: flex;
  align-items: center;
  justify-content: center;
  transition: all 0.2s ease;
}

.theme-icon {
  width: 36px;  /* 原24px的1.5倍 */
  height: 36px;
  fill: #616161;
}

.theme-menu {
  position: absolute;
  right: 75px;  /* 配合放大后的尺寸调整 */
  top: 50%;
  transform: translateY(-50%);
  background: #ffffff;
  border-radius: 12px;  /* 增大圆角 */
  box-shadow: 0 6px 18px rgba(0, 0, 0, 0.15);
  padding: 8px 0;
  min-width: 180px;  /* 原120px的1.5倍 */
  z-index: 100;
}

.menu-item {
  padding: 15px 24px;  /* 原10px的1.5倍 */
  display: flex;
  align-items: center;
  cursor: pointer;
  transition: all 0.2s ease;
  margin: 3px 0;  /* 原2px的1.5倍 */
}

/* 图标对齐优化 */
.item-icon {
  margin-right: 16px;  /* 原8px的2倍 */
  font-size: 18px;    /* 原12px的1.5倍 */
  width: 1em;
  height: 1em;
  display: flex;
  align-items: center;
  justify-content: center;
  transition: all 0.3s ease;
}

.item-label {
  font-size: 16.5px;  /* 原14px的1.18倍 */
  color: #424242;
  font-weight: 500;
  line-height: 1.4;
}

/* 选中状态样式修改 */
.menu-item.selected .item-icon {
  color: #2196f3;
  animation: pulse 1.2s ease-in-out infinite;
}

@keyframes pulse {
  0% { transform: scale(1); }
  50% { transform: scale(1.15); }
  100% { transform: scale(1); }
}

/* 移除背景色样式 */
.menu-item:hover {
  background: #f8f8f8;
}
  </style>