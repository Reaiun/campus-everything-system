package com.example.controller;


import cn.hutool.core.date.DateField;
import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.ObjectUtil;
import com.example.common.Result;
import com.example.entity.Category;
import com.example.entity.Introduction;
import com.example.entity.User;
import com.example.service.CategoryService;
import com.example.service.IntroductionService;
import com.example.service.UserService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.*;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/echarts")
public class EchartsController {

    @Resource
    public CategoryService categoryService;
    @Resource
    public IntroductionService introductionService;
    @Resource
    public UserService userService;

    @GetMapping("/pie")
    public Result pie(){
        List<Map<String,Object>> list=new ArrayList<>();
        // 查询出所有的分类信息
        List<Category> categories=categoryService.selectAll(new Category());
        // 查询出所有的帖子信息
        List<Introduction> introductions=introductionService.selectAll(new Introduction());
        for (Category category : categories) {
            long count=introductions.stream().filter(x->category.getId().equals(x.getCategoryId())).count();
            Map<String,Object> map=new HashMap<>();
            map.put("name",category.getTitle());
            map.put("value",count);
            list.add(map);
        }

        return Result.success(list);
    }

    @GetMapping("/bar")
    public Result bar(){
        Map<String,Object> resultMap=new HashMap<>();
        List<String> xAxis=new ArrayList<>();
        List<Long> yAxis=new ArrayList<>();
        // 查询出所有的分类信息
        List<User> users=userService.selectAll(new User());
        // 查询出所有的帖子信息
        List<Introduction> introductions=introductionService.selectAll(new Introduction());
        Map<String,Long> map=new HashMap<>();
        for (User user : users) {
            long count=introductions.stream().filter(x->user.getId().equals(x.getUserId())).count();
            map.put(user.getName(),count);
        }
        //对map进行排序
        LinkedHashMap<String,Long> collectMap=map.entrySet().stream()
                        .sorted(Collections.reverseOrder(Map.Entry.comparingByValue()))
                        .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue, (e1, e2) -> e1, LinkedHashMap::new));

        // 遍历map，将key和value添加到xAxis和yAxis中
        for (String key : collectMap.keySet()) {
            xAxis.add(key);
            yAxis.add(collectMap.get(key));
        }

        //top几的问题
        if(xAxis.size()>5&&yAxis.size()>5){
            xAxis=xAxis.subList(0,5);
            yAxis=yAxis.subList(0,5);
        }
        resultMap.put("xAxis",xAxis);
        resultMap.put("yAxis",yAxis);
        return Result.success(resultMap);
    }

    @GetMapping("/line")
    public Result line(){
        Map<String,Object> resultMap=new HashMap<>();
        List<String> xAxis=new ArrayList<>();
        List<Long> yAxis=new ArrayList<>();
        //获取最近多少天的年月日List
        Date today=new Date();
        DateTime start=DateUtil.offsetDay(today,-7);
        xAxis= DateUtil.rangeToList(start,today, DateField.DAY_OF_YEAR).stream().map(DateUtil::formatDate).collect(Collectors.toList());

        List<Introduction> introductions=introductionService.selectAll(new Introduction());
        for (String day : xAxis) {
            long count=introductions.stream().filter(x-> ObjectUtil.isNotEmpty(x.getTime())&&x.getTime().contains(day)).count();
            yAxis.add(count);
        }
        resultMap.put("xAxis",xAxis);
        resultMap.put("yAxis",yAxis);
        return Result.success(resultMap);
    }
}
