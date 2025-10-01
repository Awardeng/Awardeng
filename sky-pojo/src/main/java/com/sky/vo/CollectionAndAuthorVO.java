package com.sky.vo;

import io.swagger.annotations.ApiModel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel(value = "分页查询课程模型")
public class CollectionAndAuthorVO implements Serializable {
    private Long total;
    private List<CollectionAndAuthorListVO> listVOList;
}
