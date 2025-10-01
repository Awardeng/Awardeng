package com.sky.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;


@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel(value = "学生响应模型")
public class UserLoginVO implements Serializable {
    @ApiModelProperty("id")
    private Long id;
    @ApiModelProperty("账号")
    private String username;
    @ApiModelProperty("姓名")
    private String nickName;
    @ApiModelProperty("性别")
    private String sex;
    @ApiModelProperty("头像")
    private String avatar;
    @ApiModelProperty("会话标识")
    private String token;
}
