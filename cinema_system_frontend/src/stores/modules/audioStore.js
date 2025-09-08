// src/stores/audioStore.js
import { defineStore } from 'pinia'
// import alertVideo from '@/assets/audio/机场提示音.mp3'
import alertVideo from '@/assets/audio/定时器.mp3'
export const useAudioStore = defineStore('admin-audio', {
  state: () => ({
    audioElement: null,
    isAudioReady: false
  }),
  actions: {
    initializeAudio() {
      if (!this.audioElement) {
        // 创建隐藏的audio元素
        // this.audioElement = new Audio('/notification.mp3')
        this.audioElement = new Audio(alertVideo)
        this.audioElement.preload = 'auto'
        
        // 通过用户交互初始化音频（解决浏览器自动播放限制）
        const initOnInteraction = () => {
          this.audioElement.play().then(() => {
            this.audioElement.pause()
            this.isAudioReady = true
          }).catch(() => {
            this.isAudioReady = false
          })
          document.removeEventListener('click', initOnInteraction)
        }
        
        document.addEventListener('click', initOnInteraction)
      }
    },
    async playNotification() {
      if (!this.isAudioReady) {
        console.warn('音频尚未准备好，需要用户交互初始化')
        return
      }
      
      try {
        this.audioElement.currentTime = 0
        await this.audioElement.play()
      } catch (error) {
        console.error('播放失败:', error)
      }
    }
  }
})