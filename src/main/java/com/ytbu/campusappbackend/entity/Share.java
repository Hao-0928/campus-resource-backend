package com.ytbu.campusappbackend.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("share")
public class Share {
    @TableId(type = com.baomidou.mybatisplus.annotation.IdType.ASSIGN_ID)
    private String id;

    private String resourceId;

    private String publisher;

    @TableField("title")
    @JsonProperty(value = "title", access = JsonProperty.Access.READ_WRITE)
    private String shareTitle;

    @TableField("description")
    @JsonProperty(value = "description", access = JsonProperty.Access.READ_WRITE)
    private String shareDesc;

    private Boolean isPublic;

    private Integer viewCount;

    private Integer likeCount;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updateTime;
}
