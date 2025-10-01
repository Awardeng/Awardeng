package com.sky.vo;

import io.swagger.annotations.ApiModel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel(value = "嵌套内部模型")
public class CollectionAndAuthorListVO  implements Serializable {
    private Long id;
    //课程名称
    private String name;
    //课程全部集数
    private Long total;
    //课程封面
    private String image;
    //是否付费
    private Boolean isPaid;
    //作者
    private String author;
    //作者头像
    private String authorAvatar;
}
