package com.sky.controller.user;

import com.alibaba.fastjson.JSONObject;
import com.sky.result.Result;
import com.sky.utils.HwyOBSUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.UUID;

@Slf4j
@RestController
@CrossOrigin
@RequestMapping("/api/video/video")
public class VideoController {
//
//    @Autowired
//    private HwyOBSUtils hwyOBSUtils;

    // windews
    //private static final String TEMP_DIR = "C:\\z_bag\\apache-tomcat-11.0.2\\webapps\\ShareFile";
    //服务器
    private static final String TEMP_DIR = "/opt/software/tomcat/apache-tomcat-11.0.2/webapps/ShareFile";
    /**
     * 分片上传接口
     */
    @PostMapping("/uploadChunk")
    public Result<String> uploadChunk(
            @RequestParam("file") MultipartFile file,
            @RequestParam("chunkIndex") int chunkIndex,
            @RequestParam("totalChunks") int totalChunks,
            @RequestParam("identifier") String identifier) throws IOException {
        log.info("文件名：{}, 切片索引：{}, 总切片数：{}, 标识符：{}", file.getOriginalFilename(), chunkIndex, totalChunks, identifier);

        // 创建临时目录
        File tempDir = new File(TEMP_DIR);
        if (!tempDir.exists()) {
            tempDir.mkdirs();
        }

        // 保存切片文件时使用UUID作为文件名
        File chunkFile = new File(tempDir, identifier + "_" + chunkIndex + ".mp4");
        file.transferTo(chunkFile);
        String uuid="";
        // 检查是否所有切片都已上传
        if (chunkIndex == totalChunks - 1) {
            // 生成最终文件名
            uuid = UUID.randomUUID().toString();
            File mergedFile = new File(tempDir, uuid + ".mp4");

            // 合并切片文件
            try (FileOutputStream fos = new FileOutputStream(mergedFile)) {
                for (int i = 0; i < totalChunks; i++) {
                    File chunk = new File(tempDir, identifier + "_" + i + ".mp4");
                    try (FileInputStream fis = new FileInputStream(chunk)) {
                        byte[] buffer = new byte[1024];
                        int bytesRead;
                        while ((bytesRead = fis.read(buffer)) != -1) {
                            fos.write(buffer, 0, bytesRead);
                        }
                    }
                    // 删除切片文件
                    chunk.delete();
                }
            }
            log.info("到这了老弟");
            //windows
//            return Result.success("http://127.0.0.1:3861/ShareFile/"+uuid+".mp4");
            //linux
            return Result.success("http://113.44.203.30:3861/ShareFile/"+uuid+".mp4");
        }
        return Result.success("切片上传成功");
    }
}


