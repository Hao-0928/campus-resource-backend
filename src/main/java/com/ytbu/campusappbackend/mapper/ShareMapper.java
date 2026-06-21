package com.ytbu.campusappbackend.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ytbu.campusappbackend.entity.Share;
import com.ytbu.campusappbackend.entity.vo.SharePublicVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface ShareMapper extends BaseMapper<Share> {

    // 你原有：根据资源id查分享详情
    Share selectByResourceId(@Param("resourceId") String resourceId);

    // 新增：首页公开分享分页查询
    Page<SharePublicVO> selectPublicSharePage(@Param("page") Page<SharePublicVO> page);
}