package com.ytbu.campusappbackend.util;

import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.util.UUID;

public class FileUploadUtil {
    // 本地存储路径，可自行修改
    private static final String UPLOAD_PATH = "D:/upload/";

    public static String upload(MultipartFile file) throws Exception{
        File dir = new File(UPLOAD_PATH);
        if(!dir.exists()) dir.mkdirs();
        String originalName = file.getOriginalFilename();
        String suffix = originalName.substring(originalName.lastIndexOf("."));
        String fileName = UUID.randomUUID() + suffix;
        File targetFile = new File(UPLOAD_PATH + fileName);
        file.transferTo(targetFile);
        // 返回访问地址，本地测试用
        return "http://localhost:8080/upload/" + fileName;
    }
}