package com.ytbu.campusappbackend.util;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;

@Component
public class JwtUtil {
    @Value("${jwt.secret}")
    private String secret;

    @Value("${jwt.expire}")
    private Long expire;

    private SecretKey getKey() {
        // 密钥长度必须足够长，至少32位
        return Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
    }

    // 生成token
    public String generateToken(String username) {
        Date now = new Date();
        Date expireTime = new Date(now.getTime() + expire);
        return Jwts.builder()
                .subject(username)
                .issuedAt(now)
                .expiration(expireTime)
                .signWith(getKey())
                .compact();
    }

    // 解析token
    public String getUsernameByToken(String token) {
        System.out.println("【JWT解析-输入Token】：" + token);
        try {
            Claims claims = Jwts.parser()
                    .verifyWith(getKey())
                    .build()
                    .parseSignedClaims(token)
                    .getPayload();
            System.out.println("【JWT解析-完整Claims】：" + claims);
            String subject = claims.getSubject();
            System.out.println("【JWT解析-提取Subject】：" + subject);
            return subject;
        } catch (Exception e) {
            System.out.println("【JWT解析-异常】：" + e.getMessage());
            e.printStackTrace();
            throw e;
        }
    }
}