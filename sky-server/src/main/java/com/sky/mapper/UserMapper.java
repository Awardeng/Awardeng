package com.sky.mapper;


import com.sky.dto.CollectionsAddDTO;
import com.sky.dto.VideoAddDTO;
import com.sky.entity.Collections;
import com.sky.entity.Type;
import com.sky.entity.Users;
import com.sky.vo.*;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface UserMapper {

    @Select("select * from users where username=#{username}")
    Users selectByUserName(String username);
    @Insert("insert into users(username,password,nick_name,status,area,create_time) values(#{username},#{password},#{nickName},true,#{area},now())")
    void save(Users user);

    @Select("select * from video_collections where name=#{name}")
    Collections selectCollectionByName(CollectionsAddDTO collectionsAddDTO);
    @Insert("insert into video_collections( name, description, is_paid, image_url,user_id,type_id) values (#{name},#{description},#{isPaid},#{imageUrl},#{userId},#{typeId})")
    void insertCollectionsUPaid(CollectionsAddDTO collectionsAddDTO);

    @Insert("insert into video_collections( name, description, is_paid, price, image_url, free_episodes,user_id,type_id) values (#{name},#{description},#{isPaid},#{price},#{imageUrl},#{freeEpisodes},#{userId},#{typeId})")
    void insertCollectionsPaid(CollectionsAddDTO collectionsAddDTO);
    @Select("select * from video_collections where user_id=#{id}")
    List<Collections> getMineCollection(Integer id);
    @Insert("insert into video_videos( video_url,title,collection_id,ordervideo) values( #{videoUrl},  #{title},  #{collectionId},#{ordervideo}) ")
    void insertVideo(VideoAddDTO videoAddDTO);
    @Select("select * from video_type")
    List<Type> getAllCollectionType();
    @Select("SELECT " +
        "vc.id, " +
        "vc.name, " +
        "(SELECT COUNT(vv.id) FROM video_videos vv WHERE vv.collection_id = vc.id) AS total, " +
        "vc.image_url as image, " +
        "vc.is_paid, " +
        "u.nick_name AS author, " +
        "u.avatar AS authorAvatar " +
        "FROM video_collections vc " +
        "JOIN users u ON vc.user_id = u.id " +
        "LIMIT #{pageSize} OFFSET #{offset}")
    List<CollectionAndAuthorListVO> getCollectionAndAuthor(@Param("offset") Integer offset, @Param("pageSize") Integer pageSize);

    @Select("SELECT COUNT(*) FROM video_collections")
    Long getTotal();
@Select("SELECT " +
        "vc.id, " +
        "vc.name, " +
        "(SELECT COUNT(vv.id) FROM video_videos vv WHERE vv.collection_id = vc.id) AS total, " +
        "vc.image_url as image, " +
        "vc.is_paid, " +
        "u.nick_name AS author, " +
        "u.avatar AS authorAvatar " +
        "FROM video_collections vc " +
        "JOIN users u ON vc.user_id = u.id " +
        "WHERE vc.name LIKE CONCAT('%', #{searchQuery}, '%') " +
        "LIMIT #{pageSize} OFFSET #{offset}")
List<CollectionAndAuthorListVO> getCollectionAndAuthorSearchQuery(@Param("offset") int offset, @Param("pageSize") Integer pageSize, @Param("searchQuery") String searchQuery);
@Select("SELECT COUNT(*) FROM video_collections WHERE name LIKE CONCAT('%', #{searchQuery}, '%')")
Long getTotalBySearchQuery(@Param("searchQuery") String searchQuery);


@Select("SELECT " +
        "vc.id, " +
        "vc.name, " +
        "(SELECT COUNT(vv.id) FROM video_videos vv WHERE vv.collection_id = vc.id) AS total, " +
        "vc.image_url as image, " +
        "vc.is_paid, " +
        "u.nick_name AS author, " +
        "u.avatar AS authorAvatar " +
        "FROM video_collections vc " +
        "JOIN users u ON vc.user_id = u.id " +
        "WHERE vc.is_paid = #{paid} " +
        "LIMIT #{pageSize} OFFSET #{offset}")
List<CollectionAndAuthorListVO> getCollectionAndAuthorPaid(@Param("offset") int offset, @Param("pageSize") Integer pageSize, @Param("paid") Boolean paid);


 @Select("SELECT " +
        "vc.id, " +
        "vc.name, " +
        "(SELECT COUNT(vv.id) FROM video_videos vv WHERE vv.collection_id = vc.id) AS total, " +
        "vc.image_url as image, " +
        "vc.is_paid, " +
        "u.nick_name AS author, " +
        "u.avatar AS authorAvatar " +
        "FROM video_collections vc " +
        "JOIN users u ON vc.user_id = u.id " +
        "WHERE vc.name LIKE CONCAT('%', #{searchQuery}, '%') " +
        "AND vc.is_paid = #{paid} " +
        "LIMIT #{pageSize} OFFSET #{offset}")
List<CollectionAndAuthorListVO> getCollectionAndAuthorSearchQueryPaid(
        @Param("offset") int offset,
        @Param("pageSize") Integer pageSize,
        @Param("searchQuery") String searchQuery,
        @Param("paid") Boolean paid);
    @Select("SELECT COUNT(*) FROM video_collections where is_paid= #{paid}")
    Long getTotalPaid(Boolean paid);
    @Select("SELECT COUNT(*) FROM video_collections WHERE is_paid= #{paid} and name LIKE CONCAT('%', #{searchQuery}, '%')")
    Long getTotalBySearchQueryPaid(String searchQuery,Boolean paid);
    @Select("select id, video_url, title from video_videos where collection_id=#{id} order by ordervideo asc")
    List<CollectionAndVideoOfVideoVO> getCollectionAndVideo(Integer id);
    @Select("select video_collections.name,video_collections.is_paid,video_collections.price,free_episodes,video_collections.create_time,users.nick_name as author,users.avatar as authorAvatar from video_collections,users where users.id=video_collections.user_id and video_collections.id=#{id}")
    CollectionAndVideoVO getCollectionAndVideoAll(Integer id);
   @Select("select " +
        "vc.id, " +
        "vc.name, " +
        "vc.image_url, " +
        "vc.is_paid," +
           "vc.description," +
           "vc.type_id," +
           "vc.free_episodes," +
           "vc.price as price, " +
        "(SELECT COUNT(vv.id) FROM video_videos vv WHERE vv.collection_id = vc.id) AS total " +
        "from video_collections vc " +
        "where vc.user_id=#{userId} " +
        "LIMIT #{pageSize} OFFSET #{page}")
List<CollectionByIDListVO1> getCoursesByUserIdWithPagination(Integer userId, Integer page, Integer pageSize);

    @Select("SELECT COUNT(*) FROM video_collections WHERE user_id=#{userId}")
    Long getTotalById(Integer userId);
    @Update("update video_collections set name=#{name},description=#{description},type_id=#{typeId},is_paid=#{isPaid},price=#{price},image_url=#{imageUrl},free_episodes=#{freeEpisodes} where id=#{id}")
    void upDateCollectionIsPaid(Collections collections);
    @Update("update video_collections set name=#{name},description=#{description},type_id=#{typeId},is_paid=#{isPaid},price=0,image_url=#{imageUrl},free_episodes=0 where id=#{id}")
    void upDateCollectionNoPaid(Collections collections);
    @Select("select  id,title,orderVideo  from video_videos where collection_id=#{id} order by ordervideo asc")
    List<getCourseVideoVO> getCourseVideos(Integer id);
    @Update("update video_videos set ordervideo=#{ordervideo} where id=#{id}")
    void updateVideoOrder(getCourseVideoVO getCourseVideoVO);
    @Delete("delete from video_videos where id=#{id}")
    void deleteVideo(Integer id);
    @Select("select count(*) from  video_videos where collection_id=#{collectionId}")
    Long getTotalVideo(Long collectionId);

    @Delete("delete from video_videos where collection_id=#{id}")
    void deleteCourseVideos(Integer id);
    @Delete("delete from video_collections where id=#{id}")
    void deleteCourse(Integer id);
    @Select("SELECT * from video_collections where user_id=#{id} limit 3")
    List<Collections> getRecentCourses(Integer id);
    @Select("select * from video_collections order by id limit 5")
    List<Collections> getExcellectCourses();

}
