package com.sky.entity;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@ApiModel("观众模型")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Component
public class Viewer {
    @ApiModelProperty("观众ID")
    private Long id;
    @ApiModelProperty("直播间ID")
    private Long roomId;
    @ApiModelProperty("观众名称")
    private String nickName;
    @ApiModelProperty("加入时间")
    private LocalDateTime joinedAt;
}
