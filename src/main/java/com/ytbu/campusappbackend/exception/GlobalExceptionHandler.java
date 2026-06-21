package com.ytbu.campusappbackend.exception;

import com.fasterxml.jackson.databind.exc.MismatchedInputException;
import com.ytbu.campusappbackend.util.ResultUtil;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.JwtException;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.BindException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;

@ControllerAdvice
public class GlobalExceptionHandler {
    
    @ExceptionHandler(CustomException.class)
    @ResponseBody
    public ResultUtil<?> customException(CustomException e){
        return ResultUtil.fail(e.getCode(), e.getMessage());
    }

    @ExceptionHandler(ExpiredJwtException.class)
    @ResponseBody
    public ResultUtil<?> handleExpiredJwtException(ExpiredJwtException e) {
        return ResultUtil.fail(401, "Token已过期，请重新登录");
    }

    @ExceptionHandler(JwtException.class)
    @ResponseBody
    public ResultUtil<?> handleJwtException(JwtException e) {
        return ResultUtil.fail(401, "Token无效或解析失败");
    }

    @ExceptionHandler(IllegalArgumentException.class)
    @ResponseBody
    public ResultUtil<?> handleIllegalArgumentException(IllegalArgumentException e) {
        return ResultUtil.fail(400, e.getMessage());
    }

    @ExceptionHandler(SecurityException.class)
    @ResponseBody
    public ResultUtil<?> handleSecurityException(SecurityException e) {
        return ResultUtil.fail(403, e.getMessage());
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseBody
    public ResultUtil<?> handleValidationException(MethodArgumentNotValidException e, HttpServletResponse response) {
        response.setStatus(400);
        String message = e.getBindingResult().getFieldError().getDefaultMessage();
        return ResultUtil.fail(400, message);
    }

    @ExceptionHandler(BindException.class)
    @ResponseBody
    public ResultUtil<?> handleBindException(BindException e, HttpServletResponse response) {
        response.setStatus(400);
        String message = e.getBindingResult().getFieldError().getDefaultMessage();
        return ResultUtil.fail(400, message);
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    @ResponseBody
    public ResultUtil<?> handleMessageNotReadable(HttpMessageNotReadableException e, HttpServletResponse response) {
        response.setStatus(400);
        Throwable cause = e.getCause();
        if (cause instanceof MismatchedInputException) {
            MismatchedInputException mie = (MismatchedInputException) cause;
            String fieldName = mie.getPath().get(0).getFieldName();
            return ResultUtil.fail(400, "缺少必需字段: " + fieldName);
        }
        return ResultUtil.fail(400, "请求参数格式错误");
    }

    @ExceptionHandler(Exception.class)
    @ResponseBody
    public ResultUtil<?> handleException(Exception e) {
        e.printStackTrace();
        return ResultUtil.fail(500, "服务器内部错误: " + e.getMessage());
    }
}