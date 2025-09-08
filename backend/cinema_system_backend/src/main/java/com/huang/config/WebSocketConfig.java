package com.huang.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.messaging.simp.config.MessageBrokerRegistry;
import org.springframework.web.socket.config.annotation.EnableWebSocketMessageBroker;
import org.springframework.web.socket.config.annotation.StompEndpointRegistry;
import org.springframework.web.socket.config.annotation.WebSocketMessageBrokerConfigurer;


@Configuration
// 启用WebSocket消息代理
// @EnableWebSocketMessageBroker
public class WebSocketConfig implements WebSocketMessageBrokerConfigurer {
    /**
     * 配置STOMP端点：
     * - /ws 是WebSocket连接的端点路径
     * - 允许跨域访问
     * - 启用SockJS备选方案
     */
    // @Override
    // public void registerStompEndpoints(StompEndpointRegistry registry) {
    //     registry.addEndpoint("/ws")
    //             .setAllowedOriginPatterns("*") // 允许所有来源（生产环境应限制）
    //             .withSockJS(); // 启用SockJS支持
    // }


    /**
     * 配置消息代理：
     * - 启用简单内存消息代理
     * - 设置应用程序目标前缀
     * - 设置用户目标前缀（用于点对点通信）
     */
    // @Override
    // public void configureMessageBroker(MessageBrokerRegistry registry) {
    //     registry.enableSimpleBroker("/queue", "/topic"); // 代理目的地前缀
    //     registry.setApplicationDestinationPrefixes("/app"); // 应用接收消息前缀
    //     registry.setUserDestinationPrefix("/user"); // 用户专属通道前缀
    // }
}
