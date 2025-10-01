package com.sky.entity;


import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;

@ApiModel("视频模型")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Videos implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("视频ID")
    private Long id;

    @ApiModelProperty("视频URL")
    private String videoUrl;

    @ApiModelProperty("标题")
    private String title;

    @ApiModelProperty("创建时间")
    private LocalDateTime createTime;

    @ApiModelProperty("所属合集ID")
    private Long collectionId;

    @ApiModelProperty("顺序")
    private Long orderVideo;
}
