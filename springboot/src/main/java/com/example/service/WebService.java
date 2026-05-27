package com.example.service;


import com.example.common.Result;
import com.example.exception.CustomerException;
import org.springframework.stereotype.Service;

@Service
public class WebService {

    public String test(String name){
        if("admin".equals(name)){
        return "admin";
        }else{
            throw new CustomerException("用户不存在");
        }
    }
}
