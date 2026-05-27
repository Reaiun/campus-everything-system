package com.example.service;

import com.example.entity.Account;
import com.example.entity.User;
import com.example.entity.User;
import com.example.exception.CustomerException;
import com.example.mapper.UserMapper;
import com.example.utils.TokenUtils;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;


import java.util.List;

@Service
public class UserService {

    @Resource
    UserMapper userMapper;

    public List<User> selectAll(User user){
        return userMapper.selectAll(user);
    }

    public PageInfo<User> selectPage(Integer currentPage, Integer pageSize, User user){
        PageHelper.startPage(currentPage,pageSize);
        List<User> list = userMapper.selectAll(user);
        return PageInfo.of(list);
    }
    public void add(User user){
        User dbUser=selectByUsername(user.getUsername());
        if(dbUser!=null){
            throw new CustomerException("账户已存在");
        }
        if(user.getPassword()==null){
            user.setPassword("123456");
        }
        if(user.getName()==null){
            user.setUsername("普通用户");
        }
        user.setRole("USER");
        userMapper.insert(user);

    }

    public User selectByUsername(String username){
        return userMapper.selectByUsername(username);
    }

    public User selectById(Integer id){
        return userMapper.selectById(id);
    }

    public void update(User user){
        User dbUser=selectByUsername(user.getUsername());
        if(dbUser!=null&&dbUser.getId()!=user.getId()){
            throw new CustomerException("账户已存在");
        }

        userMapper.update(user);
    }

    public void delete(Integer id){
        userMapper.delete(id);
    }

    public void delBatch(List<User> list){
        for (User user : list) {
            delete(user.getId());
        }
    }

    public User login(Account account){
        User dbUser=selectByUsername(account.getUsername());
        if(dbUser==null){
            throw new CustomerException("账号不存在");
        }
        if(!dbUser.getPassword().equals(account.getPassword())){
            throw new CustomerException("密码错误");
        }

        String token = TokenUtils.createToken(dbUser.getId() + "-" + "USER", dbUser.getPassword());
        dbUser.setToken(token);
        return dbUser;
    }
}
