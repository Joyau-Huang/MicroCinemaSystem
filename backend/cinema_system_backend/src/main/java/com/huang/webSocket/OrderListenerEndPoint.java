package com.huang.webSocket;

import com.huang.entity.vo.ListenerOrdersMapVo;
import com.huang.service.EmployeeService;
import com.huang.service.UserService;
import jakarta.websocket.OnOpen;
import jakarta.websocket.Session;
import jakarta.websocket.server.PathParam;
import jakarta.websocket.server.ServerEndpoint;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * 听单的webSocket,已失败，问题：注入不进service,连接难以控制
 */
@Slf4j
@Component
@ServerEndpoint("/listenerOrder/{role}/{id}")
public class OrderListenerEndPoint {
    @Autowired
    private EmployeeService empService;
    @Autowired
    private UserService userService;
    private static Map<ListenerOrdersMapVo, Session> onlinePeoples = new ConcurrentHashMap<>();
    @OnOpen
    public void onOpen(Session wsSession, @PathParam("role") Byte role, @PathParam("id") Integer id) {
        ListenerOrdersMapVo lov = new ListenerOrdersMapVo();
        lov.setRole(role);
        lov.setId(id);
        String name = null;
        if(role == 2){
            // 影厅管理员
            name = empService.getNameById(id);
        }else {
            // role为0，用户
            name = userService.getNameById(id);
        }
        lov.setName(name);
        onlinePeoples.put(lov, wsSession);
        log.warn("onOpen执行完毕，当前用户集合 -> {}", onlinePeoples);
    }
}
