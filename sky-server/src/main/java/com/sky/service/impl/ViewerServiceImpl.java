package com.sky.service.impl;


import com.sky.entity.Viewer;
import com.sky.mapper.ViewerMapper;
import com.sky.service.LiveService;
import com.sky.service.ViewerService;
import com.sky.vo.RoomListVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ViewerServiceImpl implements ViewerService {

    @Autowired
    private ViewerMapper viewerMapper;

    @Autowired
    private Viewer viewer;

    @Autowired
    private SimpMessagingTemplate messagingTemplate;

    @Autowired
    private LiveService liveService;


    //
    @Override
    public Viewer joinRoom(Long roomId, String viewerName) {

        viewer.setRoomId(roomId);
        viewer.setNickName(viewerName);
        viewer.setJoinedAt(LocalDateTime.now());
        viewerMapper.insert(viewer);
        Viewer viewer1 = viewerMapper.selectByRoomAndName(roomId, viewerName);

        System.out.println(viewer1);
        Long id = viewer1.getId();
        System.out.println("id:" + id);


        return viewer1;

    }


    @Override
    public void leaveRoom(Long roomId, String viewerName) {
        viewerMapper.deleteByRoomAndName(roomId, viewerName);
        System.out.println("离开直播间" + roomId + "的观看者" + viewerName);

    }

    @Override
    //实时更新观看直播人数
    public void broadcastCount(Long roomId) {
        int count = viewerMapper.countByRoomId(roomId);
        messagingTemplate.convertAndSend("/topic/room/" + roomId + "/viewers", count);
        System.out.println("广播观看直播人数" + count);
    }

    @Override
    //获取观看者列表
    public void getViewersInfo(Long roomId) {

        List<Viewer> viewerList = viewerMapper.selectByRoomId(roomId);
        messagingTemplate.convertAndSend("/topic/room/" + roomId + "/viewer/list", viewerList);
        System.out.println("获取观看者列表" + viewerList);
    }



}

//    @Override
//    public Viewer joinRoom(Long roomId, String viewerName) {
//        Viewer viewer = new Viewer();
//        viewer.setRoomId(roomId);
//        viewer.setViewerName(viewerName);
//        viewer.setJoinedAt(LocalDateTime.now());
//        viewerMapper.insert(viewer);
//        Viewer viewer1 = viewerMapper.selectByRoomAndName(roomId, viewerName);
//        System.out.println("111: " + viewer1);
//        broadcastViewerList(roomId);
//        return viewer1;
//    }
//
//    @Override
//    public void broadcastViewerList(Long roomId) {
//        List<Viewer> viewers = viewerMapper.selectByRoomId(roomId);
//        messagingTemplate.convertAndSend(
//                "/topic/room/" + roomId + "/viewer/list",
//                viewers
//        );
//        messagingTemplate.convertAndSend(
//                "/topic/room/" + roomId + "/viewers",
//                viewers.size()
//        );
//    }
//
//}
