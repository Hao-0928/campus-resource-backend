package com.ytbu.campusappbackend.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.ytbu.campusappbackend.entity.Resource;

public interface ResourceService extends IService<Resource> {
    IPage<Resource> listAll(int pageNum, int pageSize);

    IPage<Resource> listMyResource(int pageNum, int pageSize);
    
    String addResource(Resource resource);
    
    void deleteResource(Long id);
    
    void updateResource(Resource resource);
}