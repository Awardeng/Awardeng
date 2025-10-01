package com.sky.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel(value = "正在直播房间响应模型")
public class RoomListVO {
    @ApiModelProperty("房间id")
    private Long id;
    @ApiModelProperty("房间名")
    private String roomName;
    @ApiModelProperty("创建者")
    private String creator;
    @ApiModelProperty("房间状态")
    private String status;
    @ApiModelProperty("直播间人数")
    private Integer viewerCount;
}
