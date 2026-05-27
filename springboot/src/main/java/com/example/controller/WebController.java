package com.example.controller;

import com.example.common.Result;
import com.example.entity.Account;

import com.example.entity.User;
import com.example.service.AdminService;
import com.example.service.UserService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class WebController {

    @Resource
    AdminService adminService;
    @Resource
    UserService userService;

    @GetMapping("/login")
    public Result login(Account account){
        Account dbAccount=null;
        if("ADMIN".equals(account.getRole())){
            dbAccount= adminService.login(account);
        }else{
            dbAccount=userService.login(account);
        }
        return Result.success(dbAccount);
    }

    @PostMapping("/register")
    public Result register(@RequestBody User user){
        userService.add(user);
        return Result.success(user);
    }

}
