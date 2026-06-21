package com.ytbu.campusappbackend.util;

import com.ytbu.campusappbackend.exception.CustomException;
import com.ytbu.campusappbackend.interceptor.LoginInterceptor;

public class UserContext {

    public static String getCurrentUser() {
        String username = LoginInterceptor.loginUser.get();
        if (username == null || username.isEmpty()) {
            throw new CustomException(401, "用户未登录");
        }
        return username;
    }
}
