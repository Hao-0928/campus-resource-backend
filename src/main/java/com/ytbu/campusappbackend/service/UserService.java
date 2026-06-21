package com.ytbu.campusappbackend.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ytbu.campusappbackend.entity.User;
import com.ytbu.campusappbackend.util.ResultUtil;

public interface UserService extends IService<User> {
    ResultUtil<String> register(User user);
    
    ResultUtil<String> login(String username, String password);
    
    ResultUtil<Void> updateNickname(String nickname);
    
    ResultUtil<Void> updatePassword(String oldPassword, String newPassword);
    
    ResultUtil<User> getUserInfo();
}