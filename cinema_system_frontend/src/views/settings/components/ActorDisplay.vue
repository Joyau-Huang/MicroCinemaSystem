<template>
    <div class="actor-container">
      <div 
        v-for="item in items" 
        :key="item.id"
        class="actor-item"
      >
        <div class="content">
          <span>{{ item.actor }}</span>
          <div 
            class="delete-btn"
            @click.stop="handleDelete(item.id)"
          >
            删除
          </div>
        </div>
      </div>
    </div>
  </template>
  
  <script setup>
  defineProps({
    items: {
      type: Array,
      required: true
    }
  })
  
  const emit = defineEmits(['delete'])
  
  const handleDelete = (id) => {
    emit('delete', id)
  }
  </script>
  
  <style scoped>
  .actor-container {
    width: 100%;
    max-width: 600px;
    margin: 0 auto;
    padding: 16px;
  }
  
  .actor-item {
    margin: 12px 0;
    border-radius: 12px;
    background: #f8f9fa;
    box-shadow: 0 2px 12px rgba(0, 0, 0, 0.08);
    transition: transform 0.2s ease;
  }
  
  .actor-item:hover {
    transform: translateY(-2px);
  }
  
  .content {
    display: flex;
    justify-content: space-between;
    align-items: center;
    padding: 18px 24px;
    background: #ffffff;
    min-height: 56px;
    border-radius: 12px;
    box-shadow: 0 2px 6px rgba(0, 0, 0, 0.05);
  }
  
  .delete-btn {
    padding: 8px 16px;
    background: #ff6b6b;
    color: white;
    border-radius: 6px;
    font-weight: 500;
    cursor: pointer;
    transition: all 0.25s ease;
  }
  
  .delete-btn:hover {
    background: #ff5252;
    transform: scale(1.05);
  }
  
  @media (max-width: 480px) {
    .content {
      padding: 14px 20px;
      font-size: 15px;
    }
    
    .delete-btn {
      padding: 6px 12px;
      font-size: 14px;
    }
  }
  </style>