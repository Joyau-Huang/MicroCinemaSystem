  <script setup>
  import { useShortcutKeys } from '@/stores';
  import { ref, onMounted, onUnmounted, defineModel } from 'vue';
  const sck = useShortcutKeys()
  const config = defineModel()
  // 快捷键对照表
const sckMapper = [
  { key: 'Enter', keyCode: 13 },
  { key: 'Esc', keyCode: 27 },
  { key: '1', keyCode: 49 },
  { key: '2', keyCode: 50 },
  { key: '3', keyCode: 51 },
  { key: '4', keyCode: 52 },
  { key: '5', keyCode: 53 },
  { key: '6', keyCode: 54 },
  { key: '7', keyCode: 55 },
  { key: '8', keyCode: 56 },
  { key: '9', keyCode: 57 },
  { key: '0', keyCode: 48 },
  { key: '-', keyCode: 189 },
  { key: '=', keyCode: 187 },
  { key: '⬅', keyCode: 8 },
  { key: 'Tab', keyCode: 9 },
  { key: 'Q', keyCode: 81 },
  { key: 'W', keyCode: 87 },
  { key: 'E', keyCode: 69 },
  { key: 'R', keyCode: 82 },
  { key: 'T', keyCode: 84 },
  { key: 'Y', keyCode: 88 },
  { key: 'U', keyCode: 85 },
  { key: 'I', keyCode: 73 },
  { key: 'O', keyCode: 79 },
  { key: 'P', keyCode: 80 },
  { key: '[', keyCode: 219 },
  { key: ']', keyCode: 221 },
  { key: '\\', keyCode: 220 },
  { key: 'Caps', keyCode: 20 },
  { key: 'A', keyCode: 65 },
  { key: 'S', keyCode: 83 },
  { key: 'D', keyCode: 68 },
  { key: 'F', keyCode: 70 },
  { key: 'G', keyCode: 71 },
  { key: 'H', keyCode: 72 },
  { key: 'J', keyCode: 74 },
  { key: 'K', keyCode: 75 },
  { key: 'L', keyCode: 76 },
  { key: ';', keyCode: 186 },
  { key: '""', keyCode: 222 },
  { key: 'ShiftL', keyCode: 16 },
  { key: 'Z', keyCode: 90 },
  { key: 'X', keyCode: 88 },
  { key: 'C', keyCode: 67 },
  { key: 'V', keyCode: 86 },
  { key: 'B', keyCode: 66 },
  { key: 'N', keyCode: 78 },
  { key: 'M', keyCode: 77 },
  { key: ',', keyCode: 188 },
  { key: '.', keyCode: 190 },
  { key: '?', keyCode: 191 },
  { key: 'ctrl', keyCode: 17 },
  { key: 'Win', keyCode: 91 },
  { key: 'alt', keyCode: 18 },
  { key: ' ', keyCode: 32 },
  { key: '↑', keyCode: 38 },
  { key: '↓', keyCode: 40 },
  { key: '←', keyCode: 37 },
  { key: '→', keyCode: 39 },
]

// 根据keycode获取按键文本
const getTextWithKeycode = (keycodeArray) => {
    let str = ''
    for(let i = 0;i < keycodeArray.length ; i++) {
        for(let j = 0;j < sckMapper.length;j++) {
            if(sckMapper[j].keyCode === keycodeArray[i]) {
                str += sckMapper[j].key
                str += "  "
            }
        }
    }
    return str
}
  // 控制菜单是否展开
  const isMenuOpen = ref(false);
  
  // 当前选中的菜单项标签
  const selectedLabel = ref('');
  
  // 菜单项数据
  const menuItems = ref([
    { label: '上一页', action: 'previousPage', keycode: [] },
    { label: '下一页', action: 'nextPage' },
    { label: '全屏', action: 'toggleFullScreen' },
    { label: '快速设置', action: 'quickSettings' },
  ]);
  
  // 获取菜单容器的引用
  const menuContainer = ref(null);
  
  // 切换菜单展开状态
  const toggleMenu = () => {
    isMenuOpen.value = !isMenuOpen.value;
  };
  
  // 处理菜单项点击事件
  const emit = defineEmits(['select-config-item'])
  const handleMenuItemClick = (item) => {
    console.log(`执行操作: ${item.action}`);
    // 更新按钮文字为选中的菜单项文字
    selectedLabel.value = item.label;
    console.log('接收到快捷键:' , config.value);
    
    // 向父组件传递数据
    emit('select-config-item', item.label)

    // 点击后关闭菜单
    isMenuOpen.value = false;
  };
  
  // 点击页面其他地方关闭菜单
  const handleClickOutside = (event) => {
    if (menuContainer.value && !menuContainer.value.contains(event.target)) {
      isMenuOpen.value = false;
    }
  };
  
  // 组件挂载时添加事件监听
  onMounted(() => {
    document.addEventListener('click', handleClickOutside);
    // 给每个menuItems字段，添加一个属性，为快捷键的keycode数组
    menuItems.value[0].keycode = sck.backPage
    menuItems.value[1].keycode = sck.nextPage
    menuItems.value[2].keycode = sck.fullScreen
    menuItems.value[3].keycode = sck.fast_settings
  });
  
  // 组件卸载时移除事件监听
  onUnmounted(() => {
    document.removeEventListener('click', handleClickOutside);
  });
  </script>

<template>
    <div class="shortcut-menu" ref="menuContainer">
      <!-- 下拉菜单按钮 -->
      <button @click="toggleMenu" class="menu-button">
        {{ selectedLabel || '设置快捷键' }}
      </button>
  
      <!-- 下拉菜单内容 -->
      <transition name="slide-fade">
        <ul v-if="isMenuOpen" class="menu-list">
          <li v-for="item in menuItems" :key="item.label" @click="handleMenuItemClick(item)">
            {{ item.label }}
            <span class="shortcutLabel">{{ getTextWithKeycode(item.keycode) }}</span>
          </li>
        </ul>
      </transition>
    </div>
  </template>

  
  <style scoped>
  .shortcutLabel {
    color: orange;
    font-size: 15px;
  }
  .shortcut-menu {
    position: relative;
    display: inline-block;
  }
  
  .menu-button {
    padding: 12px 24px; /* 增大按钮尺寸 */
    background-color: #66a6ff; /* 更浅的背景色 */
    color: white;
    border: none;
    border-radius: 8px; /* 更大的圆角 */
    cursor: pointer;
    transition:
      background-color 0.3s ease,
      transform 0.2s ease;
    font-size: 16px; /* 更大的字体 */
  }
  
  .menu-button:hover {
    background-color: #4d8df2; /* 更深的 hover 背景色 */
    transform: scale(1.05); /* 轻微放大效果 */
  }
  
  .menu-list {
    position: absolute;
    top: 100%;
    left: 0;
    margin-top: 8px;
    padding: 0;
    list-style: none;
    background-color: white;
    border: 1px solid #ddd;
    border-radius: 8px; /* 更大的圆角 */
    box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1); /* 更强的阴影 */
    z-index: 1000;
    overflow: hidden;
    min-width: 160px; /* 设置最小宽度 */
  }
  
  .menu-list li {
    padding: 12px 24px; /* 增大菜单项尺寸 */
    cursor: pointer;
    transition: background-color 0.2s ease;
    font-size: 14px; /* 调整字体大小 */
    padding-right: 10px;
  }
  
  .menu-list li:hover {
    background-color: #f5f5f5;
  }
  
  /* 菜单展开和收起的动画 */
  .slide-fade-enter-active,
  .slide-fade-leave-active {
    transition:
      opacity 0.3s ease,
      transform 0.3s ease;
  }
  
  .slide-fade-enter-from,
  .slide-fade-leave-to {
    opacity: 0;
    transform: translateY(-10px);
  }
  </style>