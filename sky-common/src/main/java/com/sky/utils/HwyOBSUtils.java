package com.sky.utils;

import com.obs.services.*;
import com.sky.properties.HwyOBSProperties;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.UUID;
import com.obs.services.ObsClient;
import com.obs.services.model.PutObjectRequest;

/**
 * 华为云 OBS 工具类
 */
@Slf4j
@Component
public class HwyOBSUtils {
    @Autowired
    private HwyOBSProperties hwyOssProperties;

    /**
     * 实现上传图片到OBS
     */
    public String upload(MultipartFile file) throws IOException {
        String endpoint = hwyOssProperties.getEndpoint();
        String ak=hwyOssProperties.getAk();
        String sk=hwyOssProperties.getSk();
        String bucketName = hwyOssProperties.getBucketName();
        // 获取上传的文件的输入流
        InputStream inputStream = file.getInputStream();

        // 避免文件覆盖
        String originalFilename = file.getOriginalFilename();
        String fileName = UUID.randomUUID().toString() + originalFilename.substring(originalFilename.lastIndexOf("."));
        log.info("{},{},{},{}", ak,sk,bucketName,fileName);
        //上传文件到 OSS
        ObsClient obsClient = new ObsClient(ak, sk,endpoint);
        obsClient.putObject(bucketName, fileName, inputStream);

        //文件访问路径


        // 把上传到oss的路径返回
        return endpoint.split("//")[0] + "//" + bucketName + "." + endpoint.split("//")[1] + "/" + fileName;
    }
    public String uploadVideo(File file) throws IOException {
        String endpoint = hwyOssProperties.getEndpoint();
        String ak = hwyOssProperties.getAk();
        String sk = hwyOssProperties.getSk();
        String bucketName = hwyOssProperties.getBucketName();

        // 避免文件覆盖
        String originalFilename = file.getName();
        String fileName = UUID.randomUUID().toString() + originalFilename.substring(originalFilename.lastIndexOf("."));
        log.info("{},{},{},{}", ak, sk, bucketName, fileName);

        // 上传文件到 OSS
        ObsClient obsClient = new ObsClient(ak, sk, endpoint);
        PutObjectRequest putObjectRequest = new PutObjectRequest(bucketName, fileName, file);
        obsClient.putObject(putObjectRequest);
        log.info("eeeeeee");
        // 文件访问路径
        String url = endpoint.split("//")[0] + "//" + bucketName + "." + endpoint.split("//")[1] + "/" + fileName;
        log.info("urll:"+url);
        // 把上传到oss的路径返回
        return url;
    }
}
