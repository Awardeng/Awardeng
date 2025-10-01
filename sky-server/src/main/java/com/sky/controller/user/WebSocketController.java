package com.sky.controller.user;


import com.sky.entity.LiveRoom;
import com.sky.result.Result;
import com.sky.service.LiveService;
import com.sky.service.ViewerService;
import com.sky.sign.*;

import com.sky.vo.RoomListVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.handler.annotation.DestinationVariable;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.simp.SimpMessageHeaderAccessor;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@CrossOrigin
@Controller
public class WebSocketController {
    @Autowired
    private ViewerService viewerService;

    @Autowired
    private LiveService liveService;



    @Autowired
    private SimpMessagingTemplate messagingTemplate;

//    @Autowired
//    private SignalingCacheService signalingCache;

    @MessageMapping("/room/{roomId}/join")
    public void handleJoin(@DestinationVariable Long roomId,
                           @Payload JoinMessage message,
                           SimpMessageHeaderAccessor accessor
                           ) {
        String id = message.getUserid();
        String username = message.getUsername();
        // 将 id 和 username 存储到 SimpMessageHeaderAccessor 中
        accessor.getSessionAttributes().put("roomId", roomId);
        accessor.getSessionAttributes().put("username", username);
        accessor.getSessionAttributes().put("role", "viewer");

        messagingTemplate.convertAndSend("/topic/room/" + roomId + "/new", id);

        //实时更新观看直播人数
        viewerService.broadcastCount(roomId);

        //获取观看者列表
        viewerService.getViewersInfo(roomId);

        // 获取直播列表
        liveService.getActiveRooms();

        System.out.println("用户id: userId=" + id);

    }

    //开始直播
    @MessageMapping("/{roomId}/start")
    public void startLive(@DestinationVariable Long roomId,
                          SimpMessageHeaderAccessor accessor) {
        accessor.getSessionAttributes().put("roomId", roomId);
        accessor.getSessionAttributes().put("role", "anchor");
        LiveRoom liveRoom = liveService.startLive(roomId);
        System.out.println(liveRoom.getId());

        // 获取直播列表
        liveService.getActiveRooms();
        messagingTemplate.convertAndSend("/topic/room/" + roomId + "/start", liveRoom);
    }

    // 评论区互动
    @MessageMapping("/room/{roomId}/comment")
    public void comment(@Payload String comments, @DestinationVariable String roomId) {
        System.out.println("评论区互动" + comments);
        messagingTemplate.convertAndSend("/topic/room/" + roomId + "/comments", comments);
    }



//    //获取直播间状态
//    @MessageMapping("/room/{roomId}/status")
//    public void getRoomStatus(@DestinationVariable Long roomId) {
//        RoomListVO roomStatus = liveService.getRoom(roomId);
//        System.out.println("获取直播间状态" + roomStatus);
//        messagingTemplate.convertAndSend("/topic/room/" + roomId + "/status", roomStatus);
//    }

//
//    // 用户连接时触发信令推送
//    @MessageMapping("/room/{roomId}/ready")
//    public void handleUserReady(
//            @DestinationVariable Long roomId,
//            @Payload Long userId
//    ) {
//        // 1. 推送缓存的Offer到用户私有队列
//        String offer = signalingCache.getCachedOffer(roomId);
//        if (offer != null) {
//            messagingTemplate.convertAndSendToUser(
//                    String.valueOf(userId),
//                    "/queue/room/" + roomId + "/offer",
//                    offer
//            );
//
//        }
//
//        // 2. 推送缓存的ICE候选到用户私有队列
//        List<String> candidates = signalingCache.getCachedIceCandidates(roomId);
//        candidates.forEach(candidate ->
//                messagingTemplate.convertAndSendToUser(
//                        String.valueOf(userId),
//                        "/queue/room/" + roomId + "/ice",
//                        candidate
//                )
//        );
//        System.out.println("candidates:" + candidates);
//    }


    @MessageMapping("/room/{roomId}/offer")
    public void handleOffer(@Payload OfferMessage message, @DestinationVariable String roomId) {
        String userId = message.getUserid();
        Offer offer = message.getOffer();

        // 发送 Offer 到对应的用户
        messagingTemplate.convertAndSendToUser(userId, "/queue/room/" + roomId + "/offer", offer);
    }

    @MessageMapping("/room/{roomId}/answer")
    public void handleAnswer(@Payload AnswerMessage message, @DestinationVariable String roomId) {
        String userId = message.getUserid();
        Answer answer = message.getAnswer();

        // 发送 Answer 到对应的用户
        messagingTemplate.convertAndSend("/topic/room/" + roomId + "/answer", answer);
    }

    @MessageMapping("/room/{roomId}/ice")
    public void handleIceCandidate(@Payload IceCandidateMessage message, @DestinationVariable String roomId) {
        String userId = message.getUserid();
        IceCandidate candidate = message.getCandidate();
        System.out.println("candidate:" + candidate);
        System.out.println("userId:" + userId);
        // 发送 ICE 候选到对应的用户
        messagingTemplate.convertAndSendToUser(userId, "/queue/room/" + roomId + "/ice", candidate);
    }


//    @MessageMapping("/room/{roomId}/leave")
//    public void handleLeave(@DestinationVariable Long roomId,
//                            @Payload String username,
//                            SimpMessageHeaderAccessor accessor) {
//        accessor.getSessionAttributes().remove("roomId");
//        accessor.getSessionAttributes().remove("username");
//
//        // 广播更新
//        viewerService.broadcastCount(roomId);
//        viewerService.getViewersInfo(roomId);
//    }
//
//
//    @MessageMapping("/room/{roomId}/answer")
//    public void handleAnswer(@DestinationVariable Long roomId,
//                             @Payload String answer) {
//        messagingTemplate.convertAndSend(
//                "/topic/room/" + roomId + "/answer",
//                answer
//        );
//        System.out.println("answer:" + answer);
//    }
}

