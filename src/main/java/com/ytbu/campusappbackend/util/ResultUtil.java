package com.ytbu.campusappbackend.util;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ResultUtil<T> {
    private Integer code;
    private String msg;
    private T data;
    private Long timestamp;

    public static <T> ResultUtil<T> success(T data){
        return new ResultUtil<>(200, "操作成功", data, System.currentTimeMillis());
    }

    public static <T> ResultUtil<T> success(String msg, T data){
        return new ResultUtil<>(200, msg, data, System.currentTimeMillis());
    }

    public static <T> ResultUtil<T> fail(String msg){
        return new ResultUtil<>(500, msg, null, System.currentTimeMillis());
    }

    public static <T> ResultUtil<T> fail(Integer code, String msg){
        return new ResultUtil<>(code, msg, null, System.currentTimeMillis());
    }
}