package com.ytbu.campusappbackend.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.ytbu.campusappbackend.dto.SharePublishDTO;
import com.ytbu.campusappbackend.entity.Share;
import com.ytbu.campusappbackend.entity.vo.SharePublicVO;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

public interface ShareService {
    String publishShare(SharePublishDTO dto);

    IPage<Share> listShares(int pageNum, int pageSize);

    IPage<Share> listMyShares(int pageNum, int pageSize);

    Share getShareDetail(String id);

    void cancelShare(String id);

    Share getShareByResourceId(String resourceId);

    // 新增：首页公开分享分页，返回VO分页对象
    Page<SharePublicVO> getPublicSharePage(Long pageNum, Long pageSize);
}