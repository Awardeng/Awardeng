package com.sky.vo;

import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
@Data
public class CollectionAndVideoVO implements Serializable {
    //课程名称
    private String name;
    //是否收费
    private Boolean isPaid;
    //价格
    private Double price;
    //免费集数
    private Integer freeEpisodes;
    //创建时间
    private LocalDateTime createTime;
    //课程作者
    private String author;
    //课程作者头像
    private String authorAvatar;

    //课程视频
    private List<CollectionAndVideoOfVideoVO> videoVOList;
}
