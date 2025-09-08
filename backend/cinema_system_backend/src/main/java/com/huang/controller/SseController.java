package com.huang.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.context.ApplicationListener;
import org.springframework.context.event.ContextClosedEvent;
import org.springframework.http.MediaType;
import org.springframework.http.codec.ServerSentEvent;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Sinks;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@RestController
@RequestMapping("/sse")
@Slf4j
public class SseController implements ApplicationListener<ContextClosedEvent> {

    // 存储客户端通知的用户
    private final Map<String, Sinks.Many<ServerSentEvent<String>>> clientSinks = new ConcurrentHashMap<>();
    // 存储管理端需要通知的人
    private final Map<String, Sinks.Many<ServerSentEvent<String>>> empSinks = new ConcurrentHashMap<>();

    /**
     * 客户端通知审核通过消息的连接
     */
    @GetMapping(path = "/{clientId}", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<ServerSentEvent<String>> streamEvents(@PathVariable String clientId) {
        log.warn("SSE建立连接，clientId -> {}", clientId);
        Sinks.Many<ServerSentEvent<String>> sink = Sinks.many().multicast().onBackpressureBuffer();
        clientSinks.put(clientId, sink);
        return sink.asFlux();
    }

    /**
     * 管理端通知影厅管理员有待接单消息的连接
     */
    @GetMapping(path = "/admin/check/{empId}", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<ServerSentEvent<String>> checkOrderMessage(@PathVariable String empId) {
        log.warn("影厅管理员建立审核通知SSE, empId -> {}", empId);
        Sinks.Many<ServerSentEvent<String>> objectMany = Sinks.many().multicast().onBackpressureBuffer();
        empSinks.put(empId, objectMany);
        return objectMany.asFlux();
    }


    /**
     * 向客户端发送消息的方法
     */
    public void sendMessageToClient(String clientId, String message) {
        Sinks.Many<ServerSentEvent<String>> sink = clientSinks.get(clientId);
        if (sink != null) {
            sink.tryEmitNext(ServerSentEvent.<String>builder().data(message).build());
        }
    }

    /**
     * 向管理端发送消息的方法
     */
    public void sendMsgToEmp(String empId, String msg) {
        Sinks.Many<ServerSentEvent<String>> sink = empSinks.get(empId);
        if(sink != null) {
            sink.tryEmitNext(ServerSentEvent.<String>builder().data(msg).build());
        }
    }

    /**
     * 处理服务器关闭后，释放资源断开连接的操作，如果不进行如下操作，会导致服务器开关机缓慢，因为前端会尝试重连，
     * 导致有请求发送到服务器，而springBoot项目默认配置了tomcat的优雅关闭，需要完成正在进行的请求后才会关闭
     * 不处理还会有资源泄露的风险
     * 实现的是ApplicationListener接口中的方法，监听应用程序关闭，在关闭之前，执行如下操作
     */
    @Override
    public void onApplicationEvent(ContextClosedEvent event) {
        log.info("application closing，sse disconnection");
        // 清理客户端连接
        for (Map.Entry<String, Sinks.Many<ServerSentEvent<String>>> entry : clientSinks.entrySet()) {
            Sinks.Many<ServerSentEvent<String>> sink = entry.getValue();
            sink.tryEmitComplete();
        }
        clientSinks.clear();

        // 清理管理端连接
        for (Map.Entry<String, Sinks.Many<ServerSentEvent<String>>> entry : empSinks.entrySet()) {
            Sinks.Many<ServerSentEvent<String>> sink = entry.getValue();
            sink.tryEmitComplete();
        }
        empSinks.clear();
        log.info("sse clear finished");
    }
}
