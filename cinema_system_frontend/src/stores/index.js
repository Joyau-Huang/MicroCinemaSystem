// 将main.js中关于pinia的配置放到此文件中，并导出pinia
import { createPinia } from 'pinia'
import piniaPluginPersistedstate from 'pinia-plugin-persistedstate'
const pinia = createPinia()
pinia.use(piniaPluginPersistedstate)
export default pinia

// 按需导出store
export * from '@/stores/modules/tokenStore.js'
export * from '@/stores/modules/userStore.js'
export * from '@/stores/modules/height.js'
export * from '@/stores/modules/chinaMapConfig.js'
export * from '@/stores/modules/ordersDataBox.js'
export * from '@/stores/modules/copyMovieInfo.js'
export * from '@/stores/modules/shortcutKeys.js'
export * from '@/stores/modules/audioStore'