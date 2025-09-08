// import './assets/main.css'
import ElementPlus from 'element-plus'
import zhCn from 'element-plus/es/locale/lang/zh-cn'
import { createApp } from 'vue'
// import { createPinia } from 'pinia'
import pinia from '@/stores'
import App from './App.vue'
import router from './router'
import '@fortawesome/fontawesome-free/css/all.css'; // 引入 Font Awesome 样式

// 配置markdown编辑器的链接打开为blank,官方插件
import { config } from 'md-editor-v3';
import LinkAttr from 'markdown-it-link-attributes';
config({
  markdownItPlugins(plugins) {
    return [
      ...plugins,
      {
        type: 'linkAttr',
        plugin: LinkAttr,
        options: {
          matcher(href) {
            // 如果使用了markdown-it-anchor
            // 应该忽略标题头部的锚点链接
            return !href.startsWith('#');
          },
          attrs: {
            target: '_blank',
          },
        },
      },
    ];
  },
});

const app = createApp(App)

// app.use(createPinia())
app.use(pinia)
app.use(router)
app.use(ElementPlus, {
    locale: zhCn,
  })

app.mount('#app')
