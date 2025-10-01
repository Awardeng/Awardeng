package com.sky.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@ApiModel(value = "视频添加模型")
public class VideoAddDTO {

    @ApiModelProperty("视频URL")
    private String videoUrl;


    @ApiModelProperty("标题")
    private String title;



    @ApiModelProperty("所属合集ID")
    private Long collectionId;

    @ApiModelProperty("顺序")
    private Long ordervideo;
}
