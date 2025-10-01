package com.sky.service;


import com.sky.entity.Viewer;

public interface ViewerService {

    Viewer joinRoom(Long roomId, String viewerName);



    void leaveRoom(Long roomId, String viewerName);

    //实时更新观看直播人数
    void broadcastCount(Long roomId);

    //获取观看者列表
    void getViewersInfo(Long roomId);

}
