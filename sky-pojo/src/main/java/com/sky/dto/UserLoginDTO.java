package com.sky.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;


@Data
@ApiModel(value = "用户登录模型")
public class UserLoginDTO implements Serializable {
    @ApiModelProperty("账号")
    private String username;
    @ApiModelProperty("密码")
    private String password;

}
