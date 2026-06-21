package com.ytbu.campusappbackend.controller;

import com.ytbu.campusappbackend.dto.LoginDTO;
import com.ytbu.campusappbackend.entity.User;
import com.ytbu.campusappbackend.service.UserService;
import com.ytbu.campusappbackend.util.ResultUtil;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
public class UserController {

    @Resource
    private UserService userService;

    @PostMapping("/register")
    public ResultUtil<String> register(@Valid @RequestBody User user) {
        return userService.register(user);
    }

    @PostMapping("/login")
    public ResultUtil<String> login(@Valid @RequestBody LoginDTO loginDTO) {
        return userService.login(loginDTO.getUsername(), loginDTO.getPassword());
    }

    @PutMapping("/nickname")
    public ResultUtil<Void> updateNickname(@RequestParam String nickname) {
        return userService.updateNickname(nickname);
    }

    @PutMapping("/password")
    public ResultUtil<Void> updatePassword(@RequestParam String oldPassword, 
                                           @RequestParam String newPassword) {
        return userService.updatePassword(oldPassword, newPassword);
    }

    @GetMapping("/getUserInfo")
    public ResultUtil<User> getUserInfo() {
        return userService.getUserInfo();
    }
}
