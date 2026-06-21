package com.ytbu.campusappbackend.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ytbu.campusappbackend.entity.Resource;
import com.ytbu.campusappbackend.exception.CustomException;
import com.ytbu.campusappbackend.mapper.ResourceMapper;
import com.ytbu.campusappbackend.service.ResourceService;
import com.ytbu.campusappbackend.util.UserContext;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class ResourceServiceImpl extends ServiceImpl<ResourceMapper, Resource>
        implements ResourceService {

    @Override
    public IPage<Resource> listAll(int pageNum, int pageSize) {
        Page<Resource> page = new Page<>(pageNum, pageSize);
        LambdaQueryWrapper<Resource> wrapper = new LambdaQueryWrapper<>();
        wrapper.orderByDesc(Resource::getCreateTime);
        return page(page, wrapper);
    }

    @Override
    public IPage<Resource> listMyResource(int pageNum, int pageSize) {
        String currentUser = UserContext.getCurrentUser();
        // 新增打印，看当前登录账号是什么
        System.out.println("【我的资源查询】当前登录用户：" + currentUser);

        Page<Resource> page = new Page<>(pageNum, pageSize);
        LambdaQueryWrapper<Resource> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Resource::getPublisher, currentUser);
        wrapper.orderByDesc(Resource::getCreateTime);
        IPage<Resource> pageData = page(page, wrapper);
        // 额外打印查到的数据总数
        System.out.println("【我的资源查询】匹配到资源总数：" + pageData.getTotal());
        return pageData;
    }

    @Override
    public String addResource(Resource resource) {
        String currentUser = UserContext.getCurrentUser();
        resource.setPublisher(currentUser);
        resource.setViewCount(0);
        resource.setCreateTime(LocalDateTime.now());
        resource.setUpdateTime(LocalDateTime.now());
        save(resource);
        return resource.getId();
    }

    @Override
    public void deleteResource(Long id) {
        String currentUser = UserContext.getCurrentUser();
        
        Resource resource = getById(id);
        if (resource == null) {
            throw new CustomException(404, "资源不存在");
        }
        if (!currentUser.equals(resource.getPublisher())) {
            throw new CustomException(403, "无权操作他人资源");
        }
        removeById(id);
    }

    @Override
    public void updateResource(Resource resource) {
        String currentUser = UserContext.getCurrentUser();
        
        Resource existResource = getById(resource.getId());
        if (existResource == null) {
            throw new CustomException(404, "资源不存在");
        }
        if (!currentUser.equals(existResource.getPublisher())) {
            throw new CustomException(403, "无权操作他人资源");
        }
        
        resource.setPublisher(currentUser);
        resource.setUpdateTime(LocalDateTime.now());
        updateById(resource);
    }
}