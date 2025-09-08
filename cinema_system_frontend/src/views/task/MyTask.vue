<script setup>
import { ref, reactive, computed, onMounted } from 'vue'
import { Edit, Delete, MoreFilled, Select } from '@element-plus/icons-vue'
import dayjs from 'dayjs'
// import alertVideo from '@/img/新订单来电.mp3'
// import alertVideo from '@/assets/audio/机场提示音.mp3'
import { useAudioStore } from '@/stores'
const audioStore = useAudioStore()
// 初始化音频
audioStore.initializeAudio()
let currentNotification = null
const showNotification = (task) => {
  if (currentNotification) {
    currentNotification.close()
  }
  
  currentNotification = ElNotification({
    title: '任务到期警告',
    message: `任务 "${task.content}" 已到期！`,
    type: 'warning',
    duration: 0,
    position: 'top-right',  // 明确指定位置
    onClick: () => {
      task.notified = true
      saveTasks()
      currentNotification = null
    }
  })
}

// 任务数据
const tasks = reactive([])
const dialogVisible = ref(false)
const isEditing = ref(false)
const alertSound = ref(null)
const currentEditId = ref(null)

const form = reactive({
  content: '',
  dueTime: null,
  priority: '2'
})

// 加载本地存储
onMounted(() => {
  const saved = localStorage.getItem('fantasy-task')
  if (saved) {
    const parsed = JSON.parse(saved)
    tasks.push(...parsed)
  }
  startTimer()
})

// 定时检查任务
let timer = null
const startTimer = () => {
  timer = setInterval(() => {
    tasks.forEach(task => {
      if (!task.completed && 
          !task.notified && 
          task.dueTime && 
          dayjs(task.dueTime).isBefore(dayjs())
      ) {
        showNotification(task)
        // alertSound.value.play()
        // 调用audio播放音频
        audioStore.playNotification()
        task.notified = true
        saveTasks()
      }
    })
  }, 1000)
}

// 辅助方法
const formatTime = (time) => {
  return time ? dayjs(time).format('YYYY年MM月DD日 HH时mm分ss秒') : ''
}

const isExpired = (task) => {
  return task.dueTime && dayjs(task.dueTime).isBefore(dayjs())
}

// 排序逻辑（重要修复）
const sortedTasks = computed(() => {
  return [...tasks].sort((a, b) => {
    // 状态排序：未完成 > 已过期 > 已完成
    const statusOrder = {
      'active': 0,
      'expired': 1,
      'completed': 2
    }

    const getStatus = (task) => {
      if (task.completed) return 'completed'
      if (isExpired(task)) return 'expired'
      return 'active'
    }

    const aStatus = getStatus(a)
    const bStatus = getStatus(b)

    if (aStatus !== bStatus) return statusOrder[aStatus] - statusOrder[bStatus]
    // 优先级排序：高 > 中 > 低
    if (a.priority !== b.priority) return b.priority - a.priority
    // 创建时间排序：新 > 旧
    return b.createTime - a.createTime
  })
})

// 任务操作
const toggleComplete = (task) => {
  task.completed = !task.completed
  if (!task.completed) task.notified = false
  saveTasks()
}

const deleteTask = (id) => {
  const index = tasks.findIndex(t => t.id === id)
  tasks.splice(index, 1)
  saveTasks()
}

// 表单操作
const openEdit = (task) => {
  Object.assign(form, {
    content: task.content,
    dueTime: task.dueTime,
    priority: task.priority
  })
  currentEditId.value = task.id
  isEditing.value = true
  dialogVisible.value = true
}

const handleConfirm = () => {
  if (!form.content.trim()) {
    return ElNotification.error('任务内容不能为空')
  }

  if (isEditing.value) {
    const index = tasks.findIndex(t => t.id === currentEditId.value)
    tasks[index] = {
      ...tasks[index],
      ...form
    }
  } else {
    tasks.unshift({
      id: Date.now(),
      createTime: Date.now(),
      completed: false,
      notified: false,
      ...form
    })
  }
  
  saveTasks()
  dialogVisible.value = false
  resetForm()
}

// 其他工具方法
const disabledDate = (time) => {
  return time.getTime() < Date.now() - 86400000
}

const saveTasks = () => {
  localStorage.setItem('fantasy-task', JSON.stringify(tasks))
}

const resetForm = () => {
  form.content = ''
  form.dueTime = null
  form.priority = '2'
  isEditing.value = false
  currentEditId.value = null
}

const showDialog = () => {
  dialogVisible.value = true
}
</script>



<template>
    <div class="task-container">
        <div style="margin-bottom: 20px; width: 100%; height: 40px;">
            <el-alert title="温馨提示：我的任务会在一次登录周期内进行保存，
            你的登录信息过期后重新登录并不会影响到你的待办信息，但是如果您主动注销了当前账号的登录，那么当前待办信息会被连带删除，当然，这是对于同一个浏览器来说" type="info" effect="dark" />
        </div>
      <!-- 添加任务按钮 -->
      <div class="text-center mb-8">
        <el-button 
          type="primary" 
          @click="showDialog"
          class="animate__animated animate__pulse animate__infinite"
        >
          + 添加新任务
        </el-button>
      </div>
  
      <!-- 任务列表 -->
      <transition-group 
        name="task-list"
        tag="div"
        class="task-list"
      >
        <div 
          v-for="task in sortedTasks"
          :key="task.id"
          class="task-item"
          :class="[
            `priority-${task.priority}`,
            { 'completed': task.completed, 'expired': isExpired(task) }
          ]"
        >
          <div class="task-content">
            <div class="flex items-center justify-between">
              <div class="flex-1">
                <div class="task-header">
                  <div class="task-title" :class="{ 'completed-text': task.completed }">
                    {{ task.content }}
                    <span v-if="isExpired(task)" class="expired-tag">已过期</span>
                  </div>
                  <div class="task-time" v-if="task.dueTime">
                    {{ formatTime(task.dueTime) }}
                  </div>
                </div>
              </div>
              
              <div class="task-actions">
                <el-button 
                  v-if="!task.completed && !isExpired(task)"
                  type="success" 
                  circle 
                  @click="toggleComplete(task)"
                >
                  <el-icon><Select /></el-icon>
                </el-button>
  
                <el-popover
                  placement="bottom-end"
                  trigger="click"
                >
                  <template #reference>
                    <el-button 
                      circle 
                      class="ml-2"
                    >
                      <el-icon><MoreFilled /></el-icon>
                    </el-button>
                  </template>
                  <!--没过期的才能编辑，过期的只能删除-->
                  <div class="action-menu">
                    <div @click="openEdit(task)"  v-if="!isExpired">
                      <el-icon><Edit /></el-icon> 编辑
                    </div>
                    <div @click="deleteTask(task.id)">
                      <el-icon><Delete /></el-icon> 删除
                    </div>
                  </div>
                </el-popover>
              </div>
            </div>
          </div>
        </div>
      </transition-group>
  
      <!-- 弹窗部分 -->
      <el-dialog 
        v-model="dialogVisible" 
        :title="isEditing ? '编辑任务' : '新建任务'" 
        width="500px"
      >
        <el-form :model="form" label-position="top">
          <el-form-item label="任务内容" required>
            <el-input v-model="form.content" autocomplete="off" />
          </el-form-item>
          <el-form-item label="截止时间">
            <el-date-picker
              v-model="form.dueTime"
              type="datetime"
              placeholder="选择截止时间（可选）"
              :disabled-date="disabledDate"
              value-format="YYYY-MM-DD HH:mm:ss"
            />
          </el-form-item>
          <el-form-item label="优先级">
            <el-select v-model="form.priority" placeholder="请选择">
              <el-option label="高" value="3" />
              <el-option label="中" value="2" />
              <el-option label="低" value="1" />
            </el-select>
          </el-form-item>
        </el-form>
        <template #footer>
          <el-button @click="dialogVisible = false">取消</el-button>
          <el-button type="primary" @click="handleConfirm">
            确认
          </el-button>
        </template>
      </el-dialog>
  
      <!-- <audio ref="alertSound" :src="alertVideo" /> -->
    </div>
  </template>
  
  
  <style scoped>
  * {
    user-select: none;
  }
  .task-container {
    height: 92vh;
    padding: 2rem 3rem;
    overflow-y: auto;
    background: #f8fafc;
  }
  
  .task-list {
    max-width: 760px;
    margin: 0 auto;
  }
  
  .task-item {
    position: relative;
    background: white;
    margin-bottom: 1rem;
    padding: 1.5rem;
    border-radius: 8px;
    transition: all 0.3s;
    box-shadow: 0 1px 3px rgba(0,0,0,0.05);
    border-left: 4px solid transparent;
  
    /* 优先级指示 */
    &.priority-3 { border-color: #ff4d4f; }
    &.priority-2 { border-color: #ffd666; }
    &.priority-1 { border-color: #69c0ff; }
  
    /* 状态分隔 */
    &:not(:last-child):not(.completed):not(.expired) {
      border-bottom: 1px solid #eee;
      padding-bottom: 1.5rem;
      margin-bottom: 1.5rem;
    }
  
    /* 过期状态 */
    &.expired {
      background: rgba(245,108,108,0.05);
      border-color: #f56c6c;
      
      .task-title {
        color: #f56c6c;
      }
    }
  
    /* 完成状态 */
    &.completed {
      background: #f8f9fa;
      border-color: #e4e7ed;
      
      .task-title {
        text-decoration: line-through;
        color: #909399;
      }
      .task-time {
        color: #c0c4cc;
      }
    }
  
    &:hover {
      transform: translateX(10px);
      box-shadow: 0 2px 6px rgba(0,0,0,0.1);
    }
  }
  
  .task-header {
    border-left: 3px solid transparent;
    padding-left: 1rem;
  }
  
  .task-title {
    font-size: 1.1rem;
    font-weight: 500;
    margin-bottom: 4px;
    
    .expired-tag {
      font-size: 0.8rem;
      background: #f56c6c;
      color: white;
      padding: 2px 6px;
      border-radius: 4px;
      margin-left: 8px;
    }
  }
  
  .task-time {
    font-size: 0.9rem;
    color: #666;
  }
  
  .task-actions {
    display: flex;
    align-items: center;
    margin-left: 1rem;
  }
  
  /* 修复操作按钮问题 */
  .el-popover__reference-wrapper {
    display: inline-block;
  }
  
  /* 动画效果 */
  .task-list-enter-active {
    transition: all 0.5s ease;
    animation: task-enter 0.5s;
  }
  
  .task-list-leave-active {
    transition: all 0.5s ease;
    position: absolute;
  }
  
  .task-list-enter-from,
  .task-list-leave-to {
    opacity: 0;
    transform: translateX(30px);
  }
  
  @keyframes task-enter {
    from {
      opacity: 0;
      transform: translateY(-20px);
    }
    to {
      opacity: 1;
      transform: translateY(0);
    }
  }
  
  .action-menu div {
    padding: 8px 16px;
    cursor: pointer;
    transition: background 0.2s;
    
    &:hover {
      background: #f5f5f5;
    }
    
    .el-icon {
      margin-right: 8px;
    }
  }
  </style>