package com.ytbu.campusappbackend.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.ytbu.campusappbackend.exception.CustomException;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
@TableName("user")
public class User {
    @TableId
    private String username;
    
    @JsonIgnore
    private String password;
    
    @NotBlank(message = "昵称不能为空")
    @Size(min = 1, max = 20, message = "昵称长度必须在1-20个字符之间")
    private String nickname;
    
    private String avatar;
    
    private String email;
    
    private String phone;

    public User() {}

    public User(String username, String password, String nickname) {
        setUsername(username);
        setPassword(password);
        setNickname(nickname);
    }

    public void setUsername(String username) {
        if (username == null || username.trim().length() < 3) {
            throw new CustomException("用户名长度不能小于3位");
        }
        this.username = username;
    }

    public void setPassword(String password) {
        if (password != null && password.length() < 6) {
            throw new CustomException("密码长度不能小于6位");
        }
        this.password = password;
    }

    public void setNickname(String nickname) {
        if (nickname == null || nickname.trim().isEmpty()) {
            throw new CustomException("昵称不能为空");
        }
        this.nickname = nickname;
    }
}