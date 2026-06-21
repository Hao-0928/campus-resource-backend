package com.ytbu.campusappbackend.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.ytbu.campusappbackend.entity.Resource;
import com.ytbu.campusappbackend.service.ResourceService;
import com.ytbu.campusappbackend.util.FileUploadUtil;
import com.ytbu.campusappbackend.util.ResultUtil;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/resource")
public class ResourceController {

    @Autowired
    private ResourceService resourceService;

    @PostMapping("/upload")
    public ResultUtil<String> upload(
            @RequestParam(value = "file", required = false) MultipartFile file,
            @RequestParam(value = "tempUrl", required = false) String tempUrl,
            @RequestParam(value = "title") String title,
            @RequestParam(value = "desc") String desc
    ) {
        System.out.println("=====进入上传接口=====");
        System.out.println("接收的标题title：" + title);
        System.out.println("接收的资源描述desc：" + desc);
        if (tempUrl != null && !tempUrl.isEmpty()) {
            return ResultUtil.success(tempUrl);
        }

        if (file == null || file.isEmpty()) {
            throw new IllegalArgumentException("请提供文件或临时URL");
        }

        try {
            String fileName = file.getOriginalFilename();
            String suffix = fileName.substring(fileName.lastIndexOf(".") + 1).toLowerCase();
            String fileType = "其他";
            if (java.util.List.of("jpg","jpeg","png","gif","bmp","webp").contains(suffix)) {
                fileType = "图片";
            }
            else if (java.util.List.of("pdf","doc","docx","xls","xlsx","ppt","pptx","txt").contains(suffix)) {
                fileType = "文档";
            }
            else if (java.util.List.of("mp4","avi","mov","mkv").contains(suffix)) {
                fileType = "视频";
            }
            System.out.println("文件后缀：" + suffix + "，自动识别类型：" + fileType);

            String fileUrl = FileUploadUtil.upload(file);
            System.out.println("文件上传完成，文件地址：" + fileUrl);

            Resource resource = new Resource();
            resource.setTitle(title);
            resource.setContent(desc);    // content = 用户输入的文字描述
            resource.setFileUrl(fileUrl); // fileUrl = 图片/文件访问链接
            resource.setType(fileType);
            System.out.println("组装完成的resource：" + resource);

            String newId = resourceService.addResource(resource);
            System.out.println("资源入库成功，新增id：" + newId);

            return ResultUtil.success("上传成功", fileUrl);
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("上传出现异常：" + e.getMessage());
            throw new RuntimeException("文件上传失败: " + e.getMessage());
        }
    }

    @PostMapping("/add")
    public ResultUtil<String> add(@Valid @RequestBody Resource resource) {
        String resourceId = resourceService.addResource(resource);
        return ResultUtil.success("发布成功", resourceId);
    }

    @GetMapping("/list")
    public ResultUtil<IPage<Resource>> list(
            @RequestParam(defaultValue = "1") int pageNum,
            @RequestParam(defaultValue = "10") int pageSize) {
        IPage<Resource> page = resourceService.listAll(pageNum, pageSize);
        return ResultUtil.success(page);
    }

    // 路径改为 /myList，匹配前端请求地址
    @GetMapping("/myList")
    public ResultUtil<IPage<Resource>> myResource(
            @RequestParam(defaultValue = "1") int pageNum,
            @RequestParam(defaultValue = "10") int pageSize) {
        IPage<Resource> page = resourceService.listMyResource(pageNum, pageSize);
        return ResultUtil.success(page);
    }

    @DeleteMapping("/{id}")
    public ResultUtil<Void> delete(@PathVariable Long id) {
        resourceService.deleteResource(id);
        return ResultUtil.success("删除成功", null);
    }

    @PutMapping("/{id}")
    public ResultUtil<Void> update(@PathVariable Long id, @Valid @RequestBody Resource resource) {
        resource.setId(String.valueOf(id));
        resourceService.updateResource(resource);
        return ResultUtil.success("更新成功", null);
    }

    // 根据资源id查询单条资源详情
    @GetMapping("/{id}")
    public ResultUtil<Resource> getResourceById(@PathVariable String id) {
        Resource resource = resourceService.getById(id);
        if (resource == null) {
            return ResultUtil.fail("资源不存在");
        }
        return ResultUtil.success(resource);
    }
}