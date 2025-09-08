import { defineStore } from "pinia";
import { ref } from 'vue'
export const useShoppingcartStore = defineStore('user-shoppingcart', () => {
    const shoppingcart = ref([])
    const setShoppingcart = (data) => {
        shoppingcart.value = data
    } 
    return{
        shoppingcart,
        setShoppingcart
    }
}, { persist: true })