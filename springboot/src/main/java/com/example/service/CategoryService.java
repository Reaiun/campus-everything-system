package com.example.service;


import com.example.entity.Account;
import com.example.entity.Category;
import com.example.exception.CustomerException;
import com.example.mapper.CategoryMapper;
import com.example.utils.TokenUtils;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryService {

    @Resource
    CategoryMapper categoryMapper;

    public List<Category> selectAll(Category category) {
        return categoryMapper.selectAll(category);
    }

    public void delete(Integer id) {
        categoryMapper.delete(id);
    }
    public void delBatch(List<Category> list){
        for (Category category : list) {
            delete(category.getId());
        }
    }

    public void add(Category category){
        Account currentUser= TokenUtils.getCurrentUser();
        if("USER".equals(currentUser.getRole())){
            throw new CustomerException("500","您的角色暂无权限操作");
        }

        categoryMapper.insert(category);
    }

    public void update(Category category){
        categoryMapper.update(category);
    }
    public PageInfo<Category> selectPage(Integer currentPage, Integer pageSize, Category category){
        PageHelper.startPage(currentPage,pageSize);
        System.out.println("接收的分页参数：currentPage=" + currentPage + ", pageSize=" + pageSize);
        List<Category> list = categoryMapper.selectAll(category);
        return PageInfo.of(list);
    }
}
