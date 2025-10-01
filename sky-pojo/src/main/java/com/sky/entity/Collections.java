package com.sky.entity;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;

@ApiModel("合集模型")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Collections implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("合集ID")
    private Long id;

    @ApiModelProperty("合集名称")
    private String name;

    @ApiModelProperty("合集描述")
    private String description;

    @ApiModelProperty("合集类型")
    private String typeId;

    @ApiModelProperty("是否收费")
    private Boolean isPaid;

    @ApiModelProperty("价格")
    private Double price;

    @ApiModelProperty("合集图片URL")
    private String imageUrl;

    @ApiModelProperty("免费集数")
    private Integer freeEpisodes;

    @ApiModelProperty("创建时间")
    private LocalDateTime createTime;

    @ApiModelProperty("外键id")
    private Integer userId;
}