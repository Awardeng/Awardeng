package com.sky.mapper;


import com.sky.entity.LiveRoom;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface LiveRoomMapper {


    //创建直播s
    @Insert("INSERT INTO live_rooms (room_name, creator, status, created_at) " +
            "VALUES (#{roomName}, #{creator}, #{status}, #{createdAt})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    void insert(LiveRoom room);


    //更新直播状态
    @Update("UPDATE live_rooms SET status = #{status} WHERE id = #{id}")
    void updateStatus(@Param("id") Long id, @Param("status") String status);

    //查询直播列表
    @Select("SELECT * FROM live_rooms WHERE status = #{status}")
    List<LiveRoom> selectByStatus(String status);

    //根据id查询直播
    @Select("SELECT * FROM live_rooms WHERE id = #{id}")
    LiveRoom selectById(Long roomId);
}
