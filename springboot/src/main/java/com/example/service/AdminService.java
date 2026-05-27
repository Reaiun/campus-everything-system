package com.example.service;

import com.example.common.Result;
import com.example.entity.Account;
import com.example.entity.Admin;
import com.example.exception.CustomerException;
import com.example.mapper.AdminMapper;
import com.example.utils.TokenUtils;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;


import java.util.List;

@Service
public class AdminService {

    @Resource
    AdminMapper adminMapper;

    public List<Admin> selectAll(Admin admin){
        return adminMapper.selectAll(admin);
    }

    public PageInfo<Admin> selectPage(Integer currentPage, Integer pageSize, Admin admin){
        PageHelper.startPage(currentPage,pageSize);
        List<Admin> list = adminMapper.selectAll(admin);
        return PageInfo.of(list);
    }
    public void add(Admin admin){
        Admin dbAdmin=selectByUsername(admin.getUsername());
        if(dbAdmin!=null){
            throw new CustomerException("账户已存在");
        }
        if(admin.getPassword()==null){
            admin.setPassword("123456");
        }
        admin.setName("管理员");
        admin.setRole("ADMIN");
        adminMapper.insert(admin);

    }

    public Admin selectByUsername(String username){
        return adminMapper.selectByUsername(username);
    }

    public Admin selectById(Integer id){
        return adminMapper.selectById(id);
    }

    public void update(Admin admin){
        Admin dbAdmin=selectByUsername(admin.getUsername());
        if(dbAdmin!=null&&dbAdmin.getId()!=admin.getId()){
            throw new CustomerException("账户已存在");
        }

        adminMapper.update(admin);
    }

    public void delete(Integer id){
        adminMapper.delete(id);
    }

    public void delBatch(List<Admin> list){
        for (Admin admin : list) {
            delete(admin.getId());
        }
    }

    public Admin login(Account account){
        Admin dbAdmin=selectByUsername(account.getUsername());
        if(dbAdmin==null){
            throw new CustomerException("账号不存在");
        }
        if(!dbAdmin.getPassword().equals(account.getPassword())){
            throw new CustomerException("密码错误");
        }
        // 创建token并返回给前端
        String token = TokenUtils.createToken(dbAdmin.getId() + "-" + "ADMIN", dbAdmin.getPassword());
        dbAdmin.setToken(token);
        return dbAdmin;
    }
}
