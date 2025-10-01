package com.sky.mapper;


import com.sky.entity.Viewer;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface ViewerMapper {


    //创建观看者信息
    @Insert("INSERT INTO viewers (room_id, nick_name, joined_at) " +
            "VALUES (#{roomId}, #{nickName}, #{joinedAt})")
    void insert(Viewer viewer);

    //删除观看者信息
    @Delete("DELETE FROM viewers WHERE room_id = #{roomId} AND nick_name = #{viewerName}")
    Integer deleteByRoomAndName(@Param("roomId") Long roomId, @Param("viewerName") String viewerName);


    //根据房间ID查询观看者信息
    @Select("SELECT * FROM viewers WHERE room_id = #{roomId}")
    List<Viewer> selectByRoomId(Long roomId);


    //根据房间ID查询观看者数量
    @Select("SELECT COUNT(*) FROM viewers WHERE room_id = #{roomId}")
    Integer countByRoomId(Long roomId);

    //根据房间id，删除所有观看者信息
    @Delete("DELETE FROM viewers WHERE room_id = #{roomId}")
    void deleteByRoomId(Long roomId);

    //根据房间名和用户名查询观看者信息
    @Select("SELECT * FROM viewers WHERE room_id = #{roomId} AND nick_name = #{viewerName}")
    Viewer selectByRoomAndName(@Param("roomId") Long roomId, @Param("viewerName") String viewerName);


}