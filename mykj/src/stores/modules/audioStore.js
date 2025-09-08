// stores/audioStore.js
import { defineStore } from 'pinia';

export const useAudioStore = defineStore('audio', {
  state: () => ({
    audio: new Audio(),
    isPlaying: false,
    currentSrc: ''
  }),
  actions: {
    async play(src) {
      if (src && this.currentSrc !== src) {
        this.audio.src = src;
        this.currentSrc = src;
        await this.audio.load();
      }
      await this.audio.play();
      this.isPlaying = true;
    },
    pause() {
      this.audio.pause();
      this.isPlaying = false;
    },
    toggle() {
      this.isPlaying ? this.pause() : this.play();
    }
  },
  // 监听音频事件
  onMounted() {
    this.audio.addEventListener('ended', () => {
      this.isPlaying = false;
    });
  }
});