package com.sky.controller.user;

import com.alibaba.fastjson.JSONObject;
import com.sky.result.Result;
import com.sky.utils.HwyOBSUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletRequest;
import java.io.File;
import java.io.IOException;

@Slf4j
@RestController
@CrossOrigin
@RequestMapping("/api/video/file")
public class FileController {

    @Autowired
    HwyOBSUtils hwyOBSUtils;
    @PostMapping("/uploadImage")
    public  Result<String> uploadTest(@RequestParam(value = "file", required = false) MultipartFile file) throws Exception {
        log.info("文件名：{}",file);
        String url= hwyOBSUtils.upload(file);

        return Result.success(url);
    }

    /**
     * 上传分片
     */


}
