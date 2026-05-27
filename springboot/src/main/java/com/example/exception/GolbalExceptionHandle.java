package com.example.exception;


import com.example.common.Result;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice("com.example")
public class GolbalExceptionHandle {

    private static final Logger logger= LoggerFactory.getLogger(GolbalExceptionHandle.class);


    @ExceptionHandler(CustomerException.class)
    public Result error(CustomerException e){
        logger.error("自定义异常",e);
        return Result.error(e.getCode(),e.getMsg());
    }



    @ExceptionHandler(Exception.class)
    public Result error(Exception e){
        logger.error("系统异常",e);
        return Result.error("系统异常");
    }
}
