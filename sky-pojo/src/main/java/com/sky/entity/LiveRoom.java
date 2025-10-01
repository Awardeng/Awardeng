package com.sky.entity;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@ApiModel("直播房间模型")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Component
public class LiveRoom {
    @ApiModelProperty("房间id")
    private Long id;
    @ApiModelProperty("房间名")
    private String roomName;
    @ApiModelProperty("创建者")
    private String creator;
    @ApiModelProperty("房间状态")
    private String status;
    @ApiModelProperty("创建时间")
    private LocalDateTime createdAt;
    @ApiModelProperty("结束时间")
    private LocalDateTime endAt;
}
