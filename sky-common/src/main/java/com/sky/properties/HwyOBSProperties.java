package com.sky.properties;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Data
@Component
@ConfigurationProperties(prefix = "huaweicloud.obs")
public class HwyOBSProperties {
    private  String endpoint ;
    private  String ak;
    private  String sk ;
    private  String bucketName ;
}
