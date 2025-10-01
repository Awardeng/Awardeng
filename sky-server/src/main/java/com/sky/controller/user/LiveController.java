package com.sky.controller.user;


import com.sky.entity.LiveRoom;
import com.sky.entity.Viewer;
import com.sky.result.Result;
import com.sky.service.LiveService;
import com.sky.service.ViewerService;
import com.sky.vo.RoomListVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@CrossOrigin
@RestController
@RequestMapping("api/video/live")
public class LiveController {

    @Autowired
    private LiveService liveService;

    @Autowired
    private ViewerService viewerService;

    @Autowired
    private SimpMessagingTemplate messagingTemplate;
//    @Autowired
//    private SignalingCacheService signalingCache;

    //创建直播
    @PostMapping("/create")
    public Result<LiveRoom> createRoom(@RequestBody Map<String, String> requestBody) {
        String roomName = requestBody.get("name");
        String creator = requestBody.get("username");
        LiveRoom room = liveService.createRoom(roomName, creator);
        System.out.println("创建直播间请求：" + requestBody);
        System.out.println(Result.success(room));
        return Result.success(room);
    }

//    //开始直播
//    @PostMapping("/{roomId}/start")
//    public Result<LiveRoom> startLive(@PathVariable Long roomId) {
//        LiveRoom liveRoom = liveService.startLive(roomId);
//        System.out.println(liveRoom.getId());
//        return Result.success(liveRoom);
//    }


    //结束直播
    @PostMapping("/{roomId}/end")
    public Result<LiveRoom> endLive(@PathVariable Long roomId) {
        LiveRoom liveRoom = liveService.endLive(roomId);
        return Result.success(liveRoom);
    }

    //获取直播列表
    @GetMapping("/active")
    public Result<List<RoomListVO>> getActiveRooms() {
        List<RoomListVO> liveRoomList = liveService.getActiveRooms();
        System.out.println("获取直播列表" + liveRoomList);
        messagingTemplate.convertAndSend("/topic/roomList", liveRoomList);
        return Result.success(liveRoomList);
    }

    //加入直播
    @PostMapping("/{roomId}/join")
    public Result<Viewer> joinRoom(@PathVariable Long roomId,
                           @RequestBody Map<String, String> request) {
        System.out.println(request);
        // 验证房间状态
        LiveRoom room = liveService.getRoom(roomId);
        if(!"start".equals(room.getStatus())){
            return Result.error("直播已结束");
        }

        System.out.println("roomId:" + roomId);
        System.out.println("viewerName:" + request.get("viewerName"));

        // 处理观众加入
        Viewer viewer = viewerService.joinRoom(roomId, request.get("viewerName"));
        System.out.println(viewer);
        return Result.success(viewer);
    }

    @PostMapping("/{roomId}/leave")
    public Result<Void> leaveRoom(@PathVariable Long roomId,
                            @RequestBody Map<String, String> request) {
        // 处理观众离开
        viewerService.leaveRoom(roomId, request.get("viewerName"));
        return Result.success();
    }



//    @PostMapping("/{roomId}/cache/offer")
//    public Result cacheOffer(
//            @PathVariable Long roomId,
//            @RequestBody Map<String, String> request
//    ) {
//        signalingCache.cacheOffer(roomId, request.get("offer"));
//        return Result.success();
//    }

//    @PostMapping("/{roomId}/cache/ice")
//    public Result cacheIceCandidate(
//            @PathVariable Long roomId,
//            @RequestBody Map<String, String> request
//    ) {
//        signalingCache.cacheIceCandidate(roomId, request.get("candidate"));
//        return Result.success();
//    }

//    //获取观看人数
//    @GetMapping("/{roomId}/viewers")
//    public Result getViewers(@PathVariable Long roomId) {
//        Integer viewerCount = liveService.getViewers(roomId);
//        return Result.success(viewerCount);
//    }

//    //获取观看者信息
//    @GetMapping("/{roomId}/viewers/info")
//    public Result getViewersInfo(@PathVariable Long roomId) {
//        List<Viewer> viewers = liveService.getViewersInfo(roomId);
//        return Result.success(viewers);
//    }


}
