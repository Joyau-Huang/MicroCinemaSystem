// 影厅管理员待审核顶单通知
let eventSource;


// 建立sse连接并进行监听的方法
export const connectToSse = (empId) => {
    eventSource = new EventSource(`/api/sse/admin/check/${empId}`)  // 请求建立连接
    console.log('请求建立管理端听单连接');
    
    // 监听消息
    eventSource.onmessage = (event) => {
        let msg = event.data
        console.log('sse监听到后台消息 -> ', msg);
        const eventName = 'sse-msg-check'
        // 注意，传递参数时，无论传递什么，都需要写在一个对象的detail属性中，否则使用时会导致参数无法被正常接收
        const customEvent = new CustomEvent(eventName, { detail: { msg: msg }})
        window.dispatchEvent(customEvent)
    }
    // 处理错误情况
    eventSource.onerror = (error) => {
        console.log('sse连接出错 ', error);
        eventSource.close()
    }
}

// 主动关闭连接的方法
export const disconnectFromSse = () => {
    if(eventSource) {
        eventSource.close()
        eventSource = null
        console.log('听单连接已关闭');
    }
}