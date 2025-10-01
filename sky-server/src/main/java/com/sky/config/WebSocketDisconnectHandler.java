package com.sky.config;


import com.sky.service.LiveService;
import com.sky.service.ViewerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.event.EventListener;
import org.springframework.messaging.simp.stomp.StompHeaderAccessor;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.messaging.SessionDisconnectEvent;

@Component
public class WebSocketDisconnectHandler {

    @Autowired
    private ViewerService viewerService;

    @Autowired
    private LiveService liveService;

    @EventListener
    public void handleDisconnect(SessionDisconnectEvent event) {
        StompHeaderAccessor accessor = StompHeaderAccessor.wrap(event.getMessage());
        Long roomId = (Long) accessor.getSessionAttributes().get("roomId");
        String username = (String) accessor.getSessionAttributes().get("username");
        String role = (String) accessor.getSessionAttributes().get("role");
        System.out.println("连接信息" + accessor);
        System.out.println("房间id: roomId=" + roomId);

        if (roomId != null && username != null) {
            if ("viewer".equals(role)) {
                System.out.println("即将调用leaveRoom：" + roomId);
                viewerService.leaveRoom(roomId, username);
                viewerService.broadcastCount(roomId);
                viewerService.getViewersInfo(roomId);
                liveService.getActiveRooms();
                System.out.println("观众离开直播");
            }
        }else if("anchor".equals(role)){
            // 如果 role 不是 viewer 或者 role 为 null，则认为是主播
            System.out.println("即将调用endlive：" + roomId);
            liveService.endLive(roomId);

            viewerService.broadcastCount(roomId);
            viewerService.getViewersInfo(roomId);
            liveService.getActiveRooms();
            System.out.println("主播关闭直播");
        }
    }
}
