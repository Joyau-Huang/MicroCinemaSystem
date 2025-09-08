<script setup>
import { ref, computed, watch, nextTick } from 'vue'
import { markdownUploadImgService } from '@/api/topic.js'
// 直接在子组件中进行评论或回复请求的发送
const isUploading = ref(false) // 新增上传状态
// 修复1：修改提交条件判断
const canSubmit = computed(() => {
    return hasContent.value && !isUploading.value
})


const props = defineProps({
    modelValue: String,
    imgUploadDisabled: Boolean,
    placeholder: {
        type: String,
        default: '发一条友善的评论'
    }
})

const emit = defineEmits(['update:modelValue', 'submit'])

// 新增方法：暴露聚焦能力
const focusEditor = () => {
    editorRef.value.focus()
    // 光标定位到内容末尾
    const range = document.createRange()
    const selection = window.getSelection()
    range.selectNodeContents(editorRef.value)
    range.collapse(false)
    selection.removeAllRanges()
    selection.addRange(range)
}

const editorRef = ref(null)
const fileInput = ref(null)

// 判断是否有有效内容
const hasContent = computed(() => {
    const cleanText = props.modelValue?.replace(/<[^>]+>/g, '') || ''
    return cleanText.trim().length > 0
})

// 内容同步逻辑
watch(() => props.modelValue, (newVal) => {
    if (newVal !== editorRef.value?.innerHTML) {
        editorRef.value.innerHTML = newVal
    }
})

const handleInput = () => {
    emit('update:modelValue', editorRef.value.innerHTML)
}

// 触发图片上传
const triggerImageUpload = () => {
    editorRef.value.focus() // 确保编辑器获得焦点
    fileInput.value.click()
}

// 处理图片上传
const handleImageUpload = async (e) => {
    const file = e.target.files[0]
    if (!file) return
    isUploading.value = true // 开始上传
    try {
        const tempImg = await insertTempImage(file)

        // 这里可以添加实际的上传逻辑
        const formData = new FormData()
        formData.append('file', file)

        /* 示例上传逻辑
        const { url } = await fetch('/api/upload', {
          method: 'POST',
          body: formData
        }).then(res => res.json())
        
        tempImg.src = url
        tempImg.classList.remove('uploading')
        */
        // 自定义文件上传到阿里云，返回Url,直接调用markdown上传文件的方法
        // 上传未完成时，禁用提交按钮
        const res = await markdownUploadImgService(formData)
        if (res.code === 0) {
            tempImg.src = res.data
            tempImg.classList.remove('uploading')
            isUploading.value = false  // 修改上传状态
            handleInput() // 强制同步内容
        }
    } catch (err) {
        tempImg?.remove()
        console.error('上传失败:', err)
    } finally {
        e.target.value = '' // 重置文件输入
    }
}

// 插入临时图片
const insertTempImage = (file) => {
    return new Promise((resolve) => {
        const reader = new FileReader()
        reader.onload = (e) => {
            const img = new Image()
            img.src = e.target.result
            img.classList.add('uploading')

            // 使用DOM操作直接插入
            const selection = window.getSelection()
            const range = selection.getRangeAt(0)
            range.insertNode(img)
            range.collapse(false)

            // 立即触发内容更新
            handleInput()
            resolve(img)
        }
        reader.readAsDataURL(file)
    })
}
// 光标位置插入元素
const insertAtCursor = (node) => {
    const selection = window.getSelection()
    // 处理空选区的情况
    if (!selection.rangeCount) {
        const range = document.createRange()
        range.selectNodeContents(editorRef.value)
        range.collapse(false)
        selection.addRange(range)
    }
    const range = selection.getRangeAt(0)
    // 处理换行问题
    if (range.startContainer !== editorRef.value) {
        const br = document.createElement('br')
        range.insertNode(br)
        range.setStartAfter(br)
    }
    range.insertNode(node)
    range.collapse(false)
    handleInput() // 强制更新内容
}

// 处理粘贴事件
const handlePaste = (e) => {
    e.preventDefault()
    const text = (e.clipboardData || window.clipboardData).getData('text')
    document.execCommand('insertText', false, text)
}

// 提交处理
const handleSubmit = async () => {
    if (hasContent.value) {
        emit('submit', props.modelValue)
    }
}

// 暴露方法给父组件
defineExpose({
    focusEditor
})
</script>

<template>
    <div class="bili-comment-box">
        <!-- 内容编辑区 -->
        <div ref="editorRef" class="comment-editor" contenteditable="true" :data-placeholder="placeholder"
            @input="handleInput" @paste="handlePaste"></div>

        <!-- 操作工具栏 -->
        <div class="action-bar">
            <div class="left-actions">
                <button class="image-btn" @click="triggerImageUpload" :disabled="imgUploadDisabled"
                    v-if="!imgUploadDisabled" type="button">
                    <svg class="icon" viewBox="0 0 24 24" style="fill: currentColor;">
                        <path
                            d="M19 5v14H5V5h14m0-2H5c-1.1 0-2 .9-2 2v14c0 1.1.9 2 2 2h14c1.1 0 2-.9 2-2V5c0-1.1-.9-2-2-2zm-4.86 8.86l-3 3.87L9 13.14 6 17h12l-3.86-5.14z" />
                    </svg>
                </button>
                <input type="file" ref="fileInput" accept="image/*" hidden @change="handleImageUpload">
            </div>
            <button class="submit-btn" :class="{ active: canSubmit }" @click="handleSubmit">
                发送
            </button>
        </div>
    </div>
</template>



<style scoped>
/* 新增上传中按钮状态 */
.submit-btn:disabled {
    background: #f6f7f8 !important;
    color: #9499a0 !important;
    cursor: not-allowed;
}

.bili-comment-box {
    border: 1px solid #e7e7e7;
    border-radius: 8px;
    background: #fff;
    box-shadow: 0 2px 4px rgba(0, 0, 0, 0.04);
    transition: border-color 0.2s;
}

.bili-comment-box:focus-within {
    border-color: #00aeec;
}

.comment-editor {
    min-height: 130px;
    max-height: 200px;
    padding: 12px 16px;
    overflow-y: auto;
    outline: none;
    font-size: 16px;
    line-height: 1.7;
    color: #18191c;
    caret-color: #00aeec;
}

.comment-editor[data-placeholder]:empty::before {
    content: attr(data-placeholder);
    color: #9499a0;
}

.action-bar {
    display: flex;
    justify-content: space-between;
    align-items: center;
    padding: 8px 16px;
    border-top: 1px solid #f0f0f0;
}

.image-btn {
    background: none;
    border: none;
    padding: 8px;
    cursor: pointer;
    color: #9499a0;
    transition: all 0.2s;
    display: flex;
    align-items: center;
    border-radius: 4px;
}

.image-btn:hover {
    background: #f0f0f0;
    color: #00aeec;
}

.image-btn .icon {
    width: 20px;
    height: 20px;
}

.submit-btn {
    background: #f6f7f8;
    color: #9499a0;
    border: none;
    border-radius: 4px;
    padding: 8px 16px;
    font-size: 14px;
    cursor: not-allowed;
    transition: all 0.2s;
}

.submit-btn.active {
    background: #00aeec;
    color: white;
    cursor: pointer;
}

.submit-btn.active:hover {
    background: #009fd6;
}

.comment-editor img {
    max-width: 160px;
    max-height: 160px;
    margin: 4px;
    border-radius: 4px;
    vertical-align: bottom;
    object-fit: cover;
    background: #f0f0f0;
}

.uploading {
    opacity: 0.8;
    position: relative;
    background: linear-gradient(90deg, #f0f0f0 25%, #e0e0e0 50%, #f0f0f0 75%);
    background-size: 400% 100%;
    animation: loading 1.5s infinite;
}

@keyframes loading {
    0% {
        background-position: 100% 50%;
    }

    100% {
        background-position: 0 50%;
    }
}
</style>