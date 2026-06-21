package com.ytbu.campusappbackend.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class SharePublishDTO {
    @NotBlank(message = "资源ID不能为空")
    private String resourceId;

    @Size(max = 100, message = "分享标题不能超过100个字符")
    @JsonProperty("shareTitle")
    private String shareTitle;

    @Size(max = 500, message = "分享简介不能超过500个字符")
    @JsonProperty("shareDesc")
    private String shareDesc;

    private Boolean isPublic = true;
}