let eventSource;

export const connectToSse = (clientId) => {
    // eventSource = new EventSource(`http://localhost:80/sse/${clientId}`);
    eventSource = new EventSource(`/api/sse/${clientId}`);  // 防止跨域，使用代理

    eventSource.onmessage = (event) => {
        // 触发全局事件
        console.log('sse,监听到后台消息:', event.data);  // 注意，这里可以使用data进行数据接收，但是后面监听事件的时候，下面两个代码只向事件暴露一个detail参数，所以不能使用data接收，而需要使用detail进行接收
        const eventName = 'sse-message-received';
        const customEvent = new CustomEvent(eventName, { detail: event.data });  // 感应到后端的消息就自定义一个事件，并且将消息放到事件参数中
        window.dispatchEvent(customEvent);
    };

    eventSource.onerror = (error) => {
        console.error('SSE 连接出错:', error);
        eventSource.close();
    };
};

export const disconnectFromSse = () => {
    if (eventSource) {
        eventSource.close();
    }
};    