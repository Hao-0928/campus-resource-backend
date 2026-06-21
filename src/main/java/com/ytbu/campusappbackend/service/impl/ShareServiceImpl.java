package com.ytbu.campusappbackend.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ytbu.campusappbackend.dto.SharePublishDTO;
import com.ytbu.campusappbackend.entity.Resource;
import com.ytbu.campusappbackend.entity.Share;
import com.ytbu.campusappbackend.entity.vo.SharePublicVO;
import com.ytbu.campusappbackend.exception.CustomException;
import com.ytbu.campusappbackend.mapper.ResourceMapper;
import com.ytbu.campusappbackend.mapper.ShareMapper;
import com.ytbu.campusappbackend.service.ShareService;
import com.ytbu.campusappbackend.util.UserContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class ShareServiceImpl extends ServiceImpl<ShareMapper, Share> implements ShareService {

    @Autowired
    private ResourceMapper resourceMapper;

    @Autowired
    private ShareMapper shareMapper;



    @Override
    public String publishShare(SharePublishDTO dto) {
        // 新增：校验分享标题不能为空
        if (dto.getShareTitle() == null || dto.getShareTitle().trim().isEmpty()) {
            throw new CustomException(400, "分享标题不能为空，请填写");
        }
        System.out.println("前端传入标题：" + dto.getShareTitle());
        System.out.println("前端传入描述：" + dto.getShareDesc());

        String currentUser = UserContext.getCurrentUser();
        Resource resource = resourceMapper.selectById(dto.getResourceId());
        if (resource == null) {
            throw new CustomException(404, "资源不存在");
        }
        if (!currentUser.equals(resource.getPublisher())) {
            throw new CustomException(403, "只能分享自己上传的资源");
        }

        LambdaQueryWrapper<Share> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Share::getResourceId, dto.getResourceId())
                .eq(Share::getPublisher, currentUser);
        Share existShare = baseMapper.selectOne(wrapper);
        if (existShare != null) {
            throw new CustomException("该资源已发布分享，无需重复发布");
        }

        Share share = new Share();
        share.setResourceId(dto.getResourceId());
        share.setPublisher(currentUser);
        share.setShareTitle(dto.getShareTitle());
        share.setShareDesc(dto.getShareDesc());
        share.setIsPublic(dto.getIsPublic() != null ? dto.getIsPublic() : true);
        share.setViewCount(0);
        share.setLikeCount(0);
        share.setCreateTime(LocalDateTime.now());
        share.setUpdateTime(LocalDateTime.now());
        save(share);

        return share.getId();
    }

    @Override
    public IPage<Share> listShares(int pageNum, int pageSize) {
        Page<Share> page = new Page<>(pageNum, pageSize);
        LambdaQueryWrapper<Share> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Share::getIsPublic, true)
                .orderByDesc(Share::getCreateTime);
        return page(page, wrapper);
    }

    @Override
    public IPage<Share> listMyShares(int pageNum, int pageSize) {
        String currentUser = UserContext.getCurrentUser();

        Page<Share> page = new Page<>(pageNum, pageSize);
        LambdaQueryWrapper<Share> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Share::getPublisher, currentUser)
                .orderByDesc(Share::getCreateTime);
        return page(page, wrapper);
    }

    @Override
    public Share getShareDetail(String id) {
        Share share = getById(id);
        if (share == null) {
            throw new CustomException(404, "分享不存在");
        }

        LambdaUpdateWrapper<Share> updateWrapper = new LambdaUpdateWrapper<>();
        updateWrapper.eq(Share::getId, id)
                .setSql("view_count = view_count + 1")
                .set(Share::getUpdateTime, LocalDateTime.now());
        update(updateWrapper);

        return getById(id);
    }

    @Override
    public void cancelShare(String id) {
        String currentUser = UserContext.getCurrentUser();

        Share share = getById(id);
        if (share == null) {
            throw new CustomException(404, "分享不存在");
        }
        if (!currentUser.equals(share.getPublisher())) {
            throw new CustomException(403, "无权操作他人分享");
        }
        removeById(id);
    }

    @Override
    public Share getShareByResourceId(String resourceId) {
        Share share = shareMapper.selectByResourceId(resourceId);
        if (share == null) {
            throw new CustomException(404, "该资源暂无分享记录");
        }
        return share;
    }

    // ============ 新增实现首页公开分享分页方法 ============
    @Override
    public Page<SharePublicVO> getPublicSharePage(Long pageNum, Long pageSize) {
        Page<SharePublicVO> page = new Page<>(pageNum, pageSize);
        // 调用mapper中关联两张表的分页查询
        return shareMapper.selectPublicSharePage(page);
    }
}