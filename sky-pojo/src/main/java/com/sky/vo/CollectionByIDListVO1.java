package com.sky.vo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CollectionByIDListVO1 {
    private Integer id;
    private String name;
    private String imageUrl;
    private Boolean isPaid;
    private Long total;

    private String description;
    private Integer typeId;
    private Integer freeEpisodes;
    private Double price;
}
