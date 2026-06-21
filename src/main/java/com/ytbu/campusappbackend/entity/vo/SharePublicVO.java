package com.ytbu.campusappbackend.entity.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import java.time.LocalDateTime;

@Data
public class SharePublicVO {
    // share表字段
    private String id;
    private String resourceId;
    private String publisher;
    private String fileUrl;

    @JsonProperty("title")
    private String shareTitle;

    @JsonProperty("description")
    private String shareDesc;

    private Boolean isPublic;
    private Integer viewCount;
    private Integer likeCount;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;

    // resource关联字段
    private String type;
    private String content;
}