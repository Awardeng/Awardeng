package com.sky.service.impl;


import com.sky.entity.LiveRoom;
import com.sky.entity.Viewer;
import com.sky.mapper.LiveRoomMapper;
import com.sky.mapper.ViewerMapper;
import com.sky.service.LiveService;
import com.sky.vo.RoomListVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;



@Service
public class LiveServiceImpl implements LiveService {

    @Autowired
    private LiveRoomMapper liveRoomMapper;

    @Autowired
    private SimpMessagingTemplate messagingTemplate;

    @Autowired
    private ViewerMapper viewerMapper;

    @Autowired
    private LiveRoom liveroom;

    @Autowired
    private Viewer viewer;

    public LiveServiceImpl() {
    }

    //创建直播
    @Override
    public LiveRoom createRoom(String roomName, String creator) {

        liveroom.setRoomName(roomName);
        liveroom.setCreator(creator);
        liveroom.setStatus("ended");
        liveroom.setCreatedAt(LocalDateTime.now());
        liveRoomMapper.insert(liveroom);
        return liveroom;
    }

    //开始直播
    @Override
    public LiveRoom startLive(Long roomId) {
        liveRoomMapper.updateStatus(roomId, "start"); // 确保更新状态
        return liveRoomMapper.selectById(roomId);
    }

    //获取单个直播间信息
    @Override
    public LiveRoom getRoom(Long roomId) {
        return liveRoomMapper.selectById(roomId);
    }

    //结束直播
    @Override
    public LiveRoom endLive(Long roomId) {
        // 清理观众数据
        viewerMapper.deleteByRoomId(roomId);
        System.out.println("结束直播间的id" + roomId);

        liveRoomMapper.updateStatus(roomId, "ended"); // 确保更新状态

        // 从数据库中获取更新后的 LiveRoom 对象
        LiveRoom updatedRoom = liveRoomMapper.selectById(roomId);

        // 打印直播间状态
        System.out.println("直播间状态: " + updatedRoom.getStatus());

        // 广播直播间关闭事件
        messagingTemplate.convertAndSend(
                "/topic/room/" + roomId + "/closed",
                Collections.singletonMap("type", "ROOM_CLOSED")

        );

        // 从数据库中获取更新后的 LiveRoom 对象
        System.out.println("跳转到endlive方法");

        return updatedRoom;
    }

    //获取直播列表
    @Override
    public List<RoomListVO> getActiveRooms(){
        List<LiveRoom> rooms = liveRoomMapper.selectByStatus("start");
        List<RoomListVO> roomDTOs = new ArrayList<>();

        for (LiveRoom room : rooms) {
            RoomListVO roomDTO = new RoomListVO();
            roomDTO.setId(room.getId());
            roomDTO.setRoomName(room.getRoomName());
            roomDTO.setCreator(room.getCreator());
            roomDTO.setStatus(room.getStatus());

            // 计算观众人数
            Integer viewerCount = viewerMapper.countByRoomId(room.getId());
            roomDTO.setViewerCount(viewerCount);

            roomDTOs.add(roomDTO);
        }
        messagingTemplate.convertAndSend("/topic/roomList", roomDTOs);
        return roomDTOs;
    }


    //获取观看人数
    @Override
    public Integer getViewers(Long roomId) {
        return viewerMapper.countByRoomId(roomId);
    }
}
