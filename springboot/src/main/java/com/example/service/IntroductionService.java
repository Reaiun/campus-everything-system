package com.example.service;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.ObjectUtil;
import com.example.entity.Account;
import com.example.entity.Category;
import com.example.entity.Introduction;
import com.example.entity.User;
import com.example.exception.CustomerException;
import com.example.mapper.CategoryMapper;
import com.example.mapper.IntroductionMapper;
import com.example.mapper.UserMapper;
import com.example.utils.TokenUtils;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.apache.el.parser.Token;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class IntroductionService {

    @Resource
    IntroductionMapper introductionMapper;
    @Resource
    CategoryMapper categoryMapper;
    @Resource
    UserMapper userMapper;

    public List<Introduction> selectAll(Introduction introduction) {
        return introductionMapper.selectAll(introduction);
    }

    public Introduction selectById(Integer id) {
        Introduction introduction = introductionMapper.selectById(id);
        if (ObjectUtil.isNotEmpty(introduction)) {
            Category category = categoryMapper.selectById(introduction.getCategoryId());
            User user = userMapper.selectById(introduction.getUserId());
            if (ObjectUtil.isNotEmpty(category)) {
                introduction.setCategoryTitle(category.getTitle());
            }
            if (ObjectUtil.isNotEmpty(user)) {
                introduction.setUserName(user.getUsername());
            }
        }
        return introduction;
    }

    public void delete(Integer id) {
        introductionMapper.delete(id);
    }
    public void delBatch(List<Introduction> list){
        for (Introduction introduction : list) {
            delete(introduction.getId());
        }
    }

    public void add(Introduction introduction){
        Account currentUser= TokenUtils.getCurrentUser();
        introduction.setUserId(currentUser.getId());
        introduction.setTime(DateUtil.now());
        introductionMapper.insert(introduction);
    }

    public void update(Introduction introduction){
        introductionMapper.update(introduction);
    }
    public PageInfo<Introduction> selectPage(Integer currentPage, Integer pageSize, Introduction introduction){

        Account currentUser= TokenUtils.getCurrentUser();
        if("USER".equals(currentUser.getRole())){
            introduction.setUserId(currentUser.getId());
        }
        PageHelper.startPage(currentPage,pageSize);
        List<Introduction> list = introductionMapper.selectAll(introduction);
        for (Introduction introduction1 : list) {
            Integer categoryId = introduction1.getCategoryId();
            Integer userId = introduction1.getUserId();
            Category category= categoryMapper.selectById(categoryId);
            User user= userMapper.selectById(userId);
            if(ObjectUtil.isNotEmpty(category)){
                introduction1.setCategoryTitle(category.getTitle());
            }
            if(ObjectUtil.isNotEmpty(user)){
                introduction1.setUserName(user.getUsername());
            }
        }
        return PageInfo.of(list);
    }
}
