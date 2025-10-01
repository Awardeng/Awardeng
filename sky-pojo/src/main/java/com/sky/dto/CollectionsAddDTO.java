package com.sky.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
@ApiModel(value = "合集添加模型")
public class CollectionsAddDTO implements Serializable {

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

    @ApiModelProperty("外键id")
    private Integer userId;

}
