package com.example.service;

import cn.hutool.core.date.DateUtil;
import com.example.entity.Account;
import com.example.entity.Apply;
import com.example.entity.User;
import com.example.exception.CustomerException;
import com.example.mapper.ApplyMapper;
import com.example.utils.TokenUtils;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.apache.el.parser.Token;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ApplyService {

    @Resource
    ApplyMapper applyMapper;

    public List<Apply> selectAll(Apply apply) {
        return applyMapper.selectAll(apply);
    }

    public void delete(Integer id) {
        applyMapper.delete(id);
    }
    public void delBatch(List<Apply> list){
        for (Apply apply : list) {
            delete(apply.getId());
        }
    }

    public void add(Apply apply){
        Account account= TokenUtils.getCurrentUser();

        apply.setUserId(account.getId());
        apply.setStatus("待审核");
        apply.setTime(DateUtil.now());
        applyMapper.insert(apply);
    }

    public void update(Apply apply){
        applyMapper.update(apply);
    }
    public PageInfo<Apply> selectPage(Integer currentPage, Integer pageSize, Apply apply){
        Account account= TokenUtils.getCurrentUser();
        if("USER".equals(account.getRole())){
            apply.setUserId(account.getId());
        }
        PageHelper.startPage(currentPage,pageSize);
        List<Apply> list = applyMapper.selectAll(apply);
        return PageInfo.of(list);
    }
}
