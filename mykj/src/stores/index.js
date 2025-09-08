import { createPinia } from 'pinia'
import piniaPluginPersistedstate from 'pinia-plugin-persistedstate'
const pinia = createPinia()
pinia.use(piniaPluginPersistedstate)
export default pinia
// 导出数据
export * from '@/stores/modules/userStore.js'
export * from '@/stores/modules/tokenStore.js'
export * from '@/stores/modules/globalFlag.js'
export * from '@/stores/modules/shoppingcart.js'
export * from '@/stores/modules/userMessage.js'
export * from '@/stores/modules/audioStore.js'
export * from '@/stores/modules/topicStore.js'
