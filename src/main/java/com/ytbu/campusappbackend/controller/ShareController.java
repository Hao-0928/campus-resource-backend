package com.ytbu.campusappbackend.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.ytbu.campusappbackend.dto.SharePublishDTO;
import com.ytbu.campusappbackend.entity.Share;
import com.ytbu.campusappbackend.service.ShareService;
import com.ytbu.campusappbackend.util.ResultUtil;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.ytbu.campusappbackend.entity.vo.SharePublicVO;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

@RestController
@RequestMapping("/share")
public class ShareController {

    @Autowired
    private ShareService shareService;

    @PostMapping("/publish")
    public ResultUtil<String> publish(@Valid @RequestBody SharePublishDTO dto) {
        String shareId = shareService.publishShare(dto);
        return ResultUtil.success("分享发布成功", shareId);
    }

    @GetMapping("/list")
    public ResultUtil<IPage<Share>> list(
            @RequestParam(defaultValue = "1") int pageNum,
            @RequestParam(defaultValue = "10") int pageSize) {
        IPage<Share> page = shareService.listShares(pageNum, pageSize);
        return ResultUtil.success(page);
    }

    @GetMapping("/my")
    public ResultUtil<IPage<Share>> myShares(
            @RequestParam(defaultValue = "1") int pageNum,
            @RequestParam(defaultValue = "10") int pageSize) {
        IPage<Share> page = shareService.listMyShares(pageNum, pageSize);
        return ResultUtil.success(page);
    }

    @GetMapping("/{id}")
    public ResultUtil<Share> getDetail(@PathVariable String id) {
        Share share = shareService.getShareDetail(id);
        return ResultUtil.success(share);
    }
    @DeleteMapping("/{id}")
    public ResultUtil<Void> cancelShare(@PathVariable String id) {
        shareService.cancelShare(id);
        return ResultUtil.success("取消分享成功", null);
    }

    @GetMapping("/public/list")
    public ResultUtil<Page<SharePublicVO>> getPublicShareList(
            @RequestParam(defaultValue = "1") Long pageNum,
            @RequestParam(defaultValue = "10") Long pageSize
    ) {
        Page<SharePublicVO> pageData = shareService.getPublicSharePage(pageNum, pageSize);
        return ResultUtil.success("查询公开分享列表成功", pageData);
    }

    // 通过资源resourceId反向查询分享详情
    @PostMapping("/resource/{resourceId}")
    public ResultUtil<Share> getShareByResourceId(@PathVariable String resourceId) {
        Share share = shareService.getShareByResourceId(resourceId);
        return ResultUtil.success(share);
    }
}