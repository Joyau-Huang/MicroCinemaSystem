<script setup>
import { ref, onMounted } from 'vue'
// import { defineProps, defineEmits } from 'vue'
// const emit = defineEmits(['update:modelValue'])
// const props = defineProps({
//     modelValue: {
//         type: String
//     }
// })
const props = defineProps({
    isDisabled: {
        type: Boolean
    }
})
const model = defineModel()  // 新语法
import { getAllTypeService } from '@/api/movieService';
const typeList = ref([])
// 发送请求，获取所有类型数据
onMounted(async () => {
    const res = await getAllTypeService()
    if (res.code === 0) {
        typeList.value = res.data
    }
})
</script>

<template>
    <div>
        <!-- 单选 -->
        <el-select v-model="model" placeholder="" :disabled="isDisabled" clearable>
            <el-option v-for="item in typeList" :key="item.id" :label="item.type" :value="item.id" />
        </el-select>
        <!-- 多选 -->
        <!-- <el-select v-model="model" multiple placeholder="" :disabled="isDisabled" clearable>
            <el-option v-for="item in typeList" :key="item.id" :label="item.type" :value="item.id" />
        </el-select> -->
    </div>
</template>

<style scoped>
/**elementPlus的输入框样式 */
.demo-form-inline .el-input {
    --el-input-width: 300px;
    /* --el-input-height: 40px; */
    --el-input-height: 40px;
    font-size: 16px;
}

.demo-form-inline .el-select {
    --el-select-width: 300px;
    --el-select-height: 40px;
    font-size: 16px;
}
</style>