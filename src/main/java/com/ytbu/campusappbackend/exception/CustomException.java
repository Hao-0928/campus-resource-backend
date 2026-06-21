package com.ytbu.campusappbackend.exception;

import lombok.Getter;

@Getter
public class CustomException extends RuntimeException{
    private Integer code;

    public CustomException(String msg){
        super(msg);
        this.code = 500;
    }

    public CustomException(Integer code, String msg){
        super(msg);
        this.code = code;
    }
}