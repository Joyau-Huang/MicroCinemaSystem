<script setup>
import { ref, onMounted } from 'vue'
// import { defineProps, defineEmits } from 'vue'
const props = defineProps({
    isDisabled: {
        type: Boolean
    }
})
const model = defineModel()  // 新语法
import { getAllPartnerService } from '@/api/movieService';
const partnerList = ref([])
// 发送请求，获取所有类型数据
onMounted(async() => {
    const res = await getAllPartnerService()
    if(res.code === 0) {
        partnerList.value = res.data
    }
})
</script>

<template>
    <div>
        <el-select v-model="model" placeholder="" :disabled="isDisabled" clearable>
            <el-option v-for="item in partnerList" :key="item.id" :label="item.name" :value="item.id" />
        </el-select>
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