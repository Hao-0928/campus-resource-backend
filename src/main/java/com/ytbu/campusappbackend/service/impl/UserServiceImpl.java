package com.ytbu.campusappbackend.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ytbu.campusappbackend.entity.User;
import com.ytbu.campusappbackend.exception.CustomException;
import com.ytbu.campusappbackend.mapper.UserMapper;
import com.ytbu.campusappbackend.service.UserService;
import com.ytbu.campusappbackend.util.JwtUtil;
import com.ytbu.campusappbackend.util.ResultUtil;
import com.ytbu.campusappbackend.util.UserContext;
import jakarta.annotation.Resource;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {
    private static final Logger log = LoggerFactory.getLogger(UserServiceImpl.class);
    
    @Resource
    private JwtUtil jwtUtil;

    @Resource
    private BCryptPasswordEncoder passwordEncoder;

    @Override
    public ResultUtil<String> register(User user) {
        LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(User::getUsername, user.getUsername());
        User existUser = baseMapper.selectOne(wrapper);
        if (existUser != null) {
            throw new CustomException("该用户名已被注册");
        }
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        baseMapper.insert(user);
        return ResultUtil.success("注册成功");
    }

    @Override
    public ResultUtil<String> login(String username, String password) {
        User user = baseMapper.selectForLogin(username);

        System.out.println("========================================");
        System.out.println("【登录调试】用户名: " + username);
        System.out.println("【登录调试】前端传来的密码: [" + password + "]");
        System.out.println("【登录调试】前端密码长度: " + password.length());

        if (user == null) {
            System.out.println("【登录调试】用户不存在");
            throw new CustomException("用户名或密码错误");
        }

        System.out.println("【登录调试】数据库密码: " + user.getPassword());
        System.out.println("【登录调试】数据库密码长度: " + user.getPassword().length());

        boolean matches = passwordEncoder.matches(password, user.getPassword());
        System.out.println("【登录调试】密码匹配结果: " + matches);
        System.out.println("========================================");

        if (!matches) {
            throw new CustomException("用户名或密码错误");
        }

        // 新增打印
        System.out.println("【登录调试】密码校验通过，即将生成token，用户名：" + username);
        String token = jwtUtil.generateToken(username);
        System.out.println("【登录调试】token生成成功：" + token);
        return ResultUtil.success(token);
    }

    @Override
    public ResultUtil<Void> updateNickname(String nickname) {
        String currentUser = UserContext.getCurrentUser();
        
        LambdaUpdateWrapper<User> updateWrapper = new LambdaUpdateWrapper<>();
        updateWrapper.eq(User::getUsername, currentUser);
        updateWrapper.set(User::getNickname, nickname);
        update(updateWrapper);
        
        return ResultUtil.success("昵称修改成功", null);
    }

    @Override
    public ResultUtil<Void> updatePassword(String oldPassword, String newPassword) {
        String currentUser = UserContext.getCurrentUser();
        
        LambdaQueryWrapper<User> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(User::getUsername, currentUser);
        User user = getOne(queryWrapper);
        
        if (!passwordEncoder.matches(oldPassword, user.getPassword())) {
            throw new CustomException("原密码错误");
        }
        
        LambdaUpdateWrapper<User> updateWrapper = new LambdaUpdateWrapper<>();
        updateWrapper.eq(User::getUsername, currentUser);
        updateWrapper.set(User::getPassword, passwordEncoder.encode(newPassword));
        update(updateWrapper);
        
        return ResultUtil.success("密码修改成功", null);
    }

    @Override
    public ResultUtil<User> getUserInfo() {
        String currentUser = UserContext.getCurrentUser();
        
        LambdaQueryWrapper<User> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(User::getUsername, currentUser);
        queryWrapper.select(User::getUsername, User::getNickname, User::getAvatar, User::getEmail, User::getPhone);
        User user = getOne(queryWrapper);
        
        if (user == null) {
            throw new CustomException(404, "用户不存在");
        }
        
        return ResultUtil.success(user);
    }
}