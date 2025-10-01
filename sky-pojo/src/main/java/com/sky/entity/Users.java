package com.sky.entity;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigInteger;
import java.time.LocalDate;
import java.time.LocalDateTime;

@ApiModel("用户模型")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Users implements Serializable {

    private static final long serialVersionUID = 1L;
    @ApiModelProperty("用户id")
    private Long id;
    @ApiModelProperty("账号")
    private String username;
    @ApiModelProperty("密码")
    private String password;
    @ApiModelProperty("名称")
    private String nickName;
    @ApiModelProperty("性别")
    private String sex;
    @ApiModelProperty("介绍")
    private String introduction;
    @ApiModelProperty("出生日期")
    private LocalDate born;
    @ApiModelProperty("姓名")
    private String name;
    @ApiModelProperty("电话")
    private String phone;
    @ApiModelProperty("邮箱")
    private String email;
    @ApiModelProperty("地区")
    private String area;
    @ApiModelProperty("状态")
    private Boolean status;
    @ApiModelProperty("收益")
    private Double money;
    @ApiModelProperty("头像")
    private String avatar;
    @ApiModelProperty("创建时间")
    private LocalDateTime createTime;


}
