package com.sky.service;



import com.sky.entity.LiveRoom;
import com.sky.vo.RoomListVO;

import java.util.List;

public interface LiveService {

    LiveRoom createRoom(String roomName, String creator);

    LiveRoom endLive(Long roomId);



    List<RoomListVO> getActiveRooms();

    Integer getViewers(Long roomId);



    LiveRoom startLive(Long roomId);

    LiveRoom getRoom(Long roomId);

}
