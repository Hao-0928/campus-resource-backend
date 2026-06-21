package com.ytbu.campusappbackend.util;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class PasswordTest {
    public static void main(String[] args) {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

        String dbPassword = "$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy";
        String inputPassword = "123456";

        boolean matches = encoder.matches(inputPassword, dbPassword);

        System.out.println("========================================");
        System.out.println("数据库密码: " + dbPassword);
        System.out.println("输入密码: " + inputPassword);
        System.out.println("密码匹配结果: " + matches);
        System.out.println("========================================");

        if (!matches) {
            System.out.println("密码不匹配！重新生成正确的哈希值：");
            String newHash = encoder.encode(inputPassword);
            System.out.println("新哈希值: " + newHash);
            System.out.println("请在数据库中执行：");
            System.out.println("UPDATE user SET password = '" + newHash + "' WHERE username = 'test001';");
        }
    }
}
